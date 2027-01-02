// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class z85 extends h66 {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public mq O;
    public final Rect P;

    public z85(int i) {
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new zc3((byte) 1);
        this.P = new Rect();
        x1(i);
    }

    @Override // k89
    public int H(bh2 bh2Var, w89 w89Var) {
        if (!this.o) {
            return this.J;
        }
        if (w89Var.b() < 1) {
            return 0;
        }
        return s1(w89Var.b() - 1, bh2Var, w89Var) + 1;
    }

    @Override // h66
    public final View P0(bh2 bh2Var, w89 w89Var, int i, int i2, int i3) {
        F0();
        int j = this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = k89.G(q);
            if (G >= 0 && G < i3 && t1(G, bh2Var, w89Var) == 0) {
                if (((l89) q.getLayoutParams()).a.j()) {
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

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d8, code lost:
    
        if (r13 == (r2 > r15)) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ff, code lost:
    
        if (r13 == (r2 > r8)) goto L73;
     */
    @Override // h66, k89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View Q(View view, int i, bh2 bh2Var, w89 w89Var) {
        View I;
        int r;
        int i2;
        int i3;
        View view2;
        View view3;
        int i4;
        int i5;
        bh2 bh2Var2 = bh2Var;
        w89 w89Var2 = w89Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (I = recyclerView.I(view)) == null || ((ArrayList) this.a.d).contains(I)) {
            I = null;
        }
        if (I != null) {
            y85 y85Var = (y85) I.getLayoutParams();
            int i6 = y85Var.e;
            int i7 = y85Var.f + i6;
            if (super.Q(view, i, bh2Var, w89Var) != null) {
                if ((E0(i) == 1) != this.v) {
                    i3 = r() - 1;
                    r = -1;
                    i2 = -1;
                } else {
                    r = r();
                    i2 = 1;
                    i3 = 0;
                }
                boolean z = this.o && X0();
                int s1 = s1(i3, bh2Var2, w89Var2);
                View view4 = null;
                int i8 = -1;
                int i9 = -1;
                int i10 = 0;
                int i11 = i3;
                int i12 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i11 == r) {
                        break;
                    }
                    int s12 = s1(i11, bh2Var2, w89Var2);
                    View q = q(i11);
                    if (q == I) {
                        break;
                    }
                    if (q.hasFocusable() && s12 != s1) {
                        if (view4 != null) {
                            break;
                        }
                        view3 = I;
                        i5 = i10;
                        i4 = r;
                    } else {
                        y85 y85Var2 = (y85) q.getLayoutParams();
                        int i13 = y85Var2.e;
                        view3 = I;
                        int i14 = y85Var2.f + i13;
                        if (q.hasFocusable() && i13 == i6 && i14 == i7) {
                            return q;
                        }
                        if (!(q.hasFocusable() && view4 == null) && (q.hasFocusable() || view2 != null)) {
                            i4 = r;
                            int min = Math.min(i14, i7) - Math.max(i13, i6);
                            if (q.hasFocusable()) {
                                if (min <= i10) {
                                    if (min == i10) {
                                    }
                                    i5 = i10;
                                }
                                i5 = i10;
                            } else {
                                if (view4 == null) {
                                    i5 = i10;
                                    if (!(this.c.N(q) && this.d.N(q))) {
                                        if (min <= i12) {
                                            if (min == i12) {
                                            }
                                        }
                                    }
                                }
                                i5 = i10;
                            }
                        } else {
                            i5 = i10;
                            i4 = r;
                        }
                        boolean hasFocusable = q.hasFocusable();
                        int i15 = y85Var2.e;
                        if (hasFocusable) {
                            i10 = Math.min(i14, i7) - Math.max(i13, i6);
                            view4 = q;
                            i9 = i15;
                            view5 = view2;
                        } else {
                            i12 = Math.min(i14, i7) - Math.max(i13, i6);
                            i8 = i15;
                            i10 = i5;
                            view5 = q;
                        }
                        i11 += i2;
                        bh2Var2 = bh2Var;
                        w89Var2 = w89Var;
                        I = view3;
                        r = i4;
                    }
                    view5 = view2;
                    i10 = i5;
                    i11 += i2;
                    bh2Var2 = bh2Var;
                    w89Var2 = w89Var;
                    I = view3;
                    r = i4;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // k89
    public void S(bh2 bh2Var, w89 w89Var, View view, x4 x4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof y85)) {
            T(view, x4Var);
            return;
        }
        y85 y85Var = (y85) layoutParams;
        int s1 = s1(y85Var.a(), bh2Var, w89Var);
        boolean z = this.o;
        int i = y85Var.e;
        int i2 = y85Var.f;
        if (z) {
            int i3 = this.J;
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(s1, 1, i, i2, i3 > 1 && i2 == i3, false));
        } else {
            int i4 = this.J;
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, s1, 1, i4 > 1 && i2 == i4, false));
        }
    }

    @Override // k89
    public void U(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // k89
    public void V(RecyclerView recyclerView) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // k89
    public void W(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // k89
    public void X(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r21.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        return;
     */
    @Override // h66
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Y0(bh2 bh2Var, w89 w89Var, f66 f66Var, e66 e66Var) {
        int i;
        int i2;
        int i3;
        int s;
        int i4;
        View c;
        int i5 = this.q.i();
        int i6 = 0;
        boolean z = i5 != 1073741824;
        int i7 = r() > 0 ? this.K[this.J] : 0;
        if (z) {
            y1();
        }
        boolean z2 = f66Var.e == 1;
        int i8 = this.J;
        if (!z2) {
            i8 = t1(f66Var.d, bh2Var, w89Var) + u1(f66Var.d, bh2Var, w89Var);
        }
        int i9 = 0;
        while (i9 < this.J && f66Var.b(w89Var) && i8 > 0) {
            int i10 = f66Var.d;
            int u1 = u1(i10, bh2Var, w89Var);
            if (u1 > this.J) {
                ld6.l(dja.k(sr2.p("Item at position ", i10, " requires ", u1, " spans but GridLayoutManager has only "), this.J, " spans."));
                return;
            }
            i8 -= u1;
            if (i8 < 0 || (c = f66Var.c(bh2Var)) == null) {
                break;
            }
            this.L[i9] = c;
            i9++;
        }
        o1(i9, bh2Var, w89Var, z2);
        float f = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            View view = this.L[i12];
            if (f66Var.k == null) {
                if (z2) {
                    a(-1, view, false);
                } else {
                    a(0, view, false);
                }
            } else if (z2) {
                a(-1, view, true);
            } else {
                a(0, view, true);
            }
            c(view, this.P);
            v1(i5, view, false);
            int b = this.q.b(view);
            if (b > i11) {
                i11 = b;
            }
            float c2 = (this.q.c(view) * 1.0f) / ((y85) view.getLayoutParams()).f;
            if (c2 > f) {
                f = c2;
            }
        }
        if (z) {
            this.K = p1(this.J, Math.max(Math.round(f * this.J), i7), this.K);
            i11 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                View view2 = this.L[i13];
                v1(TLObject.FLAG_30, view2, true);
                int b2 = this.q.b(view2);
                if (b2 > i11) {
                    i11 = b2;
                }
            }
        }
        for (int i14 = 0; i14 < i9; i14++) {
            View view3 = this.L[i14];
            if (this.q.b(view3) != i11) {
                y85 y85Var = (y85) view3.getLayoutParams();
                Rect rect = y85Var.b;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) y85Var).topMargin + ((ViewGroup.MarginLayoutParams) y85Var).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) y85Var).leftMargin + ((ViewGroup.MarginLayoutParams) y85Var).rightMargin;
                int r1 = r1(y85Var.e, y85Var.f);
                if (this.o) {
                    i4 = k89.s(false, r1, TLObject.FLAG_30, i16, ((ViewGroup.MarginLayoutParams) y85Var).width);
                    s = View.MeasureSpec.makeMeasureSpec(i11 - i15, TLObject.FLAG_30);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, TLObject.FLAG_30);
                    s = k89.s(false, r1, TLObject.FLAG_30, i15, ((ViewGroup.MarginLayoutParams) y85Var).height);
                    i4 = makeMeasureSpec;
                }
                w1(i4, s, view3, true);
            }
        }
        e66Var.a = i11;
        boolean z3 = this.o;
        int i17 = f66Var.f;
        int i18 = f66Var.b;
        if (!z3) {
            if (i17 == -1) {
                i = i18 - i11;
                i2 = i18;
                i18 = 0;
            } else {
                int i19 = i11 + i18;
                i = i18;
                i18 = 0;
                i2 = i19;
            }
            i3 = i18;
        } else if (i17 == -1) {
            int i20 = i18 - i11;
            i3 = i18;
            i2 = 0;
            i18 = i20;
            i = 0;
        } else {
            i3 = i11 + i18;
            i = 0;
            i2 = 0;
        }
        while (true) {
            View[] viewArr = this.L;
            if (i6 >= i9) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view4 = viewArr[i6];
            y85 y85Var2 = (y85) view4.getLayoutParams();
            if (!this.o) {
                i18 = E() + this.K[y85Var2.e];
                i3 = this.q.c(view4) + i18;
            } else if (X0()) {
                int C = C() + this.K[this.J - y85Var2.e];
                i2 = C;
                i = C - this.q.c(view4);
            } else {
                i = C() + this.K[y85Var2.e];
                i2 = this.q.c(view4) + i;
            }
            k89.N(view4, i, i18, i2, i3);
            if (y85Var2.a.j() || y85Var2.a.m()) {
                e66Var.c = true;
            }
            e66Var.d |= view4.hasFocusable();
            i6++;
        }
    }

    @Override // k89
    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // h66
    public final void Z0(bh2 bh2Var, w89 w89Var, d66 d66Var, int i) {
        y1();
        if (w89Var.b() > 0 && !w89Var.g) {
            boolean z = i == 1;
            int t1 = t1(d66Var.b, bh2Var, w89Var);
            if (z) {
                while (t1 > 0) {
                    int i2 = d66Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    d66Var.b = i3;
                    t1 = t1(i3, bh2Var, w89Var);
                }
            } else {
                int b = w89Var.b() - 1;
                int i4 = d66Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int t12 = t1(i5, bh2Var, w89Var);
                    if (t12 <= t1) {
                        break;
                    }
                    i4 = i5;
                    t1 = t12;
                }
                d66Var.b = i4;
            }
        }
        q1();
    }

    @Override // h66, k89
    public void a0(bh2 bh2Var, w89 w89Var) {
        boolean z = w89Var.g;
        SparseIntArray sparseIntArray = this.N;
        SparseIntArray sparseIntArray2 = this.M;
        if (z) {
            int r = r();
            for (int i = 0; i < r; i++) {
                y85 y85Var = (y85) q(i).getLayoutParams();
                int a = y85Var.a();
                sparseIntArray2.put(a, y85Var.f);
                sparseIntArray.put(a, y85Var.e);
            }
        }
        super.a0(bh2Var, w89Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // h66, k89
    public final void b0(w89 w89Var) {
        super.b0(w89Var);
        this.I = false;
    }

    @Override // k89
    public final boolean f(l89 l89Var) {
        return l89Var instanceof y85;
    }

    @Override // h66, k89
    public final int h(w89 w89Var) {
        return B0(w89Var);
    }

    @Override // h66, k89
    public final int i(w89 w89Var) {
        return C0(w89Var);
    }

    @Override // h66, k89
    public int k(w89 w89Var) {
        return B0(w89Var);
    }

    @Override // h66
    public final void k1(boolean z) {
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // h66, k89
    public int l(w89 w89Var) {
        return C0(w89Var);
    }

    @Override // h66, k89
    public final int l0(int i, bh2 bh2Var, w89 w89Var) {
        y1();
        q1();
        return super.l0(i, bh2Var, w89Var);
    }

    @Override // k89
    public final l89 n() {
        return !this.o ? new y85(-2, -1) : new y85(-1, -2);
    }

    @Override // h66, k89
    public int n0(int i, bh2 bh2Var, w89 w89Var) {
        y1();
        q1();
        return super.n0(i, bh2Var, w89Var);
    }

    @Override // k89
    public final l89 o(Context context, AttributeSet attributeSet) {
        y85 y85Var = new y85(context, attributeSet);
        y85Var.e = -1;
        y85Var.f = 0;
        return y85Var;
    }

    public final void o1(int i, bh2 bh2Var, w89 w89Var, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.L[i2];
            y85 y85Var = (y85) view.getLayoutParams();
            int u1 = u1(((l89) view.getLayoutParams()).a(), bh2Var, w89Var);
            y85Var.f = u1;
            y85Var.e = i5;
            i5 += u1;
            i2 += i4;
        }
    }

    @Override // k89
    public final l89 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            y85 y85Var = new y85((ViewGroup.MarginLayoutParams) layoutParams);
            y85Var.e = -1;
            y85Var.f = 0;
            return y85Var;
        }
        y85 y85Var2 = new y85(layoutParams);
        y85Var2.e = -1;
        y85Var2.f = 0;
        return y85Var2;
    }

    public int[] p1(int i, int i2, int[] iArr) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // k89
    public final void q0(Rect rect, int i, int i2) {
        int g;
        int g2;
        if (this.K == null) {
            super.q0(rect, i, i2);
        }
        int D = D() + C();
        int B = B() + E();
        if (this.o) {
            int height = rect.height() + B;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = eqf.a;
            g2 = k89.g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.K;
            g = k89.g(i, iArr[iArr.length - 1] + D, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + D;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = eqf.a;
            g = k89.g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.K;
            g2 = k89.g(i2, iArr2[iArr2.length - 1] + B, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(g, g2);
    }

    public final void q1() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    public final int r1(int i, int i2) {
        if (!this.o || !X0()) {
            int[] iArr = this.K;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.K;
        int i3 = this.J - i;
        return iArr2[i3] - iArr2[i3 - i2];
    }

    public final int s1(int i, bh2 bh2Var, w89 w89Var) {
        if (!w89Var.g) {
            return this.O.g(i, this.J);
        }
        int b = bh2Var.b(i);
        if (b != -1) {
            return this.O.g(b, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    public final int t1(int i, bh2 bh2Var, w89 w89Var) {
        if (!w89Var.g) {
            return this.O.h(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = bh2Var.b(i);
        if (b != -1) {
            return this.O.h(b, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // k89
    public int u(bh2 bh2Var, w89 w89Var) {
        if (this.o) {
            return this.J;
        }
        if (w89Var.b() < 1) {
            return 0;
        }
        return s1(w89Var.b() - 1, bh2Var, w89Var) + 1;
    }

    public final int u1(int i, bh2 bh2Var, w89 w89Var) {
        if (!w89Var.g) {
            return this.O.i(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = bh2Var.b(i);
        if (b != -1) {
            return this.O.i(b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public void v1(int i, View view, boolean z) {
        int i2;
        int i3;
        y85 y85Var = (y85) view.getLayoutParams();
        Rect rect = y85Var.b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) y85Var).topMargin + ((ViewGroup.MarginLayoutParams) y85Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) y85Var).leftMargin + ((ViewGroup.MarginLayoutParams) y85Var).rightMargin;
        int r1 = r1(y85Var.e, y85Var.f);
        if (this.o) {
            i3 = k89.s(false, r1, i, i5, ((ViewGroup.MarginLayoutParams) y85Var).width);
            i2 = k89.s(true, this.q.k(), this.l, i4, ((ViewGroup.MarginLayoutParams) y85Var).height);
        } else {
            int s = k89.s(false, r1, i, i4, ((ViewGroup.MarginLayoutParams) y85Var).height);
            int s2 = k89.s(true, this.q.k(), this.k, i5, ((ViewGroup.MarginLayoutParams) y85Var).width);
            i2 = s;
            i3 = s2;
        }
        w1(i3, i2, view, z);
    }

    public final void w1(int i, int i2, View view, boolean z) {
        l89 l89Var = (l89) view.getLayoutParams();
        if (z ? (this.g && k89.M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) l89Var).width) && k89.M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) l89Var).height)) ? false : true : t0(view, i, i2, l89Var)) {
            view.measure(i, i2);
        }
    }

    @Override // h66, k89
    public boolean x0() {
        return this.B == null && !this.I;
    }

    public final void x1(int i) {
        if (i == this.J) {
            return;
        }
        this.I = true;
        if (i < 1) {
            ld6.l(dja.j(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.J = i;
        this.O.j();
        k0();
    }

    public final void y1() {
        int B;
        int E;
        if (this.o) {
            B = this.m - D();
            E = C();
        } else {
            B = this.n - B();
            E = E();
        }
        int i = B - E;
        this.K = p1(this.J, i, this.K);
    }

    @Override // h66
    public final void z0(w89 w89Var, f66 f66Var, ep epVar) {
        int i = this.J;
        for (int i2 = 0; i2 < this.J && f66Var.b(w89Var) && i > 0; i2++) {
            int i3 = f66Var.d;
            epVar.b(i3, Math.max(0, f66Var.g));
            i -= this.O.i(i3);
            f66Var.d += f66Var.e;
        }
    }

    public z85(int i, boolean z) {
        super(1, z);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new zc3((byte) 1);
        this.P = new Rect();
        x1(i);
    }
}
