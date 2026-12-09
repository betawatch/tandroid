// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr1 implements fl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // fl7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                kw1 kw1Var = ((as1) obj).b;
                if (i > 0 && kw1Var.getParentActivity() != null) {
                    m41.b0(kw1Var).m(this.b ? l41.H : l41.J, i, 0, 0, kw1Var.Da).j();
                    break;
                }
                break;
            default:
                zr1 zr1Var = (zr1) obj;
                kw1 kw1Var2 = zr1Var.b.b;
                if (i < 50) {
                    kw1Var2.Ha(kw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = kw1Var2.e;
                    TLRPC.User user = kw1Var2.f;
                    boolean z = this.b;
                    dk.r(kw1Var2, true, chat, user, false, false, false, z, new cf1(zr1Var, z));
                    break;
                }
        }
    }
}
