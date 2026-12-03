// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vw implements sv0 {
    public final /* synthetic */ m a;

    public vw(m mVar) {
        this.a = mVar;
    }

    @Override // sv0
    public final us0 A() {
        return null;
    }

    @Override // sv0
    public final void b() {
        ex exVar = this.a.M.L;
        if (exVar != null) {
            exVar.a(true);
        }
    }

    @Override // sv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // sv0
    public final boolean h() {
        return false;
    }

    @Override // sv0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        ex exVar = oVar.L;
        if (exVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (exVar.h) {
                return;
            }
            exVar.h = true;
            exVar.release();
            exVar.L.p();
        }
    }

    @Override // sv0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // sv0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // sv0
    public final void a() {
    }

    @Override // sv0
    public final void c() {
    }

    @Override // sv0
    public final void d(TLRPC.Document document) {
    }

    @Override // sv0
    public final void e(String str) {
    }

    @Override // sv0
    public final void f(ArrayList arrayList) {
    }

    @Override // sv0
    public final void i(boolean z) {
    }

    @Override // sv0
    public final void k(boolean z) {
    }

    @Override // sv0
    public final void m(int i) {
    }

    @Override // sv0
    public final void p(boolean z) {
    }

    @Override // sv0
    public final void r(int i) {
    }

    @Override // sv0
    public final void s() {
    }

    @Override // sv0
    public final void t(boolean z) {
    }

    @Override // sv0
    public final void w(boolean z) {
    }

    @Override // sv0
    public final void x(int i) {
    }

    @Override // sv0
    public final void y(boolean z) {
    }

    @Override // sv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // sv0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // sv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // sv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // sv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
