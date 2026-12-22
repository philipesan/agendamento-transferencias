import http from '@/api/http'

import type {
    TransferFilters,
    TransferPageResponse,
    TransferResponse,
    TransferScheduleRequest,
    TransferFeeRule,
    TransferFeeRulesResponse
} from '@/types/transfer'

const BASE_URL = '/transfers'

export const transferService = {

    async findAll(
        filters: TransferFilters
    ): Promise<TransferPageResponse> {

        const response = await http.get<TransferPageResponse>(
            BASE_URL,
            {
                params: filters,
                headers: {
                    Accept: 'application/json'
                }
            }
        )

        return response.data
    },

    async schedule(
        request: TransferScheduleRequest
    ): Promise<TransferResponse> {

        const response = await http.post<TransferResponse>(
            BASE_URL,
            request
        )

        return response.data
    },

    async findFeeRules(): Promise<TransferFeeRule[]> {

        const response = await http.get<TransferFeeRulesResponse>(
            '/fee-rules'
        )

        return response.data.feeRules
    }
}
