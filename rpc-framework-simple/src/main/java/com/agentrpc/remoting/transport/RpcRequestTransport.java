package com.agentrpc.remoting.transport;

import com.agentrpc.extension.SPI;
import com.agentrpc.remoting.dto.RpcRequest;
import com.agentrpc.remoting.dto.RpcResponse;

import java.util.concurrent.CompletableFuture;

/**
 * send RpcRequest。
 */
@SPI
public interface RpcRequestTransport {
    /**
     * send rpc request to server and get result
     *
     * @param rpcRequest message body
     * @return a future that completes with the protocol response or a structured transport error
     */
    CompletableFuture<RpcResponse<Object>> sendRpcRequest(RpcRequest rpcRequest);
}
