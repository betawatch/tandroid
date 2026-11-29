// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class v66 extends ia9 {
    public int A;
    public u66 B;
    public final r66 C;
    public final s66 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public t66 p;
    public bt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public v66(int i, boolean z) {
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
        r66 r66Var = new r66();
        r66Var.c();
        this.C = r66Var;
        this.D = new s66();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(ua9 ua9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        bt2 bt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ua9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((ja9) J0.getLayoutParams()).b() - ((ja9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(bt2Var.k(), bt2Var.a(I0) - bt2Var.d(J0));
    }

    public final int B0(ua9 ua9Var) {
        if (r() != 0) {
            F0();
            bt2 bt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && ua9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (ua9Var.b() - Math.max(((ja9) J0.getLayoutParams()).b(), ((ja9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((ja9) J0.getLayoutParams()).b(), ((ja9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(bt2Var.a(I0) - bt2Var.d(J0)) / (Math.abs(((ja9) J0.getLayoutParams()).b() - ((ja9) I0.getLayoutParams()).b()) + 1))) + (bt2Var.j() - bt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(ua9 ua9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        bt2 bt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ua9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return ua9Var.b();
        }
        return (int) (((bt2Var.a(I0) - bt2Var.d(J0)) / (Math.abs(((ja9) J0.getLayoutParams()).b() - ((ja9) I0.getLayoutParams()).b()) + 1)) * ua9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < ia9.G(q(0))) != this.v ? -1 : 1;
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
            t66 t66Var = new t66();
            t66Var.a = true;
            t66Var.h = 0;
            t66Var.i = 0;
            t66Var.k = null;
            this.p = t66Var;
        }
    }

    public final int G0(vi2 vi2Var, t66 t66Var, ua9 ua9Var, boolean z) {
        int i = t66Var.c;
        int i2 = t66Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                t66Var.g = i2 + i;
            }
            b1(vi2Var, t66Var);
        }
        int i3 = t66Var.c + t66Var.h;
        while (true) {
            if ((!t66Var.l && i3 <= 0) || !t66Var.b(ua9Var)) {
                break;
            }
            s66 s66Var = this.D;
            s66Var.a = 0;
            s66Var.b = false;
            s66Var.c = false;
            s66Var.d = false;
            Y0(vi2Var, ua9Var, t66Var, s66Var);
            if (!s66Var.b) {
                int i4 = t66Var.b;
                int i5 = s66Var.a;
                t66Var.b = (t66Var.f * i5) + i4;
                if (!s66Var.c || t66Var.k != null || !ua9Var.g) {
                    t66Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = t66Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    t66Var.g = i7;
                    int i8 = t66Var.c;
                    if (i8 < 0) {
                        t66Var.g = i7 + i8;
                    }
                    b1(vi2Var, t66Var);
                }
                if (z && s66Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - t66Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ja9) O0.getLayoutParams()).b();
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
        return ((ja9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ja9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((ja9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.e(i, i2, i3, i4) : this.d.e(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = op7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.e(i, i2, i4, i3) : this.d.e(i, i2, i4, i3);
    }

    public View P0(vi2 vi2Var, ua9 ua9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = ia9.G(q);
            if (G >= 0 && G < i3) {
                if (((ja9) q.getLayoutParams()).a.j()) {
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

    @Override // ia9
    public View Q(View view, int i, vi2 vi2Var, ua9 ua9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, ua9Var);
            t66 t66Var = this.p;
            t66Var.g = TLObject.FLAG_31;
            t66Var.a = false;
            G0(vi2Var, t66Var, ua9Var, true);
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

    public final int R0(int i, vi2 vi2Var, ua9 ua9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, vi2Var, ua9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, vi2 vi2Var, ua9 ua9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, vi2Var, ua9Var);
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

    public int V0(ua9 ua9Var) {
        if (ua9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = lkc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(vi2 vi2Var, ua9 ua9Var, t66 t66Var, s66 s66Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = t66Var.c(vi2Var);
        if (c == null) {
            s66Var.b = true;
            return;
        }
        ja9 ja9Var = (ja9) c.getLayoutParams();
        List list = t66Var.k;
        boolean z = this.v;
        int i5 = t66Var.f;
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
        s66Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = t66Var.f;
            i3 = t66Var.b;
            int i7 = s66Var.a;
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
            int i9 = t66Var.f;
            int i10 = t66Var.b;
            int i11 = s66Var.a;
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
        ia9.N(c, i2, i3, i4, i);
        if (ja9Var.a.j() || ja9Var.a.m()) {
            s66Var.c = true;
        }
        s66Var.d = c.hasFocusable();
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
    @Override // ia9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(vi2 vi2Var, ua9 ua9Var) {
        View view;
        vi2 vi2Var2;
        View view2;
        View P0;
        v66 v66Var;
        int i;
        int d;
        v66 v66Var2;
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
        v66 v66Var3 = this;
        ua9 ua9Var2 = ua9Var;
        int i9 = -1;
        if (!(v66Var3.B == null && v66Var3.y == -1) && ua9Var2.b() == 0) {
            f0(vi2Var);
            return;
        }
        u66 u66Var = v66Var3.B;
        if (u66Var != null && (i8 = u66Var.a) >= 0) {
            v66Var3.y = i8;
        }
        v66Var3.F0();
        boolean z = false;
        v66Var3.p.a = false;
        v66Var3.e1();
        RecyclerView recyclerView = v66Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) v66Var3.a.d).contains(view)) {
            view = null;
        }
        r66 r66Var = v66Var3.C;
        if (r66Var.e && v66Var3.y == -1 && v66Var3.B == null) {
            if (view != null && (v66Var3.q.d(view) >= v66Var3.q.f() || v66Var3.q.a(view) <= v66Var3.q.j())) {
                r66Var.b(((ja9) view.getLayoutParams()).b(), view);
            }
            vi2Var2 = vi2Var;
            v66Var2 = v66Var3;
        } else {
            r66Var.c();
            r66Var.d = v66Var3.v ^ v66Var3.w;
            if (!ua9Var2.g && (i = v66Var3.y) != -1) {
                if (i < 0 || i >= ua9Var2.b()) {
                    v66Var3.y = -1;
                    v66Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = v66Var3.y;
                    r66Var.b = i10;
                    u66 u66Var2 = v66Var3.B;
                    if (u66Var2 != null && u66Var2.a >= 0) {
                        boolean z2 = u66Var2.c;
                        r66Var.d = z2;
                        bt2 bt2Var = v66Var3.q;
                        if (z2) {
                            r66Var.c = bt2Var.f() - v66Var3.B.b;
                        } else {
                            r66Var.c = bt2Var.j() + v66Var3.B.b;
                        }
                    } else if (v66Var3.A == Integer.MIN_VALUE) {
                        View m2 = v66Var3.m(i10);
                        if (m2 == null) {
                            if (v66Var3.r() > 0) {
                                r66Var.d = (v66Var3.y < ia9.G(v66Var3.q(0))) == v66Var3.z;
                            }
                            r66Var.a();
                        } else if (v66Var3.q.b(m2) > v66Var3.q.k()) {
                            r66Var.a();
                        } else {
                            int d3 = v66Var3.q.d(m2) - v66Var3.q.j();
                            bt2 bt2Var2 = v66Var3.q;
                            if (d3 < 0) {
                                r66Var.c = bt2Var2.j();
                                r66Var.d = false;
                            } else if (bt2Var2.f() - v66Var3.q.a(m2) < 0) {
                                r66Var.c = v66Var3.q.f();
                                r66Var.d = true;
                            } else {
                                boolean z3 = r66Var.d;
                                bt2 bt2Var3 = v66Var3.q;
                                if (z3) {
                                    int a = bt2Var3.a(m2);
                                    bt2 bt2Var4 = v66Var3.q;
                                    d = (Integer.MIN_VALUE == bt2Var4.a ? 0 : bt2Var4.k() - bt2Var4.a) + a;
                                } else {
                                    d = bt2Var3.d(m2);
                                }
                                r66Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = v66Var3.z;
                        r66Var.d = z4;
                        bt2 bt2Var5 = v66Var3.q;
                        if (z4) {
                            r66Var.c = bt2Var5.f() - v66Var3.A;
                        } else {
                            r66Var.c = bt2Var5.j() + v66Var3.A;
                        }
                    }
                    vi2Var2 = vi2Var;
                    v66Var = v66Var3;
                    r66Var.e = true;
                    v66Var2 = v66Var;
                }
            }
            if (v66Var3.r() != 0) {
                RecyclerView recyclerView2 = v66Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) v66Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    ja9 ja9Var = (ja9) view2.getLayoutParams();
                    if (!ja9Var.a.j() && ja9Var.b() >= 0 && ja9Var.b() < ua9Var2.b()) {
                        r66Var.b(((ja9) view2.getLayoutParams()).b(), view2);
                        vi2Var2 = vi2Var;
                        v66Var = v66Var3;
                        r66Var.e = true;
                        v66Var2 = v66Var;
                    }
                }
                if (v66Var3.s == v66Var3.w) {
                    boolean z5 = r66Var.d;
                    boolean z6 = v66Var3.v;
                    if (z5) {
                        P0 = z6 ? v66Var3.P0(vi2Var, ua9Var2, 0, v66Var3.r(), ua9Var2.b()) : P0(vi2Var, ua9Var, r() - 1, -1, ua9Var.b());
                        v66Var3 = this;
                        vi2Var2 = vi2Var;
                        ua9Var2 = ua9Var;
                    } else if (z6) {
                        v66 v66Var4 = this;
                        vi2Var2 = vi2Var;
                        ua9Var2 = ua9Var;
                        P0 = v66Var4.P0(vi2Var2, ua9Var2, r() - 1, -1, ua9Var.b());
                        v66Var3 = v66Var4;
                    } else {
                        v66 v66Var5 = this;
                        vi2Var2 = vi2Var;
                        ua9Var2 = ua9Var;
                        P0 = v66Var5.P0(vi2Var2, ua9Var2, 0, r(), ua9Var.b());
                        v66Var3 = v66Var5;
                    }
                    if (P0 != null) {
                        int b = ((ja9) P0.getLayoutParams()).b();
                        boolean z7 = r66Var.d;
                        bt2 bt2Var6 = r66Var.a;
                        if (z7) {
                            int a2 = bt2Var6.a(P0);
                            bt2 bt2Var7 = r66Var.a;
                            r66Var.c = (Integer.MIN_VALUE == bt2Var7.a ? 0 : bt2Var7.k() - bt2Var7.a) + a2;
                        } else {
                            r66Var.c = bt2Var6.d(P0);
                        }
                        r66Var.b = b;
                        v66Var = v66Var3;
                        if (!ua9Var2.g) {
                            boolean x0 = v66Var3.x0();
                            v66Var = v66Var3;
                            if (x0) {
                                if (v66Var3.q.d(P0) < v66Var3.q.f()) {
                                    int a3 = v66Var3.q.a(P0);
                                    int j = v66Var3.q.j();
                                    v66Var = v66Var3;
                                }
                                boolean z8 = r66Var.d;
                                bt2 bt2Var8 = v66Var3.q;
                                r66Var.c = z8 ? bt2Var8.f() : bt2Var8.j();
                                v66Var = v66Var3;
                            }
                        }
                        r66Var.e = true;
                        v66Var2 = v66Var;
                    }
                    r66Var.a();
                    r66Var.b = !v66Var3.w ? ua9Var2.b() - 1 : v66Var3.Q0();
                    v66Var = v66Var3;
                    r66Var.e = true;
                    v66Var2 = v66Var;
                }
            }
            vi2Var2 = vi2Var;
            r66Var.a();
            r66Var.b = !v66Var3.w ? ua9Var2.b() - 1 : v66Var3.Q0();
            v66Var = v66Var3;
            r66Var.e = true;
            v66Var2 = v66Var;
        }
        t66 t66Var = v66Var2.p;
        t66Var.f = t66Var.j >= 0 ? 1 : -1;
        int[] iArr = v66Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        v66Var2.y0(ua9Var2, iArr);
        int j2 = v66Var2.q.j() + Math.max(0, iArr[0]);
        int g = v66Var2.q.g() + Math.max(0, iArr[1]);
        if (ua9Var2.g && (i6 = v66Var2.y) != -1 && v66Var2.A != Integer.MIN_VALUE && (m = v66Var2.m(i6)) != null) {
            boolean z9 = v66Var2.z;
            bt2 bt2Var9 = v66Var2.q;
            if (z9) {
                i7 = bt2Var9.f() - v66Var2.q.a(m);
                d2 = v66Var2.A;
            } else {
                d2 = bt2Var9.d(m) - v66Var2.q.j();
                i7 = v66Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = r66Var.d;
        boolean z11 = v66Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        v66Var2.Z0(vi2Var2, ua9Var2, r66Var, i9);
        for (int r = v66Var2.r() - 1; r >= 0; r--) {
            View q = v66Var2.q(r);
            xa9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || v66Var2.b.x.b) {
                    v66Var2.q(r);
                    v66Var2.a.z(r);
                    vi2Var2.j(q);
                    v66Var2.b.f.o(V);
                } else {
                    v66Var2.i0(r);
                    vi2Var2.i(V);
                }
            }
        }
        v66Var2.p.l = v66Var2.q.h() == 0 && v66Var2.q.e() == 0;
        v66Var2.p.getClass();
        v66Var2.p.i = 0;
        boolean z12 = r66Var.d;
        int i12 = r66Var.b;
        if (z12) {
            v66Var2.n1(i12, r66Var.c);
            t66 t66Var2 = v66Var2.p;
            t66Var2.h = j2;
            v66Var2.G0(vi2Var2, t66Var2, ua9Var2, false);
            t66 t66Var3 = v66Var2.p;
            i3 = t66Var3.b;
            int i13 = t66Var3.d;
            int i14 = t66Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            v66Var2.m1(r66Var.b, r66Var.c);
            t66 t66Var4 = v66Var2.p;
            t66Var4.h = g;
            t66Var4.d += t66Var4.e;
            v66Var2.G0(vi2Var2, t66Var4, ua9Var2, false);
            t66 t66Var5 = v66Var2.p;
            i2 = t66Var5.b;
            int i15 = t66Var5.c;
            if (i15 > 0) {
                v66Var2.n1(i13, i3);
                t66 t66Var6 = v66Var2.p;
                t66Var6.h = i15;
                v66Var2.G0(vi2Var2, t66Var6, ua9Var2, false);
                i3 = v66Var2.p.b;
            }
        } else {
            v66Var2.m1(i12, r66Var.c);
            t66 t66Var7 = v66Var2.p;
            t66Var7.h = g;
            v66Var2.G0(vi2Var2, t66Var7, ua9Var2, false);
            t66 t66Var8 = v66Var2.p;
            i2 = t66Var8.b;
            int i16 = t66Var8.d;
            int i17 = t66Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            v66Var2.n1(r66Var.b, r66Var.c);
            t66 t66Var9 = v66Var2.p;
            t66Var9.h = j2;
            t66Var9.d += t66Var9.e;
            v66Var2.G0(vi2Var2, t66Var9, ua9Var2, false);
            t66 t66Var10 = v66Var2.p;
            i3 = t66Var10.b;
            int i18 = t66Var10.c;
            if (i18 > 0) {
                v66Var2.m1(i16, i2);
                t66 t66Var11 = v66Var2.p;
                t66Var11.h = i18;
                v66Var2.G0(vi2Var2, t66Var11, ua9Var2, false);
                i2 = v66Var2.p.b;
            }
        }
        if (v66Var2.r() > 0) {
            if (v66Var2.v ^ v66Var2.w) {
                int R02 = v66Var2.R0(i2, vi2Var2, ua9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = v66Var2.S0(i4, vi2Var2, ua9Var2, false);
            } else {
                int S0 = v66Var2.S0(i3, vi2Var2, ua9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = v66Var2.R0(i5, vi2Var2, ua9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (ua9Var2.k && v66Var2.r() != 0 && !ua9Var2.g && v66Var2.x0()) {
            List list2 = (List) vi2Var2.f;
            int size = list2.size();
            int G = ia9.G(v66Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                xa9 xa9Var = (xa9) list2.get(i19);
                boolean j3 = xa9Var.j();
                View view3 = xa9Var.a;
                if (!j3) {
                    boolean z13 = xa9Var.c() < G ? true : z;
                    boolean z14 = v66Var2.v;
                    bt2 bt2Var10 = v66Var2.q;
                    if (z13 != z14) {
                        i20 += bt2Var10.b(view3);
                    } else {
                        i21 += bt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            v66Var2.p.k = list2;
            if (i20 > 0) {
                v66Var2.n1(ia9.G(v66Var2.U0()), i3);
                t66 t66Var12 = v66Var2.p;
                t66Var12.h = i20;
                r5 = 0;
                t66Var12.c = 0;
                t66Var12.a(null);
                v66Var2.G0(vi2Var2, v66Var2.p, ua9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                v66Var2.m1(ia9.G(v66Var2.T0()), i2);
                t66 t66Var13 = v66Var2.p;
                t66Var13.h = i21;
                t66Var13.c = r5;
                list = null;
                t66Var13.a(null);
                v66Var2.G0(vi2Var2, v66Var2.p, ua9Var2, r5);
            } else {
                list = null;
            }
            v66Var2.p.k = list;
        }
        if (ua9Var2.g) {
            r66Var.c();
        } else {
            bt2 bt2Var11 = v66Var2.q;
            bt2Var11.a = bt2Var11.k();
        }
        v66Var2.s = v66Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = ia9.G(view);
        int G2 = ia9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        bt2 bt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, bt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, bt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, bt2Var.d(view2));
        } else {
            g1(G2, bt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // ia9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // ia9
    public void b0(ua9 ua9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(vi2 vi2Var, t66 t66Var) {
        xa9 U;
        xa9 U2;
        if (!t66Var.a || t66Var.l) {
            return;
        }
        int i = t66Var.g;
        int i2 = t66Var.i;
        if (t66Var.f != -1) {
            d1(vi2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(vi2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(vi2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(vi2 vi2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, vi2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, vi2Var);
                }
            }
        }
    }

    @Override // ia9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // ia9
    public final u66 d0() {
        u66 u66Var = this.B;
        if (u66Var != null) {
            u66 u66Var2 = new u66();
            u66Var2.a = u66Var.a;
            u66Var2.b = u66Var.b;
            u66Var2.c = u66Var.c;
            return u66Var2;
        }
        u66 u66Var3 = new u66();
        if (r() <= 0) {
            u66Var3.a = -1;
            return u66Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        u66Var3.c = z;
        if (z) {
            View T0 = T0();
            u66Var3.b = this.q.f() - this.q.a(T0);
            u66Var3.a = ((ja9) T0.getLayoutParams()).b();
            return u66Var3;
        }
        View U0 = U0();
        u66Var3.a = ia9.G(U0);
        u66Var3.b = this.q.d(U0) - this.q.j();
        return u66Var3;
    }

    public void d1(vi2 vi2Var, int i, int i2) {
        xa9 U;
        xa9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(vi2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(vi2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // ia9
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

    public final int f1(int i, vi2 vi2Var, ua9 ua9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, ua9Var);
        t66 t66Var = this.p;
        int G0 = G0(vi2Var, t66Var, ua9Var, false) + t66Var.g;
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

    @Override // ia9
    public int h(ua9 ua9Var) {
        return B0(ua9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        u66 u66Var = this.B;
        if (u66Var != null) {
            u66Var.a = -1;
        }
        k0();
    }

    @Override // ia9
    public int i(ua9 ua9Var) {
        return C0(ua9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        lw7 lw7Var;
        if (i != 0 && i != 1) {
            no5.i(mk9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                lw7Var = new lw7(this, (byte) 0);
            } else {
                if (i != 1) {
                    no5.i("invalid orientation");
                    return;
                }
                lw7Var = new lw7(this, (byte) 1);
            }
            this.q = lw7Var;
            this.C.a = lw7Var;
            this.o = i;
            k0();
        }
    }

    @Override // ia9
    public int j(ua9 ua9Var) {
        return A0(ua9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // ia9
    public int k(ua9 ua9Var) {
        return B0(ua9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // ia9
    public int l(ua9 ua9Var) {
        return C0(ua9Var);
    }

    @Override // ia9
    public int l0(int i, vi2 vi2Var, ua9 ua9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, vi2Var, ua9Var);
    }

    public final void l1(int i, int i2, boolean z, ua9 ua9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(ua9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        t66 t66Var = this.p;
        int i3 = z2 ? max2 : max;
        t66Var.h = i3;
        if (!z2) {
            max = max2;
        }
        t66Var.i = max;
        if (z2) {
            t66Var.h = this.q.g() + i3;
            View T0 = T0();
            t66 t66Var2 = this.p;
            t66Var2.e = this.v ? -1 : 1;
            int G = ia9.G(T0);
            t66 t66Var3 = this.p;
            t66Var2.d = G + t66Var3.e;
            t66Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            t66 t66Var4 = this.p;
            t66Var4.h = this.q.j() + t66Var4.h;
            t66 t66Var5 = this.p;
            t66Var5.e = this.v ? 1 : -1;
            int G2 = ia9.G(U0);
            t66 t66Var6 = this.p;
            t66Var5.d = G2 + t66Var6.e;
            t66Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        t66 t66Var7 = this.p;
        t66Var7.c = i2;
        if (z) {
            t66Var7.c = i2 - j;
        }
        t66Var7.g = j;
    }

    @Override // ia9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        u66 u66Var = this.B;
        if (u66Var != null) {
            u66Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        t66 t66Var = this.p;
        t66Var.e = this.v ? -1 : 1;
        t66Var.d = i;
        t66Var.f = 1;
        t66Var.b = i2;
        t66Var.g = TLObject.FLAG_31;
    }

    @Override // ia9
    public int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        if (this.o) {
            return f1(i, vi2Var, ua9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        t66 t66Var = this.p;
        t66Var.d = i;
        t66Var.e = this.v ? 1 : -1;
        t66Var.f = -1;
        t66Var.b = i2;
        t66Var.g = TLObject.FLAG_31;
    }

    @Override // ia9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(ua9 ua9Var, int[] iArr) {
        int i;
        int V0 = V0(ua9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(ua9 ua9Var, t66 t66Var, qo qoVar) {
        int i = t66Var.d;
        if (i < 0 || i >= ua9Var.b()) {
            return;
        }
        qoVar.b(i, Math.max(0, t66Var.g));
    }

    public v66() {
        this(1, false);
    }

    public void Z0(vi2 vi2Var, ua9 ua9Var, r66 r66Var, int i) {
    }
}
