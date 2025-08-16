package services;

import models.VideoGame;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VideoGameService {
    private List<VideoGame> videoGames;
    private final String filePath;

    public VideoGameService(String filePath) {
        this.videoGames = new ArrayList<>();
        this.filePath = filePath + File.separator + "list.ji";
        loadData();
    }

    private void saveInFile() {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(filePath))){
            objectOutputStream.writeObject(this.videoGames);
        } catch (IOException e) {
            System.out.println("No se pudo guardar la lista.\n" + e.getMessage());
        }
    }

    private List<VideoGame> returnVideoGameList(Object object) {
        if (!(object instanceof List<?>)) return null;
        final List<?> list =  (List<?>) object;
        for (Object item : list) {
            if (!(item instanceof VideoGame)) return null;
        }
        return (List<VideoGame>) list;
    }

    private void loadData() {
        final File file = new File(filePath);
        if (file.exists()) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(filePath))) {
                final Object object = objectInputStream.readObject();
                final List<VideoGame> list = returnVideoGameList(object);
                if (list == null) {
                    System.out.println("No es una lista de videojuegos");
                    return;
                }

                this.videoGames = list;
                System.out.println("Se cargaron los datos correctamente");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Hubo un error al cargar el archivo " + e.getMessage());
            }
        } else {

        }
    }
}
