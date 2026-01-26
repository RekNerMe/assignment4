package me.vmachohan.assignment4.model;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import me.vmachohan.assignment4.repository.PersonRepository;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Data
@NoArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Student.class, name = "student"),
        @JsonSubTypes.Type(value = Teacher.class, name = "teacher")
})
public abstract class Person{
    private @Id  @GeneratedValue(strategy = GenerationType.AUTO) Long id;
    @NotBlank(message="Person without name is not a person")
    private String name;
    @Email
    private String email;


    protected Person(String name, String email){
        this.name = name;
        this.email = email;
    }
}