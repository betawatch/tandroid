// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ j74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ yd7(ij7 ij7Var, j74 j74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        j74 j74Var = this.c;
        ij7 ij7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                j74Var.b(ij7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new if7(ij7Var, j74Var, b2));
                break;
            case 1:
                j74Var.b(ij7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new if7(ij7Var, j74Var, (byte) 2));
                break;
            default:
                ij7 ij7Var2 = this.b;
                wl7 messagesStorage = ij7Var2.getMessagesStorage();
                j74 j74Var2 = this.c;
                ArrayList arrayList = j74Var2.a;
                yd7 yd7Var = new yd7(ij7Var2, j74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new fy6(messagesStorage, arrayList, yd7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
