// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ u54 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ wa7(fg7 fg7Var, u54 u54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = u54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        u54 u54Var = this.c;
        fg7 fg7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                u54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, u54Var, b2));
                break;
            case 1:
                u54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, u54Var, (byte) 2));
                break;
            default:
                fg7 fg7Var2 = this.b;
                vi7 messagesStorage = fg7Var2.getMessagesStorage();
                u54 u54Var2 = this.c;
                ArrayList arrayList = u54Var2.a;
                wa7 wa7Var = new wa7(fg7Var2, u54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new hv6(messagesStorage, arrayList, wa7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
