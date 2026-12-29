// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ye7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ t74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ye7(mk7 mk7Var, t74 t74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = t74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        t74 t74Var = this.c;
        mk7 mk7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                t74Var.b(mk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new bg7(mk7Var, t74Var, b2));
                break;
            case 1:
                t74Var.b(mk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new bg7(mk7Var, t74Var, (byte) 2));
                break;
            default:
                mk7 mk7Var2 = this.b;
                cn7 messagesStorage = mk7Var2.getMessagesStorage();
                t74 t74Var2 = this.c;
                ArrayList arrayList = t74Var2.a;
                ye7 ye7Var = new ye7(mk7Var2, t74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.L(new qz6(messagesStorage, arrayList, ye7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
