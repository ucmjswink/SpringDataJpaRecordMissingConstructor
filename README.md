# Missing Constructor error in Spring Data JPA 3.5.1

In Spring Data JPA 3.5.1, the following repository method results in an error:

    @Query("select de.field from DemoEntity de where de.id=:id")
    Set<DemoField> getDemoFields(@Param("id") Long id);

DemoField is a record:

    public record DemoField(String value) {
    }

The error:

    org.hibernate.query.SemanticException: Missing constructor for type 'DemoField' [select new com.example.demo.DemoField(de.field) from DemoEntity de where de.id = :id]

It works in versions 3.5.0 and earlier.

The POM in this project can be used to test a specific version of Spring Data JPA:

    <dependencyManagement>
        <dependencies>
            <dependency>
                <groupId>org.springframework.data</groupId>
                <artifactId>spring-data-jpa</artifactId>
                <!--
                    3.5.1: Fails
                    3.5.0: Passes
                -->
                <version>3.5.1</version>
            </dependency>
        </dependencies>
    </dependencyManagement>


