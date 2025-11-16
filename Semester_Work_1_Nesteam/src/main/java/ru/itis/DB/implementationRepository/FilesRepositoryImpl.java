package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.FilesRepository;
import ru.itis.models.FileInfo;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilesRepositoryImpl implements FilesRepository {

    private DataSource dataSource;

    private final String SQL_INSERT = "INSERT INTO files(storage_file_name, original_file_name, type, size) VALUES (?, ?, ?, ?)";
    private final String SQL_FIND_BY_ID = "SELECT id, storage_file_name, original_file_name, type, size FROM files WHERE id = ?";
    private final String SQL_GET_ALL = "SELECT id, storage_file_name, original_file_name, type, size FROM files";
    private final String SQL_DELETE = "DELETE FROM files WHERE id = ?";

    public FilesRepositoryImpl (DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean save(FileInfo fileInfo) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)
        ) {
            preparedStatement.setString(1, fileInfo.getStorageFileName());
            preparedStatement.setString(2, fileInfo.getOriginalFileName());
            preparedStatement.setString(3, fileInfo.getType());
            preparedStatement.setLong(4, fileInfo.getSize());

            int affectedRows = preparedStatement.executeUpdate();

            if (affectedRows > 0) {
                // Получаем сгенерированный ID
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        fileInfo.setId(generatedKeys.getLong(1));
                        System.out.println("File saved to DB with ID: " + fileInfo.getId());
                    }
                }
            }

            return affectedRows > 0;
        }
    }

    private FileInfo fileInfoBuilderFromResultSet(ResultSet resultSet) throws SQLException{
        return FileInfo.builder()
                .id(resultSet.getLong("id"))
                .originalFileName(resultSet.getString("original_file_name"))
                .storageFileName(resultSet.getString("storage_file_name"))
                .type(resultSet.getString("type"))
                .size(resultSet.getLong("size"))
                .build();
    }

    @Override
    public boolean delete(long id) throws SQLException {
        return false;
    }

    @Override
    public FileInfo findById(Long id) {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_ID)
        ) {
            // УСТАНАВЛИВАЕМ ПАРАМЕТР - это было пропущено!
            preparedStatement.setLong(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                FileInfo fileInfo = fileInfoBuilderFromResultSet(resultSet);
                System.out.println("Found file in DB: " + fileInfo.getId() + " - " + fileInfo.getOriginalFileName());
                return fileInfo;
            }
            System.out.println("File not found in DB for ID: " + id);
            return null;

        } catch (SQLException e){
            System.out.println("Error in findById: " + e.getMessage());
            throw new IllegalStateException(e);
        }
    }

    @Override
    public List<FileInfo> findAll() throws SQLException {
        List<FileInfo> fileInfoList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                fileInfoList.add(fileInfoBuilderFromResultSet(resultSet));
            }
            return fileInfoList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Optional<FileInfo> findById(long id) throws SQLException {
        FileInfo fileInfo = findById(Long.valueOf(id));
        return Optional.ofNullable(fileInfo);
    }

}