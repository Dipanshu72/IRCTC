package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class UserBookingServices {

    private User user;

    private List<User> userList;

    private ObjectMapper objectMapper = new ObjectMapper();

    private static  final String User_Path="../loccalDb/users.json";
    public UserBookingServices(User user) throws IOException {
        this.user = user;
        File users= new File(User_Path);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {});


    }


}
