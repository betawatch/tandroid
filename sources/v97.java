// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ y44 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ v97(ef7 ef7Var, y44 y44Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = y44Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        y44 y44Var = this.c;
        ef7 ef7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                y44Var.b(ef7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hl.d3(new wa7(ef7Var, y44Var, b2));
                break;
            case 1:
                y44Var.b(ef7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hl.d3(new wa7(ef7Var, y44Var, (byte) 2));
                break;
            default:
                ef7 ef7Var2 = this.b;
                uh7 messagesStorage = ef7Var2.getMessagesStorage();
                y44 y44Var2 = this.c;
                ArrayList arrayList = y44Var2.a;
                v97 v97Var = new v97(ef7Var2, y44Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new ju6(messagesStorage, arrayList, v97Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
