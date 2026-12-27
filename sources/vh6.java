// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class vh6 extends bo9 {
    public int A;
    public uh6 B;
    public final rh6 C;
    public final sh6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public th6 p;
    public lw2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public vh6(int i, boolean z) {
        this.o = true;
        this.r = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = true;
        this.A = TLObject.FLAG_31;
        this.B = null;
        rh6 rh6Var = new rh6();
        rh6Var.c();
        this.C = rh6Var;
        this.D = new sh6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(no9 no9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lw2 lw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || no9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((co9) J0.getLayoutParams()).a() - ((co9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(lw2Var.k(), lw2Var.a(I0) - lw2Var.d(J0));
    }

    public final int B0(no9 no9Var) {
        if (r() != 0) {
            F0();
            lw2 lw2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && no9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (no9Var.b() - Math.max(((co9) J0.getLayoutParams()).a(), ((co9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((co9) J0.getLayoutParams()).a(), ((co9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(lw2Var.a(I0) - lw2Var.d(J0)) / (Math.abs(((co9) J0.getLayoutParams()).a() - ((co9) I0.getLayoutParams()).a()) + 1))) + (lw2Var.j() - lw2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(no9 no9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lw2 lw2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || no9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return no9Var.b();
        }
        return (int) (((lw2Var.a(I0) - lw2Var.d(J0)) / (Math.abs(((co9) J0.getLayoutParams()).a() - ((co9) I0.getLayoutParams()).a()) + 1)) * no9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < bo9.G(q(0))) != this.v ? -1 : 1;
        return !this.o ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int E0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 17) {
                    if (this.o) {
                        return TLObject.FLAG_31;
                    }
                    return -1;
                }
                if (i == 33) {
                    if (this.o) {
                        return -1;
                    }
                    return TLObject.FLAG_31;
                }
                if (i != 66) {
                    if (i != 130 || !this.o) {
                        return TLObject.FLAG_31;
                    }
                } else if (this.o) {
                    return TLObject.FLAG_31;
                }
            } else if (!this.o && X0()) {
                return -1;
            }
        } else if (this.o || !X0()) {
            return -1;
        }
        return 1;
    }

    public final void F0() {
        if (this.p == null) {
            th6 th6Var = new th6();
            th6Var.a = true;
            th6Var.h = 0;
            th6Var.i = 0;
            th6Var.k = null;
            this.p = th6Var;
        }
    }

    public final int G0(ul2 ul2Var, th6 th6Var, no9 no9Var, boolean z) {
        int i = th6Var.c;
        int i2 = th6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                th6Var.g = i2 + i;
            }
            b1(ul2Var, th6Var);
        }
        int i3 = th6Var.c + th6Var.h;
        while (true) {
            if ((!th6Var.l && i3 <= 0) || !th6Var.b(no9Var)) {
                break;
            }
            sh6 sh6Var = this.D;
            sh6Var.a = 0;
            sh6Var.b = false;
            sh6Var.c = false;
            sh6Var.d = false;
            Y0(ul2Var, no9Var, th6Var, sh6Var);
            if (!sh6Var.b) {
                int i4 = th6Var.b;
                int i5 = sh6Var.a;
                th6Var.b = (th6Var.f * i5) + i4;
                if (!sh6Var.c || th6Var.k != null || !no9Var.g) {
                    th6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = th6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    th6Var.g = i7;
                    int i8 = th6Var.c;
                    if (i8 < 0) {
                        th6Var.g = i7 + i8;
                    }
                    b1(ul2Var, th6Var);
                }
                if (z && sh6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - th6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((co9) O0.getLayoutParams()).a();
    }

    public final View I0(boolean z) {
        return this.v ? O0(0, r(), z, true) : O0(r() - 1, -1, z, true);
    }

    public final View J0(boolean z) {
        return this.v ? O0(r() - 1, -1, z, true) : O0(0, r(), z, true);
    }

    public final int K0() {
        View O0 = O0(0, r(), false, true);
        if (O0 == null) {
            return -1;
        }
        return ((co9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((co9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((co9) O0.getLayoutParams()).a();
    }

    public final View N0(int i, int i2) {
        int i3;
        int i4;
        F0();
        if (i2 <= i && i2 >= i) {
            return q(i);
        }
        if (this.q.d(q(i)) < this.q.j()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return !this.o ? this.c.a(i, i2, i3, i4) : this.d.a(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = q28.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(ul2 ul2Var, no9 no9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = bo9.G(q);
            if (G >= 0 && G < i3) {
                if (((co9) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else {
                    if (this.q.d(q) < f && this.q.a(q) >= j) {
                        return q;
                    }
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // bo9
    public View Q(View view, int i, ul2 ul2Var, no9 no9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, no9Var);
            th6 th6Var = this.p;
            th6Var.g = TLObject.FLAG_31;
            th6Var.a = false;
            G0(ul2Var, th6Var, no9Var, true);
            boolean z = this.v;
            View N0 = E0 == -1 ? z ? N0(r() - 1, -1) : N0(0, r()) : z ? N0(0, r()) : N0(r() - 1, -1);
            View U0 = E0 == -1 ? U0() : T0();
            if (!U0.hasFocusable()) {
                return N0;
            }
            if (N0 != null) {
                return U0;
            }
        }
        return null;
    }

    public int Q0() {
        return 0;
    }

    public final int R0(int i, ul2 ul2Var, no9 no9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, ul2Var, no9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, ul2 ul2Var, no9 no9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, ul2Var, no9Var);
        int i3 = i + i2;
        if (!z || (j = i3 - this.q.j()) <= 0) {
            return i2;
        }
        this.q.p(-j);
        return i2 - j;
    }

    public final View T0() {
        return q(this.v ? 0 : r() - 1);
    }

    public final View U0() {
        return q(this.v ? r() - 1 : 0);
    }

    public int V0(no9 no9Var) {
        if (no9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = dme.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(ul2 ul2Var, no9 no9Var, th6 th6Var, sh6 sh6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = th6Var.c(ul2Var);
        if (c == null) {
            sh6Var.b = true;
            return;
        }
        co9 co9Var = (co9) c.getLayoutParams();
        List list = th6Var.k;
        boolean z = this.v;
        int i5 = th6Var.f;
        if (list == null) {
            if (z == (i5 == -1)) {
                a(-1, c, false);
            } else {
                a(0, c, false);
            }
        } else {
            if (z == (i5 == -1)) {
                a(-1, c, true);
            } else {
                a(0, c, true);
            }
        }
        O(c);
        sh6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = th6Var.f;
            i3 = th6Var.b;
            int i7 = sh6Var.a;
            if (i6 == -1) {
                int i8 = i3 - i7;
                i = i3;
                i3 = i8;
            } else {
                i = i7 + i3;
            }
        } else {
            int E = E();
            int c2 = this.q.c(c) + E;
            int i9 = th6Var.f;
            int i10 = th6Var.b;
            int i11 = sh6Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                i4 = i10;
                i3 = E;
                i = c2;
                i2 = i12;
            } else {
                int i13 = i10 + i11;
                i = c2;
                i2 = i10;
                i3 = E;
                i4 = i13;
            }
        }
        bo9.N(c, i2, i3, i4, i);
        if (co9Var.a.j() || co9Var.a.m()) {
            sh6Var.c = true;
        }
        sh6Var.d = c.hasFocusable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x028b, code lost:
    
        if (r3 < r4) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02ac  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(ul2 ul2Var, no9 no9Var) {
        View view;
        ul2 ul2Var2;
        View view2;
        View P0;
        vh6 vh6Var;
        int i;
        int d;
        vh6 vh6Var2;
        int i2;
        int i3;
        ?? r5;
        List list;
        int i4;
        int i5;
        int R0;
        int i6;
        View m;
        int d2;
        int i7;
        int i8;
        vh6 vh6Var3 = this;
        no9 no9Var2 = no9Var;
        int i9 = -1;
        if (!(vh6Var3.B == null && vh6Var3.y == -1) && no9Var2.b() == 0) {
            f0(ul2Var);
            return;
        }
        uh6 uh6Var = vh6Var3.B;
        if (uh6Var != null && (i8 = uh6Var.a) >= 0) {
            vh6Var3.y = i8;
        }
        vh6Var3.F0();
        boolean z = false;
        vh6Var3.p.a = false;
        vh6Var3.e1();
        RecyclerView recyclerView = vh6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) vh6Var3.a.d).contains(view)) {
            view = null;
        }
        rh6 rh6Var = vh6Var3.C;
        if (rh6Var.e && vh6Var3.y == -1 && vh6Var3.B == null) {
            if (view != null && (vh6Var3.q.d(view) >= vh6Var3.q.f() || vh6Var3.q.a(view) <= vh6Var3.q.j())) {
                rh6Var.b(((co9) view.getLayoutParams()).a(), view);
            }
            ul2Var2 = ul2Var;
            vh6Var2 = vh6Var3;
        } else {
            rh6Var.c();
            rh6Var.d = vh6Var3.v ^ vh6Var3.w;
            if (!no9Var2.g && (i = vh6Var3.y) != -1) {
                if (i < 0 || i >= no9Var2.b()) {
                    vh6Var3.y = -1;
                    vh6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = vh6Var3.y;
                    rh6Var.b = i10;
                    uh6 uh6Var2 = vh6Var3.B;
                    if (uh6Var2 != null && uh6Var2.a >= 0) {
                        boolean z2 = uh6Var2.c;
                        rh6Var.d = z2;
                        lw2 lw2Var = vh6Var3.q;
                        if (z2) {
                            rh6Var.c = lw2Var.f() - vh6Var3.B.b;
                        } else {
                            rh6Var.c = lw2Var.j() + vh6Var3.B.b;
                        }
                    } else if (vh6Var3.A == Integer.MIN_VALUE) {
                        View m2 = vh6Var3.m(i10);
                        if (m2 == null) {
                            if (vh6Var3.r() > 0) {
                                rh6Var.d = (vh6Var3.y < bo9.G(vh6Var3.q(0))) == vh6Var3.z;
                            }
                            rh6Var.a();
                        } else if (vh6Var3.q.b(m2) > vh6Var3.q.k()) {
                            rh6Var.a();
                        } else {
                            int d3 = vh6Var3.q.d(m2) - vh6Var3.q.j();
                            lw2 lw2Var2 = vh6Var3.q;
                            if (d3 < 0) {
                                rh6Var.c = lw2Var2.j();
                                rh6Var.d = false;
                            } else if (lw2Var2.f() - vh6Var3.q.a(m2) < 0) {
                                rh6Var.c = vh6Var3.q.f();
                                rh6Var.d = true;
                            } else {
                                boolean z3 = rh6Var.d;
                                lw2 lw2Var3 = vh6Var3.q;
                                if (z3) {
                                    int a = lw2Var3.a(m2);
                                    lw2 lw2Var4 = vh6Var3.q;
                                    d = (Integer.MIN_VALUE == lw2Var4.a ? 0 : lw2Var4.k() - lw2Var4.a) + a;
                                } else {
                                    d = lw2Var3.d(m2);
                                }
                                rh6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = vh6Var3.z;
                        rh6Var.d = z4;
                        lw2 lw2Var5 = vh6Var3.q;
                        if (z4) {
                            rh6Var.c = lw2Var5.f() - vh6Var3.A;
                        } else {
                            rh6Var.c = lw2Var5.j() + vh6Var3.A;
                        }
                    }
                    ul2Var2 = ul2Var;
                    vh6Var = vh6Var3;
                    rh6Var.e = true;
                    vh6Var2 = vh6Var;
                }
            }
            if (vh6Var3.r() != 0) {
                RecyclerView recyclerView2 = vh6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) vh6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    co9 co9Var = (co9) view2.getLayoutParams();
                    if (!co9Var.a.j() && co9Var.a() >= 0 && co9Var.a() < no9Var2.b()) {
                        rh6Var.b(((co9) view2.getLayoutParams()).a(), view2);
                        ul2Var2 = ul2Var;
                        vh6Var = vh6Var3;
                        rh6Var.e = true;
                        vh6Var2 = vh6Var;
                    }
                }
                if (vh6Var3.s == vh6Var3.w) {
                    boolean z5 = rh6Var.d;
                    boolean z6 = vh6Var3.v;
                    if (z5) {
                        P0 = z6 ? vh6Var3.P0(ul2Var, no9Var2, 0, vh6Var3.r(), no9Var2.b()) : P0(ul2Var, no9Var, r() - 1, -1, no9Var.b());
                        vh6Var3 = this;
                        ul2Var2 = ul2Var;
                        no9Var2 = no9Var;
                    } else if (z6) {
                        vh6 vh6Var4 = this;
                        ul2Var2 = ul2Var;
                        no9Var2 = no9Var;
                        P0 = vh6Var4.P0(ul2Var2, no9Var2, r() - 1, -1, no9Var.b());
                        vh6Var3 = vh6Var4;
                    } else {
                        vh6 vh6Var5 = this;
                        ul2Var2 = ul2Var;
                        no9Var2 = no9Var;
                        P0 = vh6Var5.P0(ul2Var2, no9Var2, 0, r(), no9Var.b());
                        vh6Var3 = vh6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((co9) P0.getLayoutParams()).a();
                        boolean z7 = rh6Var.d;
                        lw2 lw2Var6 = rh6Var.a;
                        if (z7) {
                            int a3 = lw2Var6.a(P0);
                            lw2 lw2Var7 = rh6Var.a;
                            rh6Var.c = (Integer.MIN_VALUE == lw2Var7.a ? 0 : lw2Var7.k() - lw2Var7.a) + a3;
                        } else {
                            rh6Var.c = lw2Var6.d(P0);
                        }
                        rh6Var.b = a2;
                        vh6Var = vh6Var3;
                        if (!no9Var2.g) {
                            boolean x0 = vh6Var3.x0();
                            vh6Var = vh6Var3;
                            if (x0) {
                                if (vh6Var3.q.d(P0) < vh6Var3.q.f()) {
                                    int a4 = vh6Var3.q.a(P0);
                                    int j = vh6Var3.q.j();
                                    vh6Var = vh6Var3;
                                }
                                boolean z8 = rh6Var.d;
                                lw2 lw2Var8 = vh6Var3.q;
                                rh6Var.c = z8 ? lw2Var8.f() : lw2Var8.j();
                                vh6Var = vh6Var3;
                            }
                        }
                        rh6Var.e = true;
                        vh6Var2 = vh6Var;
                    }
                    rh6Var.a();
                    rh6Var.b = !vh6Var3.w ? no9Var2.b() - 1 : vh6Var3.Q0();
                    vh6Var = vh6Var3;
                    rh6Var.e = true;
                    vh6Var2 = vh6Var;
                }
            }
            ul2Var2 = ul2Var;
            rh6Var.a();
            rh6Var.b = !vh6Var3.w ? no9Var2.b() - 1 : vh6Var3.Q0();
            vh6Var = vh6Var3;
            rh6Var.e = true;
            vh6Var2 = vh6Var;
        }
        th6 th6Var = vh6Var2.p;
        th6Var.f = th6Var.j >= 0 ? 1 : -1;
        int[] iArr = vh6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        vh6Var2.y0(no9Var2, iArr);
        int j2 = vh6Var2.q.j() + Math.max(0, iArr[0]);
        int g = vh6Var2.q.g() + Math.max(0, iArr[1]);
        if (no9Var2.g && (i6 = vh6Var2.y) != -1 && vh6Var2.A != Integer.MIN_VALUE && (m = vh6Var2.m(i6)) != null) {
            boolean z9 = vh6Var2.z;
            lw2 lw2Var9 = vh6Var2.q;
            if (z9) {
                i7 = lw2Var9.f() - vh6Var2.q.a(m);
                d2 = vh6Var2.A;
            } else {
                d2 = lw2Var9.d(m) - vh6Var2.q.j();
                i7 = vh6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = rh6Var.d;
        boolean z11 = vh6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        vh6Var2.Z0(ul2Var2, no9Var2, rh6Var, i9);
        for (int r = vh6Var2.r() - 1; r >= 0; r--) {
            View q = vh6Var2.q(r);
            qo9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || vh6Var2.b.x.b) {
                    vh6Var2.q(r);
                    vh6Var2.a.y(r);
                    ul2Var2.j(q);
                    vh6Var2.b.f.A(X);
                } else {
                    vh6Var2.i0(r);
                    ul2Var2.i(X);
                }
            }
        }
        vh6Var2.p.l = vh6Var2.q.h() == 0 && vh6Var2.q.e() == 0;
        vh6Var2.p.getClass();
        vh6Var2.p.i = 0;
        boolean z12 = rh6Var.d;
        int i12 = rh6Var.b;
        if (z12) {
            vh6Var2.n1(i12, rh6Var.c);
            th6 th6Var2 = vh6Var2.p;
            th6Var2.h = j2;
            vh6Var2.G0(ul2Var2, th6Var2, no9Var2, false);
            th6 th6Var3 = vh6Var2.p;
            i3 = th6Var3.b;
            int i13 = th6Var3.d;
            int i14 = th6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            vh6Var2.m1(rh6Var.b, rh6Var.c);
            th6 th6Var4 = vh6Var2.p;
            th6Var4.h = g;
            th6Var4.d += th6Var4.e;
            vh6Var2.G0(ul2Var2, th6Var4, no9Var2, false);
            th6 th6Var5 = vh6Var2.p;
            i2 = th6Var5.b;
            int i15 = th6Var5.c;
            if (i15 > 0) {
                vh6Var2.n1(i13, i3);
                th6 th6Var6 = vh6Var2.p;
                th6Var6.h = i15;
                vh6Var2.G0(ul2Var2, th6Var6, no9Var2, false);
                i3 = vh6Var2.p.b;
            }
        } else {
            vh6Var2.m1(i12, rh6Var.c);
            th6 th6Var7 = vh6Var2.p;
            th6Var7.h = g;
            vh6Var2.G0(ul2Var2, th6Var7, no9Var2, false);
            th6 th6Var8 = vh6Var2.p;
            i2 = th6Var8.b;
            int i16 = th6Var8.d;
            int i17 = th6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            vh6Var2.n1(rh6Var.b, rh6Var.c);
            th6 th6Var9 = vh6Var2.p;
            th6Var9.h = j2;
            th6Var9.d += th6Var9.e;
            vh6Var2.G0(ul2Var2, th6Var9, no9Var2, false);
            th6 th6Var10 = vh6Var2.p;
            i3 = th6Var10.b;
            int i18 = th6Var10.c;
            if (i18 > 0) {
                vh6Var2.m1(i16, i2);
                th6 th6Var11 = vh6Var2.p;
                th6Var11.h = i18;
                vh6Var2.G0(ul2Var2, th6Var11, no9Var2, false);
                i2 = vh6Var2.p.b;
            }
        }
        if (vh6Var2.r() > 0) {
            if (vh6Var2.v ^ vh6Var2.w) {
                int R02 = vh6Var2.R0(i2, ul2Var2, no9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = vh6Var2.S0(i4, ul2Var2, no9Var2, false);
            } else {
                int S0 = vh6Var2.S0(i3, ul2Var2, no9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = vh6Var2.R0(i5, ul2Var2, no9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (no9Var2.k && vh6Var2.r() != 0 && !no9Var2.g && vh6Var2.x0()) {
            List list2 = (List) ul2Var2.f;
            int size = list2.size();
            int G = bo9.G(vh6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                qo9 qo9Var = (qo9) list2.get(i19);
                boolean j3 = qo9Var.j();
                View view3 = qo9Var.a;
                if (!j3) {
                    boolean z13 = qo9Var.c() < G ? true : z;
                    boolean z14 = vh6Var2.v;
                    lw2 lw2Var10 = vh6Var2.q;
                    if (z13 != z14) {
                        i20 += lw2Var10.b(view3);
                    } else {
                        i21 += lw2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            vh6Var2.p.k = list2;
            if (i20 > 0) {
                vh6Var2.n1(bo9.G(vh6Var2.U0()), i3);
                th6 th6Var12 = vh6Var2.p;
                th6Var12.h = i20;
                r5 = 0;
                th6Var12.c = 0;
                th6Var12.a(null);
                vh6Var2.G0(ul2Var2, vh6Var2.p, no9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                vh6Var2.m1(bo9.G(vh6Var2.T0()), i2);
                th6 th6Var13 = vh6Var2.p;
                th6Var13.h = i21;
                th6Var13.c = r5;
                list = null;
                th6Var13.a(null);
                vh6Var2.G0(ul2Var2, vh6Var2.p, no9Var2, r5);
            } else {
                list = null;
            }
            vh6Var2.p.k = list;
        }
        if (no9Var2.g) {
            rh6Var.c();
        } else {
            lw2 lw2Var11 = vh6Var2.q;
            lw2Var11.a = lw2Var11.k();
        }
        vh6Var2.s = vh6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = bo9.G(view);
        int G2 = bo9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        lw2 lw2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, lw2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, lw2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, lw2Var.d(view2));
        } else {
            g1(G2, lw2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // bo9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // bo9
    public void b0(no9 no9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(ul2 ul2Var, th6 th6Var) {
        qo9 W;
        qo9 W2;
        if (!th6Var.a || th6Var.l) {
            return;
        }
        int i = th6Var.g;
        int i2 = th6Var.i;
        if (th6Var.f != -1) {
            d1(ul2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(ul2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(ul2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(ul2 ul2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, ul2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, ul2Var);
                }
            }
        }
    }

    @Override // bo9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // bo9
    public final uh6 d0() {
        uh6 uh6Var = this.B;
        if (uh6Var != null) {
            uh6 uh6Var2 = new uh6();
            uh6Var2.a = uh6Var.a;
            uh6Var2.b = uh6Var.b;
            uh6Var2.c = uh6Var.c;
            return uh6Var2;
        }
        uh6 uh6Var3 = new uh6();
        if (r() <= 0) {
            uh6Var3.a = -1;
            return uh6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        uh6Var3.c = z;
        if (z) {
            View T0 = T0();
            uh6Var3.b = this.q.f() - this.q.a(T0);
            uh6Var3.a = ((co9) T0.getLayoutParams()).a();
            return uh6Var3;
        }
        View U0 = U0();
        uh6Var3.a = bo9.G(U0);
        uh6Var3.b = this.q.d(U0) - this.q.j();
        return uh6Var3;
    }

    public void d1(ul2 ul2Var, int i, int i2) {
        qo9 W;
        qo9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(ul2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(ul2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // bo9
    public boolean e() {
        return !this.u && this.o;
    }

    public final void e1() {
        if (this.o || !X0()) {
            this.v = this.t;
        } else {
            this.v = !this.t;
        }
    }

    public final int f1(int i, ul2 ul2Var, no9 no9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, no9Var);
        th6 th6Var = this.p;
        int G0 = G0(ul2Var, th6Var, no9Var, false) + th6Var.g;
        if (G0 < 0) {
            return 0;
        }
        if (abs > G0) {
            i = i2 * G0;
        }
        this.q.p(-i);
        this.p.j = i;
        return i;
    }

    public void g1(int i, int i2) {
        h1(i, i2, this.v);
    }

    @Override // bo9
    public int h(no9 no9Var) {
        return B0(no9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        uh6 uh6Var = this.B;
        if (uh6Var != null) {
            uh6Var.a = -1;
        }
        k0();
    }

    @Override // bo9
    public int i(no9 no9Var) {
        return C0(no9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        u98 u98Var;
        if (i != 0 && i != 1) {
            no6.j(uwb.i(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                u98Var = new u98(this, (byte) 0);
            } else {
                if (i != 1) {
                    no6.j("invalid orientation");
                    return;
                }
                u98Var = new u98(this, (byte) 1);
            }
            this.q = u98Var;
            this.C.a = u98Var;
            this.o = i;
            k0();
        }
    }

    @Override // bo9
    public int j(no9 no9Var) {
        return A0(no9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // bo9
    public int k(no9 no9Var) {
        return B0(no9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // bo9
    public int l(no9 no9Var) {
        return C0(no9Var);
    }

    @Override // bo9
    public int l0(int i, ul2 ul2Var, no9 no9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, ul2Var, no9Var);
    }

    public final void l1(int i, int i2, boolean z, no9 no9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(no9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        th6 th6Var = this.p;
        int i3 = z2 ? max2 : max;
        th6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        th6Var.i = max;
        if (z2) {
            th6Var.h = this.q.g() + i3;
            View T0 = T0();
            th6 th6Var2 = this.p;
            th6Var2.e = this.v ? -1 : 1;
            int G = bo9.G(T0);
            th6 th6Var3 = this.p;
            th6Var2.d = G + th6Var3.e;
            th6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            th6 th6Var4 = this.p;
            th6Var4.h = this.q.j() + th6Var4.h;
            th6 th6Var5 = this.p;
            th6Var5.e = this.v ? 1 : -1;
            int G2 = bo9.G(U0);
            th6 th6Var6 = this.p;
            th6Var5.d = G2 + th6Var6.e;
            th6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        th6 th6Var7 = this.p;
        th6Var7.c = i2;
        if (z) {
            th6Var7.c = i2 - j;
        }
        th6Var7.g = j;
    }

    @Override // bo9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        uh6 uh6Var = this.B;
        if (uh6Var != null) {
            uh6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        th6 th6Var = this.p;
        th6Var.e = this.v ? -1 : 1;
        th6Var.d = i;
        th6Var.f = 1;
        th6Var.b = i2;
        th6Var.g = TLObject.FLAG_31;
    }

    @Override // bo9
    public int n0(int i, ul2 ul2Var, no9 no9Var) {
        if (this.o) {
            return f1(i, ul2Var, no9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        th6 th6Var = this.p;
        th6Var.d = i;
        th6Var.e = this.v ? 1 : -1;
        th6Var.f = -1;
        th6Var.b = i2;
        th6Var.g = TLObject.FLAG_31;
    }

    @Override // bo9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(no9 no9Var, int[] iArr) {
        int i;
        int V0 = V0(no9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(no9 no9Var, th6 th6Var, pp ppVar) {
        int i = th6Var.d;
        if (i < 0 || i >= no9Var.b()) {
            return;
        }
        ppVar.b(i, Math.max(0, th6Var.g));
    }

    public vh6() {
        this(1, false);
    }

    public void Z0(ul2 ul2Var, no9 no9Var, rh6 rh6Var, int i) {
    }
}
