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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public yj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(cj9 cj9Var, boolean z) {
        RecyclerView.p(cj9Var);
        if (cj9Var.e(TLObject.FLAG_14)) {
            cj9Var.p(0, TLObject.FLAG_14);
            cvc.l(cj9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gi9 gi9Var = recyclerView.x;
            if (gi9Var != null) {
                gi9Var.A(cj9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.w(cj9Var);
            }
        }
        cj9Var.t = null;
        ui9 ui9Var = (ui9) this.g;
        if (ui9Var == null) {
            ui9Var = new ui9();
            this.g = ui9Var;
        }
        int i = cj9Var.f;
        ArrayList arrayList = ui9Var.b(i).a;
        if (((ti9) ui9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        cj9Var.o();
        arrayList.add(cj9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zi9 zi9Var = recyclerView.v0;
        if (i >= 0 && i < zi9Var.b()) {
            return !zi9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = nu9.m(i, "invalid position ", ". State item count is ");
        m.append(zi9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((is4) this.c, (is4) this.d, this.a, this.b, z10Var, (r30) this.f, (y4c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((is4) this.c).t, "audio/raw");
    }

    public final void e(gi9 gi9Var, gi9 gi9Var2) {
        ((ArrayList) this.c).clear();
        f();
        ui9 ui9Var = (ui9) this.g;
        if (ui9Var == null) {
            ui9Var = new ui9();
            this.g = ui9Var;
        }
        if (gi9Var != null) {
            ui9Var.b--;
        }
        if (ui9Var.b == 0) {
            ui9Var.a();
        }
        if (gi9Var2 != null) {
            ui9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        qo qoVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = qoVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        qoVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((cj9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        cj9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.d0 == null || X.i()) {
            return;
        }
        recyclerView.d0.f(X);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(cj9 cj9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo qoVar = recyclerView.u0;
        boolean k = cj9Var.k();
        View view = cj9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(cj9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (cj9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + cj9Var + recyclerView.F());
        }
        if (cj9Var.r()) {
            vi6.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((cj9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = cvc.a;
            if (view.hasTransientState()) {
                z = true;
                if (cj9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || cj9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = cj9Var.c;
                            if (qoVar.b != null) {
                                int i2 = qoVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (qoVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((cj9) arrayList.get(i4)).c;
                                if (qoVar.b == null) {
                                    break;
                                }
                                int i6 = qoVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (qoVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, cj9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(cj9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.w(cj9Var);
                if (r5 && !z3 && z) {
                    cj9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (cj9Var.i()) {
        }
        recyclerView.f.w(cj9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        li9 li9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        cj9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (li9Var = recyclerView.d0) != null && !li9Var.c(X, X.d())) {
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
            vi6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final cj9 k(int i, long j) {
        cj9 cj9Var;
        int i2;
        int i3;
        cj9 cj9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        oi9 oi9Var;
        cj9 cj9Var3;
        View view;
        cj9 cj9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zi9 zi9Var = recyclerView.v0;
        if (i < 0 || i >= zi9Var.b()) {
            StringBuilder n = xu2.n("Invalid item position ", i, "(", i, "). Item count:");
            n.append(zi9Var.b());
            n.append(recyclerView.F());
            throw new IndexOutOfBoundsException(n.toString());
        }
        if (zi9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        cj9Var2 = (cj9) ((ArrayList) this.d).get(i7);
                        if (!cj9Var2.s() && cj9Var2.c() == i) {
                            cj9Var2.a(32);
                            cj9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            cj9 cj9Var5 = (cj9) ((ArrayList) this.d).get(i8);
                            if (!cj9Var5.s()) {
                                cj9Var = null;
                                i2 = 1;
                                if (cj9Var5.e == c) {
                                    cj9Var5.a(32);
                                    cj9Var2 = cj9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            cj9Var = null;
            i2 = 1;
            cj9Var2 = null;
            i3 = cj9Var2 != null ? i2 : 0;
        } else {
            cj9Var = null;
            i2 = 1;
            i3 = 0;
            cj9Var2 = null;
        }
        if (cj9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                cj9Var4 = (cj9) arrayList.get(i9);
                if (!cj9Var4.s() && cj9Var4.c() == i && !cj9Var4.h() && (zi9Var.g || !cj9Var4.j())) {
                    cj9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = cj9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                cj9 X = RecyclerView.X(view);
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
                        cj9Var4 = cj9Var;
                        break;
                    }
                    cj9Var4 = (cj9) arrayList2.get(i11);
                    if (!cj9Var4.h() && cj9Var4.c() == i && !cj9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                cj9 X2 = RecyclerView.X(view);
                b57 b57Var = recyclerView.e;
                jj2 jj2Var = (jj2) b57Var.c;
                int indexOfChild = ((RecyclerView) ((wh8) b57Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    vi6.h(view, "view is not a child, cannot hide ");
                    return cj9Var;
                }
                if (!jj2Var.u(indexOfChild)) {
                    gic.f(view, "trying to unhide a view that was not hidden");
                    return cj9Var;
                }
                jj2Var.p(indexOfChild);
                b57Var.z0(view);
                b57 b57Var2 = recyclerView.e;
                jj2 jj2Var2 = (jj2) b57Var2.c;
                int indexOfChild2 = ((RecyclerView) ((wh8) b57Var2.b).b).indexOfChild(view);
                int q = (indexOfChild2 == -1 || jj2Var2.u(indexOfChild2)) ? -1 : indexOfChild2 - jj2Var2.q(indexOfChild2);
                if (q == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    gic.i(sb, recyclerView.F());
                    return cj9Var;
                }
                recyclerView.e.z(q);
                j(view);
                X2.a(8224);
                cj9Var4 = X2;
            }
            if (cj9Var4 != null) {
                if (cj9Var4.j()) {
                    i6 = zi9Var.g;
                } else {
                    int i12 = cj9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + cj9Var4 + recyclerView.F());
                    }
                    if (zi9Var.g || recyclerView.x.d(cj9Var4.c) == cj9Var4.f) {
                        gi9 gi9Var = recyclerView.x;
                        if (!gi9Var.b || cj9Var4.e == gi9Var.c(cj9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    cj9Var4.a(4);
                    if (cj9Var4.k()) {
                        recyclerView.removeDetachedView(cj9Var4.a, false);
                        cj9Var4.p.l(cj9Var4);
                    } else if (cj9Var4.s()) {
                        cj9Var4.l &= -33;
                    }
                    i(cj9Var4);
                    cj9Var2 = cj9Var;
                } else {
                    cj9Var2 = cj9Var4;
                    i3 = i2;
                }
            } else {
                cj9Var2 = cj9Var4;
            }
        }
        if (cj9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder n2 = xu2.n("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                n2.append(zi9Var.b());
                n2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(n2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            gi9 gi9Var2 = recyclerView.x;
            if (gi9Var2.b) {
                long c2 = gi9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        cj9 cj9Var6 = (cj9) arrayList.get(size5);
                        long j3 = cj9Var6.e;
                        View view2 = cj9Var6.a;
                        if (j3 == c2 && !cj9Var6.s()) {
                            if (d == cj9Var6.f) {
                                cj9Var6.a(32);
                                if (cj9Var6.j() && !zi9Var.g) {
                                    cj9Var6.p(2, 14);
                                }
                                cj9Var2 = cj9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                cj9 X3 = RecyclerView.X(view2);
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
                            cj9 cj9Var7 = (cj9) arrayList2.get(size6);
                            if (cj9Var7.e != c2 || cj9Var7.f()) {
                                size6--;
                            } else if (d == cj9Var7.f) {
                                arrayList2.remove(size6);
                                cj9Var2 = cj9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        cj9Var2 = null;
                    }
                }
                if (cj9Var2 != null) {
                    cj9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (cj9Var2 == null) {
                ui9 ui9Var = (ui9) this.g;
                if (ui9Var == null) {
                    ui9Var = new ui9();
                    this.g = ui9Var;
                }
                ti9 ti9Var = (ti9) ui9Var.a.get(d);
                if (ti9Var != null) {
                    ArrayList arrayList5 = ti9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((cj9) arrayList5.get(size7)).f()) {
                                cj9Var3 = (cj9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                cj9Var3 = null;
                if (cj9Var3 != null) {
                    cj9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                cj9Var2 = cj9Var3;
            }
            if (cj9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((ui9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                cj9Var = null;
                cj9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView M = RecyclerView.M(cj9Var2.a);
                if (M != null) {
                    cj9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                ti9 b = ((ui9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                cj9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = cj9Var2.a;
        if (i3 != 0 && !zi9Var.g && cj9Var2.e(TLObject.FLAG_13)) {
            cj9Var2.p(0, TLObject.FLAG_13);
            if (zi9Var.j) {
                recyclerView.t0(cj9Var2, recyclerView.d0.l(zi9Var, cj9Var2, li9.b(cj9Var2) | TLObject.FLAG_12, cj9Var2.d()));
            }
        }
        if (zi9Var.g && cj9Var2.g()) {
            cj9Var2.g = i;
        } else if (!cj9Var2.g() || (cj9Var2.l & 2) != 0 || cj9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            cj9Var2.t = recyclerView;
            int i13 = cj9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((ui9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        oi9Var = (oi9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(oi9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        oi9Var = (oi9) layoutParams;
                    } else {
                        oi9Var = (oi9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(oi9Var);
                    }
                    oi9Var.a = cj9Var2;
                    oi9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return cj9Var2;
                }
            }
            gi9 gi9Var3 = recyclerView.x;
            gi9Var3.getClass();
            cj9Var2.c = f3;
            if (gi9Var3.b) {
                cj9Var2.e = gi9Var3.c(f3);
            }
            cj9Var2.p(i2, 519);
            int i14 = mec.a;
            Trace.beginSection("RV OnBindView");
            gi9Var3.w(cj9Var2, f3, cj9Var2.d());
            ArrayList arrayList6 = cj9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            cj9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof oi9) {
                ((oi9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            ti9 b2 = ((ui9) this.g).b(cj9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = cvc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = cvc.e(view3);
                Object r4Var = e == null ? cj9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    cj9Var2.a(TLObject.FLAG_14);
                    cvc.l(view3, recyclerView.C0.e);
                }
            }
            if (zi9Var.g) {
                cj9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            oi9Var.a = cj9Var2;
            oi9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return cj9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        oi9Var.a = cj9Var2;
        oi9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return cj9Var2;
    }

    public final void l(cj9 cj9Var) {
        if (cj9Var.q) {
            ((ArrayList) this.d).remove(cj9Var);
        } else {
            ((ArrayList) this.c).remove(cj9Var);
        }
        cj9Var.p = null;
        cj9Var.q = false;
        cj9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        ni9 ni9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (ni9Var != null ? ni9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(is4 is4Var, is4 is4Var2, int i, int i2, z10 z10Var, r30 r30Var, y4c y4cVar, Object obj) {
        this.c = is4Var;
        this.d = is4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = y4cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
