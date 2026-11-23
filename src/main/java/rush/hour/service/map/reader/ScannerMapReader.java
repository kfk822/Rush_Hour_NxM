package rush.hour.service.map.reader;

import rush.hour.service.exceptions.MapReaderException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ScannerMapReader implements MapReaderInterface {
    private Scanner scanner;

    public void setScanner(Scanner scanner){
        this.scanner = scanner;
    }

    @Override
    public List<String> readMap() throws MapReaderException {
        if(scanner == null){
            throw new MapReaderException("Scanner is null!");
        }
        scanner.useDelimiter("\\n");
        List<String> result = new ArrayList<>();
        while (scanner.hasNext()) {
            result.add(scanner.nextLine());
        }

        if (result.isEmpty()) {
            throw new MapReaderException("Default map not found!");
        }

        return result;
    }
}
