import { HttpError } from 'react-admin';

// La URL base que apunta a tu router de PHP
const API_CONTEXT_PATH = 'http://localhost:8087/api/';
/**
 * Parsea el texto de la respuesta a JSON de forma segura.
 */
const parseTextAsJson = <T>(response: Response): Promise<T> => {
    return response.text().then(text => (text ? JSON.parse(text) : {} as T));
};

/**
 * Mapea errores HTTP a un formato que React-Admin pueda mostrar en pantalla.
 */
const mapToApiHttpError = (body: any = {}, response: Response): HttpError => {
    return new HttpError(
        body.message || response.statusText || 'Error de API',
        response.status,
        body
    );
};

/**
 * Función núcleo para realizar peticiones fetch con tipado genérico.
 */
const sgxFetch = <T>(url: string, options: any = {}): Promise<T> => {
    const headers = new Headers(options.headers || {});

    // Forzamos que la comunicación siempre sea JSON
    headers.set('Accept', 'application/json');
    if (!(options.body instanceof FormData)) {
        headers.set('Content-Type', 'application/json');
    }

    return fetch(API_CONTEXT_PATH + url, { ...options, headers })
        .then(response => {
            // Si el status no es 2xx, lanzamos error
            if (response.status < 200 || response.status >= 300) {
                return parseTextAsJson(response).then(json => {
                    throw mapToApiHttpError(json, response);
                });
            }
            return response;
        })
        .then(response => parseTextAsJson<T>(response));
};

/**
 * Utilidad para preparar el cuerpo de una petición POST/PUT.
 */
export const jsonPayload = (method: string, body: any) => ({
    method,
    body: JSON.stringify(body)
});

// Exportamos con el nombre que espera tu dataProvider
export { sgxFetch as sgxFetchApi };