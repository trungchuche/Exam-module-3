package org.example.exammodule3.servlet;

import org.example.exammodule3.model.VanPhong;
import org.example.exammodule3.service.VanPhongService;
import org.example.exammodule3.service.VanPhongServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet(name = "vanPhongServlet", value = "/vanphong")
public class VanPhongServlet extends HttpServlet {
    private VanPhongService vanPhongService = new VanPhongServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                request.setAttribute("list", vanPhongService.findAll());
                request.getRequestDispatcher("/list-vanphong.jsp").forward(request, response);
                break;
            case "delete":
                String maMB = request.getParameter("maMB");
                vanPhongService.delete(maMB);
                response.sendRedirect("vanphong?action=list");
                break;
            case "search":
                String loaiVanPhong = request.getParameter("loaiVanPhong");
                String giaStr = request.getParameter("gia");
                String tangStr = request.getParameter("tang");

                Double gia = (giaStr != null && !giaStr.trim().isEmpty()) ? Double.parseDouble(giaStr) : null;
                Integer tang = (tangStr != null && !tangStr.trim().isEmpty()) ? Integer.parseInt(tangStr) : null;

                request.setAttribute("list", vanPhongService.search(loaiVanPhong, gia, tang));
                request.getRequestDispatcher("/list-vanphong.jsp").forward(request, response);
                break;
            default:
                request.setAttribute("list", vanPhongService.findAll());
                request.getRequestDispatcher("/list-vanphong.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // ep kieu utf-8
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("create".equals(action)) {
            // lấy tất cả tham số
            String maMB = request.getParameter("maMB");
            String dienTich = request.getParameter("dienTich");
            String trangThai = request.getParameter("trangThai");
            String tang = request.getParameter("tang");
            String loaiVanPhong = request.getParameter("loaiVanPhong");
            String giaChoThue = request.getParameter("giaChoThue");
            String ngayBatDau = request.getParameter("ngayBatDau");
            String ngayKetThuc = request.getParameter("ngayKetThuc");

            // validate
            if (maMB == null || maMB.trim().isEmpty()) {
                request.setAttribute("error", "Mã mặt bằng (maMB) không được để trống");
                request.getRequestDispatcher("/add-vanphong.jsp").forward(request, response);
                return;
            }

            // xử lý date
            Date startDate = Date.valueOf(ngayBatDau);
            Date endDate = (ngayKetThuc == null || ngayKetThuc.trim().isEmpty())
                    ? null
                    : Date.valueOf(ngayKetThuc);

            // tạo đối tượng VanPhong
            VanPhong vp = new VanPhong(
                    maMB,
                    Double.parseDouble(dienTich),
                    trangThai,
                    Integer.parseInt(tang),
                    loaiVanPhong,
                    Double.parseDouble(giaChoThue),
                    startDate,
                    endDate
            );

            vanPhongService.save(vp);
            response.sendRedirect("vanphong?action=list");
        }
    }
}
