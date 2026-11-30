// default package

import android.net.Uri;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xh2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public xh2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(ub9 ub9Var, boolean z) {
        RecyclerView.n(ub9Var);
        if (ub9Var.e(TLObject.FLAG_14)) {
            ub9Var.p(0, TLObject.FLAG_14);
            hlc.l(ub9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            xa9 xa9Var = recyclerView.x;
            if (xa9Var != null) {
                xa9Var.A(ub9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(ub9Var);
            }
        }
        ub9Var.t = null;
        mb9 mb9Var = (mb9) this.g;
        if (mb9Var == null) {
            mb9Var = new mb9();
            this.g = mb9Var;
        }
        int i = ub9Var.f;
        ArrayList arrayList = mb9Var.b(i).a;
        if (((lb9) mb9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ub9Var.o();
        arrayList.add(ub9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        rb9 rb9Var = recyclerView.v0;
        if (i >= 0 && i < rb9Var.b()) {
            return !rb9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = jl9.l(i, "invalid position ", ". State item count is ");
        l.append(rb9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final xh2 c(r00 r00Var) {
        return new xh2((np4) this.c, (np4) this.d, this.a, this.b, r00Var, (k20) this.f, (xvb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((np4) this.c).t, "audio/raw");
    }

    public final void e(xa9 xa9Var, xa9 xa9Var2) {
        ((ArrayList) this.c).clear();
        f();
        mb9 mb9Var = (mb9) this.g;
        if (mb9Var == null) {
            mb9Var = new mb9();
            this.g = mb9Var;
        }
        if (xa9Var != null) {
            mb9Var.b--;
        }
        if (mb9Var.b == 0) {
            mb9Var.a();
        }
        if (xa9Var2 != null) {
            mb9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        pn pnVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = pnVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        pnVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ub9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ub9 V = RecyclerView.V(view);
        if (V.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (V.k()) {
            V.p.l(V);
        } else if (V.s()) {
            V.l &= -33;
        }
        i(V);
        if (recyclerView.d0 == null || V.i()) {
            return;
        }
        recyclerView.d0.f(V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ub9 ub9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pn pnVar = recyclerView.u0;
        boolean k = ub9Var.k();
        View view = ub9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ub9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ub9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ub9Var + recyclerView.D());
        }
        if (ub9Var.r()) {
            wd6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((ub9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = hlc.a;
            if (view.hasTransientState()) {
                z = true;
                if (ub9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || ub9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = ub9Var.c;
                            if (pnVar.b != null) {
                                int i2 = pnVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (pnVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((ub9) arrayList.get(i4)).c;
                                if (pnVar.b == null) {
                                    break;
                                }
                                int i6 = pnVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (pnVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, ub9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(ub9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.r(ub9Var);
                if (r5 && !z3 && z) {
                    ub9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (ub9Var.i()) {
        }
        recyclerView.f.r(ub9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        cb9 cb9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ub9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (cb9Var = recyclerView.d0) != null && !cb9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
            return;
        }
        if (V.h() && !V.j() && !recyclerView.x.b) {
            wd6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
            return;
        }
        V.p = this;
        V.q = false;
        ((ArrayList) this.c).add(V);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ub9 k(int i, long j) {
        ub9 ub9Var;
        int i2;
        int i3;
        ub9 ub9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        gb9 gb9Var;
        ub9 ub9Var3;
        View view;
        ub9 ub9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        rb9 rb9Var = recyclerView.v0;
        if (i < 0 || i >= rb9Var.b()) {
            StringBuilder o = ls2.o("Invalid item position ", i, "(", i, "). Item count:");
            o.append(rb9Var.b());
            o.append(recyclerView.D());
            throw new IndexOutOfBoundsException(o.toString());
        }
        if (rb9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        ub9Var2 = (ub9) ((ArrayList) this.d).get(i7);
                        if (!ub9Var2.s() && ub9Var2.c() == i) {
                            ub9Var2.a(32);
                            ub9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            ub9 ub9Var5 = (ub9) ((ArrayList) this.d).get(i8);
                            if (!ub9Var5.s()) {
                                ub9Var = null;
                                i2 = 1;
                                if (ub9Var5.e == c) {
                                    ub9Var5.a(32);
                                    ub9Var2 = ub9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ub9Var = null;
            i2 = 1;
            ub9Var2 = null;
            i3 = ub9Var2 != null ? i2 : 0;
        } else {
            ub9Var = null;
            i2 = 1;
            i3 = 0;
            ub9Var2 = null;
        }
        if (ub9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ub9Var4 = (ub9) arrayList.get(i9);
                if (!ub9Var4.s() && ub9Var4.c() == i && !ub9Var4.h() && (rb9Var.g || !ub9Var4.j())) {
                    ub9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = ub9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                ub9 V = RecyclerView.V(view);
                if (V.c() == i && !V.h() && !V.j()) {
                    break;
                }
                i10++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size4) {
                        ub9Var4 = ub9Var;
                        break;
                    }
                    ub9Var4 = (ub9) arrayList2.get(i11);
                    if (!ub9Var4.h() && ub9Var4.c() == i && !ub9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                ub9 V2 = RecyclerView.V(view);
                wz6 wz6Var = recyclerView.e;
                ih2 ih2Var = (ih2) wz6Var.c;
                int indexOfChild = ((RecyclerView) ((h44) wz6Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    wd6.h(view, "view is not a child, cannot hide ");
                    return ub9Var;
                }
                if (!ih2Var.x(indexOfChild)) {
                    llb.f(view, "trying to unhide a view that was not hidden");
                    return ub9Var;
                }
                ih2Var.o(indexOfChild);
                wz6Var.x0(view);
                wz6 wz6Var2 = recyclerView.e;
                ih2 ih2Var2 = (ih2) wz6Var2.c;
                int indexOfChild2 = ((RecyclerView) ((h44) wz6Var2.b).b).indexOfChild(view);
                int t = (indexOfChild2 == -1 || ih2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - ih2Var2.t(indexOfChild2);
                if (t == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    fhc.h(sb, recyclerView.D());
                    return ub9Var;
                }
                recyclerView.e.z(t);
                j(view);
                V2.a(8224);
                ub9Var4 = V2;
            }
            if (ub9Var4 != null) {
                if (ub9Var4.j()) {
                    i6 = rb9Var.g;
                } else {
                    int i12 = ub9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ub9Var4 + recyclerView.D());
                    }
                    if (rb9Var.g || recyclerView.x.d(ub9Var4.c) == ub9Var4.f) {
                        xa9 xa9Var = recyclerView.x;
                        if (!xa9Var.b || ub9Var4.e == xa9Var.c(ub9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    ub9Var4.a(4);
                    if (ub9Var4.k()) {
                        recyclerView.removeDetachedView(ub9Var4.a, false);
                        ub9Var4.p.l(ub9Var4);
                    } else if (ub9Var4.s()) {
                        ub9Var4.l &= -33;
                    }
                    i(ub9Var4);
                    ub9Var2 = ub9Var;
                } else {
                    ub9Var2 = ub9Var4;
                    i3 = i2;
                }
            } else {
                ub9Var2 = ub9Var4;
            }
        }
        if (ub9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder o2 = ls2.o("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                o2.append(rb9Var.b());
                o2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(o2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            xa9 xa9Var2 = recyclerView.x;
            if (xa9Var2.b) {
                long c2 = xa9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        ub9 ub9Var6 = (ub9) arrayList.get(size5);
                        long j3 = ub9Var6.e;
                        View view2 = ub9Var6.a;
                        if (j3 == c2 && !ub9Var6.s()) {
                            if (d == ub9Var6.f) {
                                ub9Var6.a(32);
                                if (ub9Var6.j() && !rb9Var.g) {
                                    ub9Var6.p(2, 14);
                                }
                                ub9Var2 = ub9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                ub9 V3 = RecyclerView.V(view2);
                                V3.p = null;
                                V3.q = false;
                                V3.l &= -33;
                                i(V3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            ub9 ub9Var7 = (ub9) arrayList2.get(size6);
                            if (ub9Var7.e != c2 || ub9Var7.f()) {
                                size6--;
                            } else if (d == ub9Var7.f) {
                                arrayList2.remove(size6);
                                ub9Var2 = ub9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        ub9Var2 = null;
                    }
                }
                if (ub9Var2 != null) {
                    ub9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (ub9Var2 == null) {
                mb9 mb9Var = (mb9) this.g;
                if (mb9Var == null) {
                    mb9Var = new mb9();
                    this.g = mb9Var;
                }
                lb9 lb9Var = (lb9) mb9Var.a.get(d);
                if (lb9Var != null) {
                    ArrayList arrayList5 = lb9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((ub9) arrayList5.get(size7)).f()) {
                                ub9Var3 = (ub9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                ub9Var3 = null;
                if (ub9Var3 != null) {
                    ub9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                ub9Var2 = ub9Var3;
            }
            if (ub9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((mb9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                ub9Var = null;
                ub9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(ub9Var2.a);
                if (K != null) {
                    ub9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                lb9 b = ((mb9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                ub9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = ub9Var2.a;
        if (i3 != 0 && !rb9Var.g && ub9Var2.e(TLObject.FLAG_13)) {
            ub9Var2.p(0, TLObject.FLAG_13);
            if (rb9Var.j) {
                recyclerView.r0(ub9Var2, recyclerView.d0.l(rb9Var, ub9Var2, cb9.b(ub9Var2) | TLObject.FLAG_12, ub9Var2.d()));
            }
        }
        if (rb9Var.g && ub9Var2.g()) {
            ub9Var2.g = i;
        } else if (!ub9Var2.g() || (ub9Var2.l & 2) != 0 || ub9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            ub9Var2.t = recyclerView;
            int i13 = ub9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((mb9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        gb9Var = (gb9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(gb9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        gb9Var = (gb9) layoutParams;
                    } else {
                        gb9Var = (gb9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(gb9Var);
                    }
                    gb9Var.a = ub9Var2;
                    gb9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return ub9Var2;
                }
            }
            xa9 xa9Var3 = recyclerView.x;
            xa9Var3.getClass();
            ub9Var2.c = f3;
            if (xa9Var3.b) {
                ub9Var2.e = xa9Var3.c(f3);
            }
            ub9Var2.p(i2, 519);
            int i14 = l5c.a;
            Trace.beginSection("RV OnBindView");
            xa9Var3.w(ub9Var2, f3, ub9Var2.d());
            ArrayList arrayList6 = ub9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            ub9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof gb9) {
                ((gb9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            lb9 b2 = ((mb9) this.g).b(ub9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = hlc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = hlc.e(view3);
                Object r4Var = e == null ? ub9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    ub9Var2.a(TLObject.FLAG_14);
                    hlc.l(view3, recyclerView.C0.e);
                }
            }
            if (rb9Var.g) {
                ub9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            gb9Var.a = ub9Var2;
            gb9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return ub9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        gb9Var.a = ub9Var2;
        gb9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return ub9Var2;
    }

    public final void l(ub9 ub9Var) {
        if (ub9Var.q) {
            ((ArrayList) this.d).remove(ub9Var);
        } else {
            ((ArrayList) this.c).remove(ub9Var);
        }
        ub9Var.p = null;
        ub9Var.q = false;
        ub9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        fb9 fb9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (fb9Var != null ? fb9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public xh2(np4 np4Var, np4 np4Var2, int i, int i2, r00 r00Var, k20 k20Var, xvb xvbVar, Object obj) {
        this.c = np4Var;
        this.d = np4Var2;
        this.a = i;
        this.b = i2;
        this.e = r00Var;
        this.f = k20Var;
        this.g = xvbVar;
        this.h = obj;
    }

    public xh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
