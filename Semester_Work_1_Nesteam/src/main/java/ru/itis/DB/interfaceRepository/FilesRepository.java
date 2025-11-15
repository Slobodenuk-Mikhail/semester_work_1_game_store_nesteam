package ru.itis.DB.interfaceRepository;

import ru.itis.models.FileInfo;

public interface FilesRepository extends CrudRepository<FileInfo> {
    FileInfo findById(Long id);


}
