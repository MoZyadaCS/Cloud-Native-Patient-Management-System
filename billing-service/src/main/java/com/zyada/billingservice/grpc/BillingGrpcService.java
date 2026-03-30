package com.zyada.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {

    @Override
    public void createBillingAccount(BillingRequest request, io.grpc.stub.StreamObserver<BillingResponse> responseObserver) {
        log.info("Create billing account request received" + request.toString());
        //toDo
        // complete the needed Business Logic
        BillingResponse response = BillingResponse.newBuilder()
                .setAccountId("123456")
                .setStatus("ACTIVE")
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @PostConstruct
    public void init() {
        log.info("🔥 BillingGrpcService initialized");
    }

    @Value("${grpc.server.port:-1}")
    private int grpcPort;

    @PostConstruct
    public void checkPort() {
        log.info("gRPC port = {}", grpcPort);
    }
}
