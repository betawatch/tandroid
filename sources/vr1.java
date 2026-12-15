// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vr1 implements nl7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ wr1 b;

    public vr1(wr1 wr1Var, boolean z) {
        this.b = wr1Var;
        this.a = z;
    }

    @Override // nl7
    public final void n(boolean z) {
        gw1 gw1Var = this.b.b;
        if (z) {
            TLRPC.User user = gw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                wl7 messagesStorage = gw1Var.getMessagesStorage();
                messagesStorage.a.b(new wk7(messagesStorage, gw1Var.l6, new ur1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        gw1Var.Ea(gw1Var.s4, z);
    }
}
