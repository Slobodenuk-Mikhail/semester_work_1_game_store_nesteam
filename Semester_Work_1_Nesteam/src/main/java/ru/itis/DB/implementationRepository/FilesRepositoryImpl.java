package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.FilesRepository;
import ru.itis.models.FileInfo;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilesRepositoryImpl implements FilesRepository {

    private DataSource dataSource;

    private final String SQL_INSERT = "INSERT INTO files(storage_file_name, original_file_name, type, size) VALUES (?, ?, ?, ?)";
    private final String SQL_FIND_BY_ID = "SELECT storage_file_name, original_file_name, type, size FROM files WHERE id = ?";
    private final String SQL_GET_ALL = "SELECT storage_file_name, original_file_name, type, size FROM files";
    private final String SQL_DELETE = "DELETE FROM files WHERE id = ?";

    public FilesRepositoryImpl (DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean save(FileInfo fileInfo) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT)
        ) {
            preparedStatement.setString(1, fileInfo.getStorageFileName());
            preparedStatement.setString(2, fileInfo.getOriginalFileName());
            preparedStatement.setString(1, fileInfo.getType());
            preparedStatement.setLong(2, fileInfo.getSize());
            int affectedRows = preparedStatement.executeUpdate();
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
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                FileInfo fileInfo = fileInfoBuilderFromResultSet(resultSet);
                return fileInfo;
            }
            return null;

        } catch (SQLException e){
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
        return Optional.empty();
    }
}
