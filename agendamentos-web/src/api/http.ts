import axios from 'axios'
import type { AxiosError } from 'axios'

import type { ProblemDetail } from '@/types/problemDetail'
import { notifyApiError } from '@/utils/apiErrorHandler'


console.log('API URL:', import.meta.env.VITE_API_BASE_URL)
const http = axios.create({
    baseURL: import.meta.env.VITE_API_BASE_URL,
    headers: {
        'Content-Type': 'application/json'
    }
})

http.interceptors.response.use(
    response => response,

    (error: AxiosError<ProblemDetail>) => {
        let message = 'Não foi possível concluir a operação.'

        if (error.response) {
            const problem = error.response.data

            if (problem?.errors && Object.keys(problem.errors).length > 0) {
                message = Object.values(problem.errors).join('\n')
            } else {
                message =
                    problem?.detail ||
                    problem?.title ||
                    `Erro HTTP ${error.response.status}.`
            }
        } else if (error.request) {
            message = 'Não foi possível conectar ao servidor. Verifique sua conexão.'
        }

        notifyApiError(message)

        return Promise.reject(error)
    }
)

export default http