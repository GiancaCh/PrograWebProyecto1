package proyectostec.prograwebproyecto1.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
@Table("user")
public class User implements UserDetails {
    @Id
    @Column("user_id")
    private Long userId;
    @Column("user_fullname")
    private String userFullName;
    @Column("username")
    private String username;
    @Column("email")
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column("password")
    private String password;
    @Column("user_type")
    private Type userType;

    //@JsonIgnore
    //@Transient
    //private List<Order> order;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + userType.name()));
    }

    public enum Type {
        ADMIN,
        REGULAR
    }

    public String getUsername() { return this.username; } //Sin esto no funciona
}
