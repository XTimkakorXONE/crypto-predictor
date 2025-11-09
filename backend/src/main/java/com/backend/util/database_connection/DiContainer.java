//package com.backend.util.database_connection;
//
//import com.backend.dao.cashed_price.CachedPriceDao;
//import com.backend.dao.cashed_price.CashedPriceDaoImpl;
//import com.backend.dao.notification.NotificationDao;
//import com.backend.dao.notification.NotificationDaoImpl;
//import com.backend.dao.alert.AlertDao;
//import com.backend.dao.alert.AlertDaoImpl;
//import com.backend.dao.bet.BetDao;
//import com.backend.dao.bet.BetDaoImpl;
//import com.backend.dao.crypto.CryptoDao;
//import com.backend.dao.crypto.CryptoDaoImpl;
//import com.backend.dao.favorite.FavoriteDao;
//import com.backend.dao.favorite.FavoriteDaoImpl;
//import com.backend.dao.price_point.PricePointDao;
//import com.backend.dao.price_point.PricePointDaoImpl;
//import com.backend.dao.transaction.TransactionDao;
//import com.backend.dao.transaction.TransactionDaoImpl;
//import com.backend.dao.user.UserDao;
//import com.backend.dao.user.UserDaoImpl;
//
////Кажись в итоге получился service locator который вроде антипаттерн или нет
//public class DiContainer {
//    private static final ConnectionFactory CONNECTION_FACTORY = ConnectionFactoryProvider.getConnectionFactory();
//    private static final UserDao USER_DAO = new UserDaoImpl(CONNECTION_FACTORY);
//    private static final CryptoDao CRYPTO_DAO = new CryptoDaoImpl(CONNECTION_FACTORY);
//    private static final BetDao BET_DAO = new BetDaoImpl(CONNECTION_FACTORY);
//    private static final AlertDao ALERT_DAO = new AlertDaoImpl(CONNECTION_FACTORY);
//    private static final NotificationDao NOTIFICATION_DAO = new NotificationDaoImpl(CONNECTION_FACTORY);
//    private static final FavoriteDao FAVORITE_DAO = new FavoriteDaoImpl(CONNECTION_FACTORY);
//    private static final TransactionDao TRANSACTION_DAO = new TransactionDaoImpl(CONNECTION_FACTORY);
//    private static final PricePointDao PRICE_POINT_DAO = new PricePointDaoImpl(CONNECTION_FACTORY);
//    private static final CachedPriceDao CACHED_PRICE_DAO = new CashedPriceDaoImpl(CONNECTION_FACTORY);
//
//    public static ConnectionFactory getConnectionFactory() {
//        return CONNECTION_FACTORY;
//    }
//
//    public static UserDao getUserDao() {
//        return USER_DAO;
//    }
//
//    public static CryptoDao getCryptoDao() {
//        return CRYPTO_DAO;
//    }
//    public static BetDao getBetDao() { return BET_DAO;}
//    public static AlertDao getAlertDao() { return ALERT_DAO;}
//    public static NotificationDao getNotificationDao() { return NOTIFICATION_DAO;}
//    public static FavoriteDao getFavoriteDao() { return FAVORITE_DAO;}
//    public static TransactionDao getTransactionDao() { return TRANSACTION_DAO;}
//    public static PricePointDao getPricePointDao() { return PRICE_POINT_DAO;}
//    public static CachedPriceDao getCachedPriceDao() { return CACHED_PRICE_DAO;}
//
//
//}
