package com.kalema;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        Alien obj = (Alien) context.getBean("alien");

        Laptop laptop = (Laptop) context.getBean("laptop");

        obj.code();
        System.out.println(obj.getAge());
    }
}
