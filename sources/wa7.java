// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ t54 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ wa7(fg7 fg7Var, t54 t54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = fg7Var;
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
        fg7 fg7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                t54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, t54Var, b2));
                break;
            case 1:
                t54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, t54Var, (byte) 2));
                break;
            default:
                fg7 fg7Var2 = this.b;
                vi7 messagesStorage = fg7Var2.getMessagesStorage();
                t54 t54Var2 = this.c;
                ArrayList arrayList = t54Var2.a;
                wa7 wa7Var = new wa7(fg7Var2, t54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new gv6(messagesStorage, arrayList, wa7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
