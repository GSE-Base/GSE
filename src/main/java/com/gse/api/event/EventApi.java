package com.gse.api.event;

public interface EventApi {
    Class<? extends EventExecutable<?>> executable();
}
