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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    public final void a(rc9 rc9Var, boolean z) {
        RecyclerView.p(rc9Var);
        if (rc9Var.e(TLObject.FLAG_14)) {
            rc9Var.p(0, TLObject.FLAG_14);
            fqf.l(rc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            vb9 vb9Var = recyclerView.x;
            if (vb9Var != null) {
                vb9Var.A(rc9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.R(rc9Var);
            }
        }
        rc9Var.t = null;
        jc9 jc9Var = (jc9) this.g;
        if (jc9Var == null) {
            jc9Var = new jc9();
            this.g = jc9Var;
        }
        int i = rc9Var.f;
        ArrayList arrayList = jc9Var.b(i).a;
        if (((ic9) jc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        rc9Var.o();
        arrayList.add(rc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        oc9 oc9Var = recyclerView.y0;
        if (i >= 0 && i < oc9Var.b()) {
            return !oc9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder n = loa.n(i, "invalid position ", ". State item count is ");
        n.append(oc9Var.b());
        n.append(recyclerView.F());
        throw new IndexOutOfBoundsException(n.toString());
    }

    public final xh2 c(o20 o20Var) {
        return new xh2((qq4) this.c, (qq4) this.d, this.a, this.b, o20Var, (g40) this.f, (zye) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((qq4) this.c).t, "audio/raw");
    }

    public final void e(vb9 vb9Var, vb9 vb9Var2) {
        ((ArrayList) this.c).clear();
        f();
        jc9 jc9Var = (jc9) this.g;
        if (jc9Var == null) {
            jc9Var = new jc9();
            this.g = jc9Var;
        }
        if (vb9Var != null) {
            jc9Var.b--;
        }
        if (jc9Var.b == 0) {
            jc9Var.a();
        }
        if (vb9Var2 != null) {
            jc9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        ep epVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = epVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        epVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((rc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        rc9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.g0 == null || X.i()) {
            return;
        }
        recyclerView.g0.f(X);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(rc9 rc9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ep epVar = recyclerView.x0;
        boolean k = rc9Var.k();
        View view = rc9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(rc9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (rc9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + rc9Var + recyclerView.F());
        }
        if (rc9Var.r()) {
            qf6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((rc9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = fqf.a;
            if (view.hasTransientState()) {
                z = true;
                if (rc9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || rc9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = rc9Var.c;
                            if (epVar.b != null) {
                                int i2 = epVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (epVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((rc9) arrayList.get(i4)).c;
                                if (epVar.b == null) {
                                    break;
                                }
                                int i6 = epVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (epVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, rc9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(rc9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.R(rc9Var);
                if (r5 && !z3 && z) {
                    rc9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (rc9Var.i()) {
        }
        recyclerView.f.R(rc9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        ac9 ac9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        rc9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ac9Var = recyclerView.g0) != null && !ac9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
            return;
        }
        if (X.h() && !X.j() && !recyclerView.x.b) {
            qf6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
            return;
        }
        X.p = this;
        X.q = false;
        ((ArrayList) this.c).add(X);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rc9 k(int i, long j) {
        rc9 rc9Var;
        int i2;
        int i3;
        rc9 rc9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        dc9 dc9Var;
        rc9 rc9Var3;
        View view;
        rc9 rc9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        oc9 oc9Var = recyclerView.y0;
        if (i < 0 || i >= oc9Var.b()) {
            StringBuilder p = os2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(oc9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (oc9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        rc9Var2 = (rc9) ((ArrayList) this.d).get(i7);
                        if (!rc9Var2.s() && rc9Var2.c() == i) {
                            rc9Var2.a(32);
                            rc9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            rc9 rc9Var5 = (rc9) ((ArrayList) this.d).get(i8);
                            if (!rc9Var5.s()) {
                                rc9Var = null;
                                i2 = 1;
                                if (rc9Var5.e == c) {
                                    rc9Var5.a(32);
                                    rc9Var2 = rc9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            rc9Var = null;
            i2 = 1;
            rc9Var2 = null;
            i3 = rc9Var2 != null ? i2 : 0;
        } else {
            rc9Var = null;
            i2 = 1;
            i3 = 0;
            rc9Var2 = null;
        }
        if (rc9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                rc9Var4 = (rc9) arrayList.get(i9);
                if (!rc9Var4.s() && rc9Var4.c() == i && !rc9Var4.h() && (oc9Var.g || !rc9Var4.j())) {
                    rc9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = rc9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                rc9 X = RecyclerView.X(view);
                if (X.c() == i && !X.h() && !X.j()) {
                    break;
                }
                i10++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size4) {
                        rc9Var4 = rc9Var;
                        break;
                    }
                    rc9Var4 = (rc9) arrayList2.get(i11);
                    if (!rc9Var4.h() && rc9Var4.c() == i && !rc9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                rc9 X2 = RecyclerView.X(view);
                f17 f17Var = recyclerView.e;
                hh2 hh2Var = (hh2) f17Var.c;
                int indexOfChild = ((RecyclerView) ((fx6) f17Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    qf6.i(view, "view is not a child, cannot hide ");
                    return rc9Var;
                }
                if (!hh2Var.E(indexOfChild)) {
                    v8f.g(view, "trying to unhide a view that was not hidden");
                    return rc9Var;
                }
                hh2Var.x(indexOfChild);
                f17Var.y0(view);
                f17 f17Var2 = recyclerView.e;
                hh2 hh2Var2 = (hh2) f17Var2.c;
                int indexOfChild2 = ((RecyclerView) ((fx6) f17Var2.b).b).indexOfChild(view);
                int B = (indexOfChild2 == -1 || hh2Var2.E(indexOfChild2)) ? -1 : indexOfChild2 - hh2Var2.B(indexOfChild2);
                if (B == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    v8f.i(sb, recyclerView.F());
                    return rc9Var;
                }
                recyclerView.e.t(B);
                j(view);
                X2.a(8224);
                rc9Var4 = X2;
            }
            if (rc9Var4 != null) {
                if (rc9Var4.j()) {
                    i6 = oc9Var.g;
                } else {
                    int i12 = rc9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + rc9Var4 + recyclerView.F());
                    }
                    if (oc9Var.g || recyclerView.x.d(rc9Var4.c) == rc9Var4.f) {
                        vb9 vb9Var = recyclerView.x;
                        if (!vb9Var.b || rc9Var4.e == vb9Var.c(rc9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    rc9Var4.a(4);
                    if (rc9Var4.k()) {
                        recyclerView.removeDetachedView(rc9Var4.a, false);
                        rc9Var4.p.l(rc9Var4);
                    } else if (rc9Var4.s()) {
                        rc9Var4.l &= -33;
                    }
                    i(rc9Var4);
                    rc9Var2 = rc9Var;
                } else {
                    rc9Var2 = rc9Var4;
                    i3 = i2;
                }
            } else {
                rc9Var2 = rc9Var4;
            }
        }
        if (rc9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = os2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(oc9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            vb9 vb9Var2 = recyclerView.x;
            if (vb9Var2.b) {
                long c2 = vb9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        rc9 rc9Var6 = (rc9) arrayList.get(size5);
                        long j3 = rc9Var6.e;
                        View view2 = rc9Var6.a;
                        if (j3 == c2 && !rc9Var6.s()) {
                            if (d == rc9Var6.f) {
                                rc9Var6.a(32);
                                if (rc9Var6.j() && !oc9Var.g) {
                                    rc9Var6.p(2, 14);
                                }
                                rc9Var2 = rc9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                rc9 X3 = RecyclerView.X(view2);
                                X3.p = null;
                                X3.q = false;
                                X3.l &= -33;
                                i(X3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            rc9 rc9Var7 = (rc9) arrayList2.get(size6);
                            if (rc9Var7.e != c2 || rc9Var7.f()) {
                                size6--;
                            } else if (d == rc9Var7.f) {
                                arrayList2.remove(size6);
                                rc9Var2 = rc9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        rc9Var2 = null;
                    }
                }
                if (rc9Var2 != null) {
                    rc9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (rc9Var2 == null) {
                jc9 jc9Var = (jc9) this.g;
                if (jc9Var == null) {
                    jc9Var = new jc9();
                    this.g = jc9Var;
                }
                ic9 ic9Var = (ic9) jc9Var.a.get(d);
                if (ic9Var != null) {
                    ArrayList arrayList5 = ic9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((rc9) arrayList5.get(size7)).f()) {
                                rc9Var3 = (rc9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                rc9Var3 = null;
                if (rc9Var3 != null) {
                    rc9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                rc9Var2 = rc9Var3;
            }
            if (rc9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((jc9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                rc9Var = null;
                rc9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(rc9Var2.a);
                if (M != null) {
                    rc9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                ic9 b = ((jc9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                rc9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = rc9Var2.a;
        if (i3 != 0 && !oc9Var.g && rc9Var2.e(TLObject.FLAG_13)) {
            rc9Var2.p(0, TLObject.FLAG_13);
            if (oc9Var.j) {
                recyclerView.t0(rc9Var2, recyclerView.g0.l(oc9Var, rc9Var2, ac9.b(rc9Var2) | TLObject.FLAG_12, rc9Var2.d()));
            }
        }
        if (oc9Var.g && rc9Var2.g()) {
            rc9Var2.g = i;
        } else if (!rc9Var2.g() || (rc9Var2.l & 2) != 0 || rc9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            rc9Var2.t = recyclerView;
            int i13 = rc9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((jc9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        dc9Var = (dc9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(dc9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        dc9Var = (dc9) layoutParams;
                    } else {
                        dc9Var = (dc9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(dc9Var);
                    }
                    dc9Var.a = rc9Var2;
                    dc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return rc9Var2;
                }
            }
            vb9 vb9Var3 = recyclerView.x;
            vb9Var3.getClass();
            rc9Var2.c = f3;
            if (vb9Var3.b) {
                rc9Var2.e = vb9Var3.c(f3);
            }
            rc9Var2.p(i2, 519);
            int i14 = b8f.a;
            Trace.beginSection("RV OnBindView");
            vb9Var3.w(rc9Var2, f3, rc9Var2.d());
            ArrayList arrayList6 = rc9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            rc9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof dc9) {
                ((dc9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            ic9 b2 = ((jc9) this.g).b(rc9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = fqf.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = fqf.e(view3);
                Object t4Var = e == null ? rc9Var : e instanceof s4 ? ((s4) e).a : new t4(e);
                if (t4Var == null || t4Var.getClass().equals(t4.class)) {
                    rc9Var2.a(TLObject.FLAG_14);
                    fqf.l(view3, recyclerView.F0.e);
                }
            }
            if (oc9Var.g) {
                rc9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            dc9Var.a = rc9Var2;
            dc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return rc9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        dc9Var.a = rc9Var2;
        dc9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return rc9Var2;
    }

    public final void l(rc9 rc9Var) {
        if (rc9Var.q) {
            ((ArrayList) this.d).remove(rc9Var);
        } else {
            ((ArrayList) this.c).remove(rc9Var);
        }
        rc9Var.p = null;
        rc9Var.q = false;
        rc9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        cc9 cc9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (cc9Var != null ? cc9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public xh2(qq4 qq4Var, qq4 qq4Var2, int i, int i2, o20 o20Var, g40 g40Var, zye zyeVar, Object obj) {
        this.c = qq4Var;
        this.d = qq4Var2;
        this.a = i;
        this.b = i2;
        this.e = o20Var;
        this.f = g40Var;
        this.g = zyeVar;
        this.h = obj;
    }

    public xh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
