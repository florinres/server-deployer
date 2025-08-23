package server.deployserver;

public enum ServerTypes {
    PAYARA("payara"),
    WILDFLY("wildfly"),
    JBOSS("jboss"),
    ORACLE_WEBLOGIC("oracle weblogic"),
    LIBERTY("liberty"),
    TOMCAT("tomcat"),
    TOMEE("tomee"),
    ECLIPSEJTTY("jetty");

    private final String text;

    ServerTypes(String name) {
        this.text = name;
    }
    
    public String getText() {
        return text;
    }
}
