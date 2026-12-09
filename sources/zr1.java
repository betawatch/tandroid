// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zr1 implements dl7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ as1 b;

    public zr1(as1 as1Var, boolean z) {
        this.b = as1Var;
        this.a = z;
    }

    @Override // dl7
    public final void g(boolean z) {
        kw1 kw1Var = this.b.b;
        if (z) {
            TLRPC.User user = kw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                ml7 messagesStorage = kw1Var.getMessagesStorage();
                messagesStorage.a.b(new mk7(messagesStorage, kw1Var.l6, new yr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        kw1Var.Ha(kw1Var.s4, z);
    }
}
