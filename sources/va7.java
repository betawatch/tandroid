// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class va7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ t54 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ va7(gg7 gg7Var, t54 t54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = t54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        t54 t54Var = this.c;
        gg7 gg7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                t54Var.P(gg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new bc7(gg7Var, t54Var, b2));
                break;
            case 1:
                t54Var.P(gg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new bc7(gg7Var, t54Var, (byte) 2));
                break;
            default:
                gg7 gg7Var2 = this.b;
                wi7 messagesStorage = gg7Var2.getMessagesStorage();
                t54 t54Var2 = this.c;
                ArrayList arrayList = (ArrayList) t54Var2.b;
                va7 va7Var = new va7(gg7Var2, t54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.L(new ft6(messagesStorage, arrayList, va7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
