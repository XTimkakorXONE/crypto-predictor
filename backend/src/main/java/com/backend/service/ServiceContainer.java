//package com.backend.service;
//
//import com.backend.dao.transaction.TransactionDao;
//import com.backend.service.bet.BetService;
//import com.backend.service.bet.BetServiceImpl;
//import com.backend.service.crypto.CryptoService;
//import com.backend.service.crypto.CryptoServiceImpl;
//import com.backend.service.favorite.FavoriteService;
//import com.backend.service.favorite.FavoriteServiceImpl;
//import com.backend.service.price_point.PricePointService;
//import com.backend.service.price_point.PricePointServiceImpl;
//import com.backend.service.price_point.price_point_API.PricePointApiServiceImpl;
//import com.backend.service.price_point.price_point_cache.PricePointCacheServiceImpl;
//import com.backend.service.price_point.price_point_dao.PricePointDaoServiceImpl;
//import com.backend.service.transaction.TransactionService;
//import com.backend.service.transaction.TransactionServiceImpl;
//import com.backend.service.user.UserService;
//import com.backend.service.user.UserServiceImpl;
//import com.backend.util.database_connection.DiContainer;
//
//public class ServiceContainer {
//    private static final UserService USER_SERVICE = new UserServiceImpl(
//            DiContainer.getUserDao(),
//            DiContainer.getTransactionDao()
//    );
//    private static final BetService BET_SERVICE = new BetServiceImpl(
//                                                DiContainer.getBetDao(),
//                                                DiContainer.getTransactionDao(),
//                                                DiContainer.getPricePointDao(),
//                                                DiContainer.getUserDao(),
//                                                DiContainer.getCryptoDao()
//                                        );
//    private static final TransactionService TRANSACTION_SERVICE = new TransactionServiceImpl(
//            DiContainer.getTransactionDao()
//    );
//    private static final PricePointService PRICE_POINT_SERVICE = new PricePointServiceImpl(
//            new PricePointCacheServiceImpl(DiContainer.getCachedPriceDao()),
//            new PricePointApiServiceImpl(),
//            new PricePointDaoServiceImpl(DiContainer.getPricePointDao())
//    );
//    private static final FavoriteService FAVORITE_SERVICE = new FavoriteServiceImpl(
//            DiContainer.getFavoriteDao()
//    );
//    private static final CryptoService CRYPTO_SERVICE = new CryptoServiceImpl(
//            DiContainer.getCryptoDao(),
//            DiContainer.getFavoriteDao()
//    );
//
//
//    public static UserService getUserService() {
//        return USER_SERVICE;
//    }
//    public static BetService getBetService() {
//        return BET_SERVICE;
//    }
//    public static PricePointService getPricePointService() {
//        return PRICE_POINT_SERVICE;
//    }
//    public static TransactionService getTransactionService() {
//        return TRANSACTION_SERVICE;
//    }
//    public static FavoriteService getFavoriteService() {
//        return FAVORITE_SERVICE;
//    }
//    public static CryptoService getCryptoService() {
//        return CRYPTO_SERVICE;
//    }
//
//
//}
