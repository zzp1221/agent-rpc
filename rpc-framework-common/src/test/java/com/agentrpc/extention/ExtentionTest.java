package com.agentrpc.extention;

import com.agentrpc.extension.ExtensionLoader;
import com.agentrpc.extension.SPI;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

/**
 * @Description:类加载器测试
 */
public class ExtentionTest {

    @Test
    public void test() {
        // 接口的类加载器
        ExtensionLoader<HelloServiceBean>classLoader = ExtensionLoader.getExtensionLoader(HelloServiceBean.class);

        // 实现特定的类加载器
        HelloServiceBean bean = classLoader.getExtension("helloService1");
        HelloServiceBean bean2 = classLoader.getExtension("helloService2");

        // 测试
        bean.test();
        bean2.test();

    }

}

@SPI
interface HelloServiceBean {
    void test();
}

@Slf4j
class HelloServiceBeanImp implements HelloServiceBean{
    @Override
    public void test() {
        log.info("你好我是hello1");
    }
}

@Slf4j
class HelloServiceBeanImp2 implements HelloServiceBean {
    @Override
    public void test() {
        log.info("你好我是hello2");
    }
}
