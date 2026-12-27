// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk1 b;

    public /* synthetic */ yj1(uk1 uk1Var, byte b) {
        this.a = b;
        this.b = uk1Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        uk1 uk1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                uk1Var.I = wallPaper;
                uk1Var.J = wallPaper;
                uk1Var.K = wallPaper;
                uk1Var.m1(false);
                uk1Var.p1(false);
                an.i3(new zj1(uk1Var, (byte) 0), 350L);
                break;
            case 1:
                uk1Var.f1((uj1) obj);
                break;
            default:
                uk1Var.l1((opc) obj);
                break;
        }
    }
}
