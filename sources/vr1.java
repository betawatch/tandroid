// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vr1 implements ql7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ wr1 b;

    public vr1(wr1 wr1Var, boolean z) {
        this.b = wr1Var;
        this.a = z;
    }

    @Override // ql7
    public final void n(boolean z) {
        gw1 gw1Var = this.b.b;
        if (z) {
            TLRPC.User user = gw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                zl7 messagesStorage = gw1Var.getMessagesStorage();
                messagesStorage.a.b(new al7(messagesStorage, gw1Var.l6, new ur1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        gw1Var.Ea(gw1Var.s4, z);
    }
}
