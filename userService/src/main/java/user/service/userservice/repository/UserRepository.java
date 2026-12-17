package user.service.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import user.service.userservice.entity.User;

public interface UserRepository  extends  JpaRepository<User,String>
{


}
