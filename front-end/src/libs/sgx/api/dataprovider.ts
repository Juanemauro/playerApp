// src/dataproviders/dataProvider.ts
import { DataProvider } from 'react-admin';
import { sgxFetchApi, jsonPayload } from './fetch';


const dataProvider: DataProvider = {
    getList: (resource, params) => {
        // páginas
        const { page, perPage } = params.pagination || { page: 1, perPage: 10 };
        // campo y forma para ordenar
        const { field, order } = params.sort || { field: 'id', order: 'ASC' };
        // query final para el paginado
        const query = {
            ...params.filter,
            page: page.toString(),
            limit: perPage.toString(),
            sort: field,
            order: order,
        };

        const url = `${resource}?${new URLSearchParams(query).toString()}`;

        return sgxFetchApi<{ data: any[]; total: number }>(url).then((json) => ({
            data: json.data,
            total: json.total,
        }));
    },

    getOne: (resource, params) =>
        sgxFetchApi<any>(`${resource}/${params.id}`)
            .then(data => ({ data })),

    create: (resource, params) =>
        sgxFetchApi<any>(resource, jsonPayload('POST', params.data))
            .then(data => ({ data })),

    update: (resource, params) =>
        sgxFetchApi<any>(`${resource}/${params.id}`, jsonPayload('PUT', params.data))
            .then(data => ({ data })),

    delete: (resource, params) =>
        sgxFetchApi<any>(`${resource}/${params.id}`, { method: 'DELETE' })
            .then(() => ({ data: { id: params.id } } as any)),

    deleteMany: (resource, params) =>
        sgxFetchApi<any>(
            `${resource}?ids=${params.ids.join(',')}`,
            { method: 'DELETE' }
        ).then(data => ({ data })),

    // sin implementar
    getMany: () => Promise.reject(),
    updateMany: () => Promise.reject(),
    getManyReference: () => Promise.reject(),
};

export default dataProvider;