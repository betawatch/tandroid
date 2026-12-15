// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vr1 implements rl7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ wr1 b;

    public vr1(wr1 wr1Var, boolean z) {
        this.b = wr1Var;
        this.a = z;
    }

    @Override // rl7
    public final void n(boolean z) {
        gw1 gw1Var = this.b.b;
        if (z) {
            TLRPC.User user = gw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                am7 messagesStorage = gw1Var.getMessagesStorage();
                messagesStorage.a.b(new bl7(messagesStorage, gw1Var.l6, new ur1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        gw1Var.Ea(gw1Var.s4, z);
    }
}
