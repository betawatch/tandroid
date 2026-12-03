// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ww implements tv0 {
    public final /* synthetic */ m a;

    public ww(m mVar) {
        this.a = mVar;
    }

    @Override // tv0
    public final vs0 A() {
        return null;
    }

    @Override // tv0
    public final void b() {
        fx fxVar = this.a.M.L;
        if (fxVar != null) {
            fxVar.a(true);
        }
    }

    @Override // tv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // tv0
    public final boolean h() {
        return false;
    }

    @Override // tv0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        fx fxVar = oVar.L;
        if (fxVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (fxVar.h) {
                return;
            }
            fxVar.h = true;
            fxVar.release();
            fxVar.L.p();
        }
    }

    @Override // tv0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // tv0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // tv0
    public final void a() {
    }

    @Override // tv0
    public final void c() {
    }

    @Override // tv0
    public final void d(TLRPC.Document document) {
    }

    @Override // tv0
    public final void e(String str) {
    }

    @Override // tv0
    public final void f(ArrayList arrayList) {
    }

    @Override // tv0
    public final void i(boolean z) {
    }

    @Override // tv0
    public final void k(boolean z) {
    }

    @Override // tv0
    public final void m(int i) {
    }

    @Override // tv0
    public final void p(boolean z) {
    }

    @Override // tv0
    public final void r(int i) {
    }

    @Override // tv0
    public final void s() {
    }

    @Override // tv0
    public final void t(boolean z) {
    }

    @Override // tv0
    public final void w(boolean z) {
    }

    @Override // tv0
    public final void x(int i) {
    }

    @Override // tv0
    public final void y(boolean z) {
    }

    @Override // tv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // tv0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // tv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // tv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // tv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
