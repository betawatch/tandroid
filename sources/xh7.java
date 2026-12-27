// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xh7 extends iod {
    public final /* synthetic */ di7 w0;

    public xh7(di7 di7Var) {
        this.w0 = di7Var;
        this.g0 = di7Var.g0.J;
    }

    @Override // tod
    public final void H(int i, int i2, hh7 hh7Var) {
        fx1 fx1Var;
        hh7 hh7Var2;
        di7 di7Var = this.w0;
        xh7 xh7Var = di7Var.e;
        int i3 = xh7Var.v - xh7Var.u;
        ji7 ji7Var = di7Var.g0;
        if (i3 > wp7.w1(ji7Var.x).r4.d2.f()) {
            di7Var.f();
            return;
        }
        lh7 lh7Var = ji7Var.d;
        lh7Var.e = xh7Var.u;
        lh7Var.f = xh7Var.v;
        hh7 a = di7Var.a(hh7Var);
        if (a != null && ((fx1Var = ji7Var.d.d) == null || fx1Var.m || (hh7Var2 = fx1Var.a) == null || hh7Var2.i1() != a.i1())) {
            ji7Var.d.d = fx1.b(i, i2, a);
        }
        ji7Var.b();
        ji7Var.a(true);
    }

    @Override // tod
    public final boolean a() {
        hh7 a;
        TLRPC.Message message;
        di7 di7Var = this.w0;
        if (di7Var.a == 0 && (a = di7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        lh7 lh7Var = di7Var.g0.d;
        return lh7Var == null || !lh7Var.s;
    }

    @Override // tod
    public final boolean d() {
        hh7 a;
        TLRPC.Message message;
        di7 di7Var = this.w0;
        int i = di7Var.a;
        if (i != 0 || di7Var.g0.d.i) {
            return false;
        }
        return i != 0 || (a = di7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || r1a.c(di7Var.a(null));
    }

    @Override // tod
    public final bqd p() {
        return this.g0;
    }

    @Override // iod, tod
    public final void v() {
        super.v();
        cw cwVar = this.w0.f;
        if (cwVar != null) {
            cwVar.invalidate();
        }
    }

    @Override // tod
    public final boolean y(hh7 hh7Var) {
        di7 di7Var = this.w0;
        return di7Var.a == 0 && !di7Var.g0.d.i && w();
    }
}
