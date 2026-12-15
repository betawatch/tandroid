// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vz1 implements ul8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ qu6 d;
    public final /* synthetic */ xz1 e;

    public vz1(xz1 xz1Var, Object obj, Object obj2, qu6 qu6Var) {
        this.e = xz1Var;
        this.b = obj;
        this.c = obj2;
        this.d = qu6Var;
    }

    @Override // ul8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // ul8
    public final int D(int i, qoc qocVar) {
        return 0;
    }

    @Override // ul8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // ul8
    public final int G() {
        return 0;
    }

    @Override // ul8
    public final boolean H() {
        return true;
    }

    @Override // ul8
    public final boolean J() {
        return false;
    }

    @Override // ul8
    public final boolean K() {
        return false;
    }

    @Override // ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // ul8
    public final boolean N() {
        return true;
    }

    @Override // ul8
    public final boolean O() {
        return false;
    }

    @Override // ul8
    public final boolean P() {
        return false;
    }

    @Override // ul8
    public final boolean Q() {
        return false;
    }

    @Override // ul8
    public final int R(Object obj) {
        return 0;
    }

    @Override // ul8
    public final int S(int i) {
        return 0;
    }

    @Override // ul8
    public final boolean T() {
        return false;
    }

    @Override // ul8
    public final boolean U() {
        return true;
    }

    @Override // ul8
    public final xa7 V() {
        return null;
    }

    @Override // ul8
    public final long a() {
        return 0L;
    }

    @Override // ul8
    public final boolean a0() {
        return false;
    }

    @Override // ul8
    public final boolean b() {
        return false;
    }

    @Override // ul8
    public final String c0() {
        return "";
    }

    @Override // ul8
    public final ArrayList d() {
        return null;
    }

    @Override // ul8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // ul8
    public final void e() {
        xc1 xc1Var;
        hd1 d0 = PhotoViewer.r0().d0();
        if (d0 == null || (xc1Var = d0.f) == null) {
            return;
        }
        cx3 cx3Var = xc1Var.a;
        cx3Var.requestFocus();
        ix3 ix3Var = xc1Var.Q;
        if (ix3Var != null) {
            ((b32) ((rjd) ix3Var).a).v(cx3Var);
        } else {
            bm.H3(cx3Var);
        }
    }

    @Override // ul8
    public final boolean h() {
        return false;
    }

    @Override // ul8
    public final boolean i() {
        return false;
    }

    @Override // ul8
    public final tt5 k(int i) {
        return null;
    }

    @Override // ul8
    public final boolean l() {
        return true;
    }

    @Override // ul8
    public final boolean o() {
        return false;
    }

    @Override // ul8
    public final boolean p() {
        return false;
    }

    @Override // ul8
    public final boolean q() {
        return false;
    }

    @Override // ul8
    public final boolean s() {
        return true;
    }

    @Override // ul8
    public final boolean t() {
        return false;
    }

    @Override // ul8
    public final HashMap u() {
        return null;
    }

    @Override // ul8
    public final boolean v() {
        return false;
    }

    @Override // ul8
    public final boolean w(int i) {
        return false;
    }

    @Override // ul8
    public final int x() {
        return 0;
    }

    @Override // ul8
    public final boolean y() {
        return true;
    }

    @Override // ul8
    public final boolean z() {
        return this.a;
    }

    @Override // ul8
    public final void A(int i) {
    }

    @Override // ul8
    public final void C() {
    }

    @Override // ul8
    public final void F() {
    }

    @Override // ul8
    public final void I() {
    }

    @Override // ul8
    public final void W() {
    }

    @Override // ul8
    public final void X(int i) {
    }

    @Override // ul8
    public final void Y(gw1 gw1Var) {
    }

    @Override // ul8
    public final void Z(int i) {
    }

    @Override // ul8
    public final void b0(int i) {
    }

    @Override // ul8
    public final void c(qoc qocVar) {
    }

    @Override // ul8
    public final void f(CharSequence charSequence) {
    }

    @Override // ul8
    public final void j() {
    }

    @Override // ul8
    public final void m() {
    }

    @Override // ul8
    public final void n() {
    }

    @Override // ul8
    public final void r() {
    }

    @Override // ul8
    public final void g(String str, String str2, boolean z) {
    }
}
