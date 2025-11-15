package uz.sqb.sqb_test.service;

import uz.sqb.sqb_test.dto.*;

public interface ProviderWebService {
    PerformTransactionResponse performTransaction(PerformTransactionRequest request);

    CheckTransactionResponse checkTransaction(CheckTransactionRequest request);

    CancelTransactionResponse cancelTransaction(CancelTransactionRequest request);

    GetStatementResponse getStatement(GetStatementRequest request);

    GetInformationResponse getInformation(GetInformationRequest request);

    ChangePasswordResponse changePassword(ChangePasswordRequest request);
}
