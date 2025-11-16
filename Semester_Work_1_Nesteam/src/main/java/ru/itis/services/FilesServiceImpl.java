package ru.itis.services;

import ru.itis.DB.interfaceRepository.FilesRepository;
import ru.itis.models.FileInfo;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.UUID;

public class FilesServiceImpl implements FilesService {

    private FilesRepository filesRepository;
    private String storagePath = "C:/files/";

    public FilesServiceImpl(FilesRepository filesRepository) {
        this.filesRepository = filesRepository;
    }

    @Override
    public FileInfo saveFileToStorage(InputStream file, String originalFileName, String contentType, Long size) {
        try {
            // Создаем директорию если не существует
            Path storageDir = Paths.get(storagePath);
            if (!Files.exists(storageDir)) {
                Files.createDirectories(storageDir);
            }

            // Генерируем уникальное имя файла
            String storageFileName = UUID.randomUUID().toString() + ".jpg";

            FileInfo fileInfo = FileInfo.builder()
                    .originalFileName(originalFileName)
                    .storageFileName(storageFileName)
                    .type(contentType)
                    .size(size)
                    .build();

            System.out.println("Saving file: " + storageFileName);

            // Сохраняем файл на диск
            Path filePath = storageDir.resolve(storageFileName);
            Files.copy(file, filePath);

            // Сохраняем информацию в БД
            filesRepository.save(fileInfo);

            System.out.println("File saved with ID: " + fileInfo.getId());

            return fileInfo;

        } catch (Exception e) {
            System.out.println("Error in saveFileToStorage: " + e.getMessage());
            throw new IllegalStateException("Error saving file", e);
        }
    }

    @Override
    public void writeFileFromStorage(Long fileId, OutputStream outputStream) {
        try {
            FileInfo fileInfo = filesRepository.findById(fileId);
            Path filePath = Paths.get(storagePath + fileInfo.getStorageFileName());
            Files.copy(filePath, outputStream);
        } catch (Exception e) {
            throw new IllegalStateException("Error reading file", e);
        }
    }

    @Override
    public FileInfo getFileInfo(Long fileId) {
        return filesRepository.findById(fileId);
    }


}