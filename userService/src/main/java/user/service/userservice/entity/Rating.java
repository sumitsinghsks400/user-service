package user.service.userservice.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Rating {
    private String ratingId;
    private String userId;
    private   String hotalId;
    private  int rarings;
    private String remarks;
}
