package com.project.client;

import com.project.model.User;
import com.project.service.UserServiceRemote;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class MainClass {

    public static void main(String[] args) {
        try {
            // WildFly config'i tanıt
            System.setProperty("wildfly.config.url", MainClass.class.getClassLoader().getResource("wildfly-config.xml").toString());

            Hashtable<String, String> jndiProps = new Hashtable<>();
            jndiProps.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
            jndiProps.put(Context.PROVIDER_URL, "http-remoting://localhost:9999");
            jndiProps.put("jboss.naming.client.ejb.context", "true"); // Provider URL belirtmemize gerek yok!

            Context context = new InitialContext(jndiProps);

            // Stateless bean lookup
            String jndiName = "java:jboss/exported/enterprise-ear-1.0-SNAPSHOT/org.example-ejb-module-1.0-SNAPSHOT/StatelessUserService!com.project.service.UserServiceRemote";
            UserServiceRemote statelessBean = (UserServiceRemote) context.lookup(jndiName);





            // Kullanıcıyı getir ve doğum tarihini güncelle
            User user = statelessBean.getUserByName("mehmet123");
            user.setBirthday(new java.util.Date());
            statelessBean.updateUser(user);
            System.out.println("Stateless ile güncellendi: " + user.getUsername());

            // Stateful bean lookup
            UserServiceRemote statefulBean = (UserServiceRemote)
                    context.lookup("ejb:enterprise-ear-1.0-SNAPSHOT/org.example-ejb-module-1.0-SNAPSHOT/StatefulUserService!com.project.service.UserServiceRemote?stateful");


            // Aynı kullanıcıyı getir ve cinsiyetini güncelle
            User sameUser = statefulBean.getUserByName("mehmet123");
            sameUser.setSex((short) 1); // Örn: erkek
            statefulBean.updateUser(sameUser);
            System.out.println("Stateful ile güncellendi: " + sameUser.getUsername());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
