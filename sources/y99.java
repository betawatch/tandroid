// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class y99 {
    public vy6 a;
    public RecyclerView b;
    public final vn4 c;
    public final vn4 d;
    public ja9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public y99() {
        ui4 ui4Var = new ui4((Object) this, (byte) 28);
        r29 r29Var = new r29((Object) this, (byte) 2);
        this.c = new vn4(ui4Var);
        this.d = new vn4(r29Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((z99) view.getLayoutParams()).b();
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        z99 z99Var = (z99) view.getLayoutParams();
        Rect rect = z99Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) z99Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) z99Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == 1073741824) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s(boolean z, int i, int i2, int i3, int i4) {
        int max = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 != 0) {
                        }
                    }
                    i4 = max;
                }
                i2 = 0;
                i4 = 0;
            }
            i2 = 1073741824;
        } else {
            if (i4 < 0) {
                if (i4 != -1) {
                    if (i4 == -2) {
                        if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                            i4 = max;
                            i2 = Integer.MIN_VALUE;
                        } else {
                            i4 = max;
                            i2 = 0;
                        }
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i4 = max;
            }
            i2 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int v(View view) {
        return view.getBottom() + ((z99) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((z99) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        na9 V = RecyclerView.V(view);
        V.l &= -129;
        V.o();
        V.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((z99) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((z99) view.getLayoutParams()).b.top;
    }

    public final int A() {
        RecyclerView recyclerView = this.b;
        r99 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.b();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int F() {
        return E();
    }

    public int H(wh2 wh2Var, ka9 ka9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.x == null || !e()) {
            return 1;
        }
        return this.b.x.b();
    }

    public int I() {
        return E();
    }

    public int J() {
        return (this.n - E()) - B();
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((z99) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.w;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void L(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.b;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            kr5.i("View should be fully attached to be ignored".concat(this.b.D()));
            return;
        }
        na9 V = RecyclerView.V(view);
        V.a(128);
        this.b.f.r(V);
    }

    public void O(View view) {
        z99 z99Var = (z99) view.getLayoutParams();
        Rect Y = this.b.Y(view);
        int i = Y.left + Y.right;
        int i2 = Y.top + Y.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin + ((ViewGroup.MarginLayoutParams) z99Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) z99Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) z99Var).topMargin + ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) z99Var).height);
        if (t0(view, s, s2, z99Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, wh2 wh2Var, ka9 ka9Var);

    public void R(wh2 wh2Var, ka9 ka9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(TLObject.FLAG_13);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(TLObject.FLAG_12);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(wh2Var, ka9Var), u(wh2Var, ka9Var), false, 0));
    }

    public void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        v4Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(e() ? G(view) : 0, 1, d() ? G(view) : 0, 1, false, false));
    }

    public final void T(View view, v4 v4Var) {
        na9 V = RecyclerView.V(view);
        if (V == null || V.j()) {
            return;
        }
        vy6 vy6Var = this.a;
        if (((ArrayList) vy6Var.d).contains(V.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        S(recyclerView.b, recyclerView.v0, view, v4Var);
    }

    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        Y();
    }

    public final void a(int i, View view, boolean z) {
        na9 V = RecyclerView.V(view);
        if (z || V.j()) {
            ps psVar = (ps) this.b.f.b;
            dkc dkcVar = (dkc) psVar.get(V);
            if (dkcVar == null) {
                dkcVar = dkc.a();
                psVar.put(V, dkcVar);
            }
            dkcVar.a |= 1;
        } else {
            this.b.f.q(V);
        }
        z99 z99Var = (z99) view.getLayoutParams();
        if (V.s() || V.k()) {
            if (V.k()) {
                V.p.l(V);
            } else {
                V.l &= -33;
            }
            this.a.s(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            vy6 vy6Var = this.a;
            if (parent == recyclerView) {
                hh2 hh2Var = (hh2) vy6Var.c;
                int indexOfChild = ((RecyclerView) ((r29) vy6Var.b).b).indexOfChild(view);
                int s = (indexOfChild == -1 || hh2Var.w(indexOfChild)) ? -1 : indexOfChild - hh2Var.s(indexOfChild);
                if (i == -1) {
                    i = this.a.K();
                }
                if (s == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.D());
                }
                if (s != i) {
                    y99 y99Var = this.b.y;
                    View q = y99Var.q(s);
                    if (q == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + s + y99Var.b.toString());
                    }
                    y99Var.q(s);
                    y99Var.a.z(s);
                    z99 z99Var2 = (z99) q.getLayoutParams();
                    na9 V2 = RecyclerView.V(q);
                    boolean j = V2.j();
                    RecyclerView recyclerView2 = y99Var.b;
                    if (j) {
                        ps psVar2 = (ps) recyclerView2.f.b;
                        dkc dkcVar2 = (dkc) psVar2.get(V2);
                        if (dkcVar2 == null) {
                            dkcVar2 = dkc.a();
                            psVar2.put(V2, dkcVar2);
                        }
                        dkcVar2.a |= 1;
                    } else {
                        recyclerView2.f.q(V2);
                    }
                    y99Var.a.s(q, i, z99Var2, V2.j());
                }
            } else {
                vy6Var.r(i, view, false);
                z99Var.c = true;
                ja9 ja9Var = this.e;
                if (ja9Var != null && ja9Var.e) {
                    ja9Var.b.getClass();
                    if (RecyclerView.T(view) == ja9Var.a) {
                        ja9Var.f = view;
                    }
                }
            }
        }
        if (z99Var.d) {
            V.a.invalidate();
            z99Var.d = false;
        }
    }

    public abstract void a0(wh2 wh2Var, ka9 ka9Var);

    public abstract void b(String str);

    public abstract void b0(ka9 ka9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Y(view));
        }
    }

    public void c0(wh2 wh2Var, ka9 ka9Var, int i, int i2) {
        this.b.r(i, i2);
    }

    public abstract boolean d();

    public abstract z56 d0();

    public abstract boolean e();

    public boolean f(z99 z99Var) {
        return true;
    }

    public final void f0(wh2 wh2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.V(q(r)).r()) {
                h0(r, wh2Var);
            }
        }
    }

    public final void g0(wh2 wh2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) wh2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) wh2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((na9) arrayList.get(i)).a;
            na9 V = RecyclerView.V(view);
            if (!V.r()) {
                V.q(false);
                if (V.l()) {
                    this.b.removeDetachedView(view, false);
                }
                w99 w99Var = this.b.d0;
                if (w99Var != null) {
                    w99Var.f(V);
                }
                V.q(true);
                na9 V2 = RecyclerView.V(view);
                V2.p = null;
                V2.q = false;
                V2.l &= -33;
                wh2Var.i(V2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) wh2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(ka9 ka9Var);

    public final void h0(int i, wh2 wh2Var) {
        View q = q(i);
        if (RecyclerView.V(q).r()) {
            return;
        }
        i0(i);
        wh2Var.h(q);
    }

    public abstract int i(ka9 ka9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            vy6 vy6Var = this.a;
            int P = vy6Var.P(i);
            r29 r29Var = (r29) vy6Var.b;
            View childAt = ((RecyclerView) r29Var.b).getChildAt(P);
            if (childAt != null) {
                if (((hh2) vy6Var.c).y(P)) {
                    vy6Var.A0(childAt);
                }
                r29Var.N(P);
            }
        }
    }

    public abstract int j(ka9 ka9Var);

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r7.bottom - r9) > r3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int[] t = t(view, rect);
        int i = t[0];
        int i2 = t[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int C = C();
                int E = E();
                int D = this.m - D();
                int B = this.n - B();
                Rect rect2 = this.b.r;
                RecyclerView.W(focusedChild, rect2);
                if (rect2.left - i < D) {
                    if (rect2.right - i > C) {
                        if (rect2.top - i2 < B) {
                        }
                    }
                }
            }
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (z) {
                recyclerView.scrollBy(i, i2);
                return true;
            }
            recyclerView.z0(i, i2, null);
            return true;
        }
        return false;
    }

    public abstract int k(ka9 ka9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(ka9 ka9Var);

    public abstract int l0(int i, wh2 wh2Var, ka9 ka9Var);

    public final View m(int i) {
        int r = r();
        if (r == 0) {
            return null;
        }
        int G = i - G(q(0));
        if (G >= 0 && G < r) {
            View q = q(G);
            if (G(q) == i) {
                return q;
            }
        }
        int r2 = r();
        for (int i2 = 0; i2 < r2; i2++) {
            View q2 = q(i2);
            na9 V = RecyclerView.V(q2);
            if (V != null && V.c() == i && !V.r() && (this.b.v0.g || !V.j())) {
                return q2;
            }
        }
        return null;
    }

    public abstract void m0(int i);

    public z99 n() {
        return new z99(-2, -2);
    }

    public abstract int n0(int i, wh2 wh2Var, ka9 ka9Var);

    public z99 o(Context context, AttributeSet attributeSet) {
        return new z99(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), TLObject.FLAG_30));
    }

    public z99 p(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof z99 ? new z99((z99) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new z99((ViewGroup.MarginLayoutParams) layoutParams) : new z99(layoutParams);
    }

    public final void p0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.R0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.R0;
        }
    }

    public final View q(int i) {
        vy6 vy6Var = this.a;
        if (vy6Var != null) {
            return vy6Var.J(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zjc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        vy6 vy6Var = this.a;
        if (vy6Var != null) {
            return vy6Var.K();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.r(i, i2);
            return;
        }
        int i3 = TLObject.FLAG_31;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.W(q, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.r.set(i6, i4, i3, i5);
        q0(this.b.r, i, i2);
    }

    public final void s0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.m = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.e;
            this.m = recyclerView.getWidth();
            this.n = recyclerView.getHeight();
        }
        this.k = TLObject.FLAG_30;
        this.l = TLObject.FLAG_30;
    }

    public int[] t(View view, Rect rect) {
        int C = C();
        int E = E();
        int D = this.m - D();
        int B = this.n - B();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - C;
        int min = Math.min(0, i);
        int i2 = top - E;
        int min2 = Math.min(0, i2);
        int i3 = width - D;
        int max = Math.max(0, i3);
        int max2 = Math.max(0, height - B);
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zjc.a;
        if (recyclerView.getLayoutDirection() != 1) {
            if (min == 0) {
                min = Math.min(i, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i3);
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        return new int[]{max, min2};
    }

    public final boolean t0(View view, int i, int i2, z99 z99Var) {
        return (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) z99Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) z99Var).height)) ? false : true;
    }

    public int u(wh2 wh2Var, ka9 ka9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.x == null || !d()) {
            return 1;
        }
        return this.b.x.b();
    }

    public void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        b66 b66Var = new b66(recyclerView.getContext());
        b66Var.a = i;
        v0(b66Var);
    }

    public final void v0(ja9 ja9Var) {
        ja9 ja9Var2 = this.e;
        if (ja9Var2 != null && ja9Var != ja9Var2 && ja9Var2.e) {
            ja9Var2.h();
        }
        this.e = ja9Var;
        RecyclerView recyclerView = this.b;
        ja9Var.getClass();
        recyclerView.P0 = true;
        ma9 ma9Var = recyclerView.s0;
        RecyclerView recyclerView2 = ma9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(ma9Var);
            ma9Var.c.abortAnimation();
        }
        if (ja9Var.h) {
            Log.w("RecyclerView", "An instance of " + ja9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + ja9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        ja9Var.b = recyclerView;
        ja9Var.c = this;
        int i = ja9Var.a;
        if (i == -1) {
            kr5.i("Invalid target position");
            return;
        }
        recyclerView.v0.a = i;
        ja9Var.e = true;
        ja9Var.d = true;
        ja9Var.f = recyclerView.y.m(i);
        ja9Var.e();
        ja9Var.b.s0.a();
        ja9Var.h = true;
    }

    public abstract boolean x0();

    public int z() {
        return A();
    }

    public void P() {
    }

    public void Y() {
    }

    public void e0() {
    }

    public void V(RecyclerView recyclerView) {
    }

    public void U(RecyclerView recyclerView, int i, int i2) {
    }

    public void W(RecyclerView recyclerView, int i, int i2) {
    }

    public void X(RecyclerView recyclerView, int i, int i2) {
    }
}
