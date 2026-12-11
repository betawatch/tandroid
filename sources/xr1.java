// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xr1 implements qk7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ yr1 b;

    public xr1(yr1 yr1Var, boolean z) {
        this.b = yr1Var;
        this.a = z;
    }

    @Override // qk7
    public final void f(boolean z) {
        hw1 hw1Var = this.b.b;
        if (z) {
            TLRPC.User user = hw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                zk7 messagesStorage = hw1Var.getMessagesStorage();
                messagesStorage.a.b(new zj7(messagesStorage, hw1Var.l6, new wr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        hw1Var.Ia(hw1Var.s4, z);
    }
}
