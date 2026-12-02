import { createContext, useContext, useState, useCallback, useMemo, useEffect } from 'react';
import { productosApi } from '../services/productosApi.js';

const ProductsContext = createContext(null);

export function ProductsProvider({ children }) {
  const [productos, setProductos] = useState([]);
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState('');

  const refrescar = useCallback(async () => {
    setCargando(true);
    setError('');
    try {
      const respuesta = await productosApi.listar();
      setProductos(respuesta.data);
      return respuesta.data;
    } catch (err) {
      setError('No se pudo conectar con el backend Spring Boot.');
      return [];
    } finally {
      setCargando(false);
    }
  }, []);

  useEffect(() => {
    refrescar();
  }, [refrescar]);

  const guardar = useCallback(async (datos, idOriginal = null) => {
    if (idOriginal) {
      await productosApi.actualizar(idOriginal, datos);
    } else {
      await productosApi.crear(datos);
    }
    await refrescar();
  }, [refrescar]);

  const eliminar = useCallback(async (id) => {
    await productosApi.eliminar(id);
    await refrescar();
  }, [refrescar]);

  const porId = useCallback((id) => productos.find((p) => p.id === id), [productos]);

  const value = useMemo(
    () => ({ productos, cargando, error, guardar, eliminar, refrescar, porId }),
    [productos, cargando, error, guardar, eliminar, refrescar, porId]
  );
  return <ProductsContext.Provider value={value}>{children}</ProductsContext.Provider>;
}

export const useProductos = () => useContext(ProductsContext);
