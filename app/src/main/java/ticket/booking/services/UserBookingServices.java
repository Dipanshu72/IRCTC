package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.utils.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserBookingServices {

    private User user;

    private List<User> userList;

    private ObjectMapper objectMapper = new ObjectMapper();

    private static  final String User_Path="app/src/main/java/ticket/booking/localDb/users.json";
    public UserBookingServices(User user) throws IOException {
        this.user = user;
        loadUsers();


    }

    public UserBookingServices() throws IOException {
        loadUsers();

    }

    public List<User> loadUsers() throws IOException {
        File users= new File(User_Path);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {});
        return userList;
    }

    public Boolean loginUser(User user) {

        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashPassword());
        }).findFirst();
        if(foundUser.isPresent()){
            this.user = foundUser.get();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Boolean signup(User user) throws IOException {

        try {
            userList.add(user);
            this.user = user;
            saveUserListToFile();

            return Boolean.TRUE;
        }
        catch (Exception e) {
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException {
        File userFile = new File(User_Path);
        objectMapper.writeValue(userFile, userList);
    }


    public void fetchBooking(){
        user.printTickets();

    }

    public Boolean cancelBooking(){

        return Boolean.FALSE;
    }

    public void serchTrain() {
    }

    public void bookTicket() {
    }

    public List<Train> getTrains(String sourceStation, String destinationStation) {
       TrainServices trainServices = new TrainServices();

        return trainServices.searchTrain(sourceStation, destinationStation);
    }


}