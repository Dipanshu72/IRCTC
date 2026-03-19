package ticket.booking.services;

import ticket.booking.entities.Train;

import java.util.List;
import java.util.stream.Collectors;

public class TrainServices {

    private List<Train> trainList;
    public List<Train> searchTrain(String sourceStation, String destinationStation) {
       return  trainList.stream().filter(train -> validTrain(train, sourceStation,destinationStation)).collect(Collectors.toList());


    }

    private Boolean validTrain(Train train, String sourceStation, String destinationStation) {
        List<String> stationOrder = train.getStations();

        int sourceStationIndex = stationOrder.indexOf(sourceStation);
        int destinationStationIndex = stationOrder.indexOf(destinationStation);

        return sourceStationIndex != -1 && destinationStationIndex != -1 && sourceStationIndex < destinationStationIndex;
    }
}
