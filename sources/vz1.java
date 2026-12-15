// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vz1 implements xl8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ tu6 d;
    public final /* synthetic */ xz1 e;

    public vz1(xz1 xz1Var, Object obj, Object obj2, tu6 tu6Var) {
        this.e = xz1Var;
        this.b = obj;
        this.c = obj2;
        this.d = tu6Var;
    }

    @Override // xl8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // xl8
    public final int D(int i, xoc xocVar) {
        return 0;
    }

    @Override // xl8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // xl8
    public final int G() {
        return 0;
    }

    @Override // xl8
    public final boolean H() {
        return true;
    }

    @Override // xl8
    public final boolean J() {
        return false;
    }

    @Override // xl8
    public final boolean K() {
        return false;
    }

    @Override // xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // xl8
    public final boolean N() {
        return true;
    }

    @Override // xl8
    public final boolean O() {
        return false;
    }

    @Override // xl8
    public final boolean P() {
        return false;
    }

    @Override // xl8
    public final boolean Q() {
        return false;
    }

    @Override // xl8
    public final int R(Object obj) {
        return 0;
    }

    @Override // xl8
    public final int S(int i) {
        return 0;
    }

    @Override // xl8
    public final boolean T() {
        return false;
    }

    @Override // xl8
    public final boolean U() {
        return true;
    }

    @Override // xl8
    public final ab7 V() {
        return null;
    }

    @Override // xl8
    public final long a() {
        return 0L;
    }

    @Override // xl8
    public final boolean a0() {
        return false;
    }

    @Override // xl8
    public final boolean b() {
        return false;
    }

    @Override // xl8
    public final String c0() {
        return "";
    }

    @Override // xl8
    public final ArrayList d() {
        return null;
    }

    @Override // xl8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // xl8
    public final void e() {
        xc1 xc1Var;
        hd1 d0 = PhotoViewer.r0().d0();
        if (d0 == null || (xc1Var = d0.f) == null) {
            return;
        }
        ex3 ex3Var = xc1Var.a;
        ex3Var.requestFocus();
        kx3 kx3Var = xc1Var.Q;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).w(ex3Var);
        } else {
            bm.H3(ex3Var);
        }
    }

    @Override // xl8
    public final boolean h() {
        return false;
    }

    @Override // xl8
    public final boolean i() {
        return false;
    }

    @Override // xl8
    public final vt5 k(int i) {
        return null;
    }

    @Override // xl8
    public final boolean l() {
        return true;
    }

    @Override // xl8
    public final boolean o() {
        return false;
    }

    @Override // xl8
    public final boolean p() {
        return false;
    }

    @Override // xl8
    public final boolean q() {
        return false;
    }

    @Override // xl8
    public final boolean s() {
        return true;
    }

    @Override // xl8
    public final boolean t() {
        return false;
    }

    @Override // xl8
    public final HashMap u() {
        return null;
    }

    @Override // xl8
    public final boolean v() {
        return false;
    }

    @Override // xl8
    public final boolean w(int i) {
        return false;
    }

    @Override // xl8
    public final int x() {
        return 0;
    }

    @Override // xl8
    public final boolean y() {
        return true;
    }

    @Override // xl8
    public final boolean z() {
        return this.a;
    }

    @Override // xl8
    public final void A(int i) {
    }

    @Override // xl8
    public final void C() {
    }

    @Override // xl8
    public final void F() {
    }

    @Override // xl8
    public final void I() {
    }

    @Override // xl8
    public final void W() {
    }

    @Override // xl8
    public final void X(int i) {
    }

    @Override // xl8
    public final void Y(gw1 gw1Var) {
    }

    @Override // xl8
    public final void Z(int i) {
    }

    @Override // xl8
    public final void b0(int i) {
    }

    @Override // xl8
    public final void c(xoc xocVar) {
    }

    @Override // xl8
    public final void f(CharSequence charSequence) {
    }

    @Override // xl8
    public final void j() {
    }

    @Override // xl8
    public final void m() {
    }

    @Override // xl8
    public final void n() {
    }

    @Override // xl8
    public final void r() {
    }

    @Override // xl8
    public final void g(String str, String str2, boolean z) {
    }
}
