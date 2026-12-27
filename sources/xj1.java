// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk1 b;

    public /* synthetic */ xj1(tk1 tk1Var, byte b) {
        this.a = b;
        this.b = tk1Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        tk1 tk1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                tk1Var.I = wallPaper;
                tk1Var.J = wallPaper;
                tk1Var.K = wallPaper;
                tk1Var.m1(false);
                tk1Var.p1(false);
                an.i3(new yj1(tk1Var, (byte) 0), 350L);
                break;
            case 1:
                tk1Var.f1((tj1) obj);
                break;
            default:
                tk1Var.l1((goc) obj);
                break;
        }
    }
}
