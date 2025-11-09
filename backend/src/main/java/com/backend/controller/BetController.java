package com.backend.controller;

import com.backend.entity.Crypto;
import com.backend.service.bet.BetService;
import com.backend.service.bet.BetServiceImpl;
import com.backend.service.crypto.CryptoService;
import com.backend.service.crypto.CryptoServiceImpl;
import com.backend.service.price_point.PricePointService;
import com.backend.service.price_point.PricePointServiceImpl;
import com.backend.service.price_point.price_point_API.PricePointApiServiceImpl;
import com.backend.service.price_point.price_point_cache.PricePointCacheServiceImpl;
import com.backend.service.price_point.price_point_dao.PricePointDaoServiceImpl;
import com.backend.util.di.CustomDiContainer;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class BetController extends HttpServlet {
    private BetService betService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        CustomDiContainer container = (CustomDiContainer) context.getAttribute("container");
        this.betService = container.getInstance(BetServiceImpl.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
            List<Crypto> top10 = betService.findTop10PopularCrypto();
//        BigDecimal price = pricePointService.findCurrentPriceByCryptoIdAndCryptoName(1L, "bitcoin");

        req.setAttribute("list", top10);
        req.getRequestDispatcher("/WEB-INF/jsp/dashboard.jsp").forward(req, resp);
    }
}

