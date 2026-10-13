package com.agentrpc.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum LoadBalanceEnum {

    LOADBALANCE("loadBalance"),

    LOADBALANCENEW("loadBalanceNew"),

    RANDOM("random");

    private final String name;
}
