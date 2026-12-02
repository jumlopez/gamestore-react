import axios from 'axios';

const BASE_URL = 'http://localhost:8080/api/productos';

export const productosApi = {
  listar: () => axios.get(BASE_URL),
  obtener: (id) => axios.get(`${BASE_URL}/${encodeURIComponent(id)}`),
  crear: (producto) => axios.post(BASE_URL, producto),
  actualizar: (id, producto) => axios.put(`${BASE_URL}/${encodeURIComponent(id)}`, producto),
  eliminar: (id) => axios.delete(`${BASE_URL}/${encodeURIComponent(id)}`),
};
