package ru.itis.servlets.usersServlets;

import ru.itis.services.FilesService;
import ru.itis.models.FileInfo;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/uploaded/files")
public class FilesServlet extends HttpServlet {

    private FilesService filesService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.filesService = (FilesService) config.getServletContext().getAttribute("filesService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fileId = req.getParameter("id");
        System.out.println("FilesServlet: Requested file ID: " + fileId);

        if (fileId == null) {
            resp.sendError(400, "ID файла обязательно");
            return;
        }

        try {
            FileInfo fileInfo = filesService.getFileInfo(Long.parseLong(fileId));
            if (fileInfo == null) {
                System.out.println("FilesServlet: File not found for ID: " + fileId);
                resp.sendError(404, "Файл не найден");
                return;
            }

            System.out.println("FilesServlet: Serving file: " + fileInfo.getOriginalFileName());
            resp.setContentType(fileInfo.getType());
            resp.setContentLength(fileInfo.getSize().intValue());
            resp.setHeader("Content-Disposition", "filename=\"" + fileInfo.getOriginalFileName() + "\"");
            filesService.writeFileFromStorage(Long.parseLong(fileId), resp.getOutputStream());
            resp.flushBuffer();

        } catch (Exception e) {
            System.out.println("FilesServlet Error: " + e.getMessage());
            resp.sendError(500, "Ошибка при загрузке файла");
        }
    }
}