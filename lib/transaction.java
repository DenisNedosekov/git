private final PlatformTransactionManager transactionManager;

TransactionStatus transaction = TransactionAspectSupport.currentTransactionStatus(); //подключиться к текущей транзакции
transactionManager.commit(transaction);