package com.krmall50;

import com.krmall50.config.ApplicationContextConfig;
import com.krmall50.model.*;
import com.krmall50.service.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationContextConfig.class);
        OrderItemService orderItemService = context.getBean(OrderItemService.class);
        HelperOrderService helperOrderService = context.getBean(HelperOrderService.class);
        helperOrderService.removeOrderItem(orderItemService.find(1802L));
    }
}
