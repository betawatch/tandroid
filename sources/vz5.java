// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vz5 implements ec6 {
    public final /* synthetic */ wz5 a;

    public vz5(wz5 wz5Var) {
        this.a = wz5Var;
    }

    @Override // ec6
    public final void c() {
        b06 b06Var = this.a.c;
        e eVar = b06Var.N1;
        if (eVar instanceof xq6) {
            xq6 xq6Var = (xq6) eVar;
            xzb xzbVar = b06Var.k1;
            sc6 sc6Var = new sc6(1, xq6Var.n);
            sc6Var.W = xq6Var.w0;
            sc6Var.l0(xzbVar);
            xq6Var.presentFragment(sc6Var);
        } else {
            sc6 sc6Var2 = new sc6(1, b06Var.Z1);
            sc6Var2.l0(b06Var.k1);
            sc6Var2.W = new yd3((Object) this, (byte) 20);
            b06Var.N1.presentFragment(sc6Var2);
        }
        b06Var.dismiss();
    }

    @Override // ec6
    public final void e() {
        b06 b06Var = this.a.c;
        e eVar = b06Var.N1;
        if (eVar instanceof xq6) {
            ((xq6) eVar).r0(b06Var.k1);
        } else {
            zwd zwdVar = new zwd();
            zwdVar.link = b06Var.k1.link;
            zwdVar.revoked = true;
            zwdVar.peer = gj7.w1(b06Var.a).n1(-b06Var.Z1);
            ConnectionsManager.getInstance(b06Var.a).sendRequest(zwdVar, new uz5(this, (byte) 0));
        }
        b06Var.dismiss();
    }

    @Override // ec6
    public final void m() {
        b06 b06Var = this.a.c;
        e eVar = b06Var.N1;
        if (eVar instanceof xq6) {
            ((xq6) eVar).m0(b06Var.k1);
        } else {
            ewd ewdVar = new ewd();
            ewdVar.link = b06Var.k1.link;
            ewdVar.peer = gj7.w1(b06Var.a).n1(-b06Var.Z1);
            ConnectionsManager.getInstance(b06Var.a).sendRequest(ewdVar, new uz5(this, (byte) 1));
        }
        b06Var.dismiss();
    }

    @Override // ec6
    public final void i() {
    }
}
