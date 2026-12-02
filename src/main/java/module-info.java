module br.org.churcherp.churcherpbeta {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires java.sql;

    // Módulos do Spring e JPA
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.context;
    requires spring.beans;
    requires spring.data.jpa;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires org.slf4j;
    requires spring.core;
    requires spring.tx;

    // Permite que o Spring e o Hibernate façam reflexão nos pacotes
    opens br.org.churcherp.churcherpbeta to spring.core, spring.beans, spring.context;
    opens br.org.churcherp.churcherpbeta.model to org.hibernate.orm.core, spring.core, jakarta.persistence;
    opens br.org.churcherp.churcherpbeta.controller to javafx.fxml, spring.beans, spring.core;
    opens br.org.churcherp.churcherpbeta.dao to spring.beans, spring.core, spring.context;
    opens br.org.churcherp.churcherpbeta.model.converter to org.hibernate.orm.core, spring.core;
    opens br.org.churcherp.churcherpbeta.controller.template to javafx.fxml, spring.beans;
    opens br.org.churcherp.churcherpbeta.controller.secretaria to javafx.fxml;
    opens br.org.churcherp.churcherpbeta.dto to javafx.base;

    exports br.org.churcherp.churcherpbeta.controller;
    exports br.org.churcherp.churcherpbeta.controller.secretaria;
    exports br.org.churcherp.churcherpbeta;
}