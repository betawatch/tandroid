// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr1 implements sk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // sk7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                hw1 hw1Var = ((yr1) obj).b;
                if (i > 0 && hw1Var.getParentActivity() != null) {
                    m41.b0(hw1Var).m(this.b ? l41.H : l41.J, i, 0, 0, hw1Var.Ha).j();
                    break;
                }
                break;
            default:
                xr1 xr1Var = (xr1) obj;
                hw1 hw1Var2 = xr1Var.b.b;
                if (i < 50) {
                    hw1Var2.Ia(hw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = hw1Var2.e;
                    TLRPC.User user = hw1Var2.f;
                    boolean z = this.b;
                    ck.r(hw1Var2, true, chat, user, false, false, false, z, new bf1(xr1Var, z));
                    break;
                }
        }
    }
}
