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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public final void a(fh9 fh9Var, boolean z) {
        RecyclerView.o(fh9Var);
        if (fh9Var.e(TLObject.FLAG_14)) {
            fh9Var.p(0, TLObject.FLAG_14);
            trc.l(fh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            jg9 jg9Var = recyclerView.x;
            if (jg9Var != null) {
                jg9Var.A(fh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(fh9Var);
            }
        }
        fh9Var.t = null;
        xg9 xg9Var = (xg9) this.g;
        if (xg9Var == null) {
            xg9Var = new xg9();
            this.g = xg9Var;
        }
        int i = fh9Var.f;
        ArrayList arrayList = xg9Var.b(i).a;
        if (((wg9) xg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        fh9Var.o();
        arrayList.add(fh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ch9 ch9Var = recyclerView.v0;
        if (i >= 0 && i < ch9Var.b()) {
            return !ch9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = qs9.l(i, "invalid position ", ". State item count is ");
        l.append(ch9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((is4) this.c, (is4) this.d, this.a, this.b, z10Var, (r30) this.f, (j2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((is4) this.c).t, "audio/raw");
    }

    public final void e(jg9 jg9Var, jg9 jg9Var2) {
        ((ArrayList) this.c).clear();
        f();
        xg9 xg9Var = (xg9) this.g;
        if (xg9Var == null) {
            xg9Var = new xg9();
            this.g = xg9Var;
        }
        if (jg9Var != null) {
            xg9Var.b--;
        }
        if (xg9Var.b == 0) {
            xg9Var.a();
        }
        if (jg9Var2 != null) {
            xg9Var.b++;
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
        a((fh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        fh9 W = RecyclerView.W(view);
        if (W.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (W.k()) {
            W.p.l(W);
        } else if (W.s()) {
            W.l &= -33;
        }
        i(W);
        if (recyclerView.d0 == null || W.i()) {
            return;
        }
        recyclerView.d0.f(W);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(fh9 fh9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo qoVar = recyclerView.u0;
        boolean k = fh9Var.k();
        View view = fh9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(fh9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.E());
            throw new IllegalArgumentException(sb.toString());
        }
        if (fh9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + fh9Var + recyclerView.E());
        }
        if (fh9Var.r()) {
            hi6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.E()));
            return;
        }
        if ((fh9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = trc.a;
            if (view.hasTransientState()) {
                z = true;
                if (fh9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || fh9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = fh9Var.c;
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
                                int i5 = ((fh9) arrayList.get(i4)).c;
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
                        arrayList.add(size, fh9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(fh9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.v(fh9Var);
                if (r5 && !z3 && z) {
                    fh9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (fh9Var.i()) {
        }
        recyclerView.f.v(fh9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        og9 og9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        fh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (og9Var = recyclerView.d0) != null && !og9Var.c(W, W.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            W.p = this;
            W.q = true;
            arrayList.add(W);
            return;
        }
        if (W.h() && !W.j() && !recyclerView.x.b) {
            hi6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
            return;
        }
        W.p = this;
        W.q = false;
        ((ArrayList) this.c).add(W);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fh9 k(int i, long j) {
        fh9 fh9Var;
        int i2;
        int i3;
        fh9 fh9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        rg9 rg9Var;
        fh9 fh9Var3;
        View view;
        fh9 fh9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ch9 ch9Var = recyclerView.v0;
        if (i < 0 || i >= ch9Var.b()) {
            StringBuilder n = zu2.n("Invalid item position ", i, "(", i, "). Item count:");
            n.append(ch9Var.b());
            n.append(recyclerView.E());
            throw new IndexOutOfBoundsException(n.toString());
        }
        if (ch9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        fh9Var2 = (fh9) ((ArrayList) this.d).get(i7);
                        if (!fh9Var2.s() && fh9Var2.c() == i) {
                            fh9Var2.a(32);
                            fh9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            fh9 fh9Var5 = (fh9) ((ArrayList) this.d).get(i8);
                            if (!fh9Var5.s()) {
                                fh9Var = null;
                                i2 = 1;
                                if (fh9Var5.e == c) {
                                    fh9Var5.a(32);
                                    fh9Var2 = fh9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            fh9Var = null;
            i2 = 1;
            fh9Var2 = null;
            i3 = fh9Var2 != null ? i2 : 0;
        } else {
            fh9Var = null;
            i2 = 1;
            i3 = 0;
            fh9Var2 = null;
        }
        if (fh9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                fh9Var4 = (fh9) arrayList.get(i9);
                if (!fh9Var4.s() && fh9Var4.c() == i && !fh9Var4.h() && (ch9Var.g || !fh9Var4.j())) {
                    fh9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = fh9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                fh9 W = RecyclerView.W(view);
                if (W.c() == i && !W.h() && !W.j()) {
                    break;
                }
                i10++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size4) {
                        fh9Var4 = fh9Var;
                        break;
                    }
                    fh9Var4 = (fh9) arrayList2.get(i11);
                    if (!fh9Var4.h() && fh9Var4.c() == i && !fh9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                fh9 W2 = RecyclerView.W(view);
                w37 w37Var = recyclerView.e;
                jj2 jj2Var = (jj2) w37Var.c;
                int indexOfChild = ((RecyclerView) ((lx8) w37Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    hi6.i(view, "view is not a child, cannot hide ");
                    return fh9Var;
                }
                if (!jj2Var.v(indexOfChild)) {
                    pfc.f(view, "trying to unhide a view that was not hidden");
                    return fh9Var;
                }
                jj2Var.a(indexOfChild);
                w37Var.v0(view);
                w37 w37Var2 = recyclerView.e;
                jj2 jj2Var2 = (jj2) w37Var2.c;
                int indexOfChild2 = ((RecyclerView) ((lx8) w37Var2.b).b).indexOfChild(view);
                int r = (indexOfChild2 == -1 || jj2Var2.v(indexOfChild2)) ? -1 : indexOfChild2 - jj2Var2.r(indexOfChild2);
                if (r == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(W2);
                    pfc.i(sb, recyclerView.E());
                    return fh9Var;
                }
                recyclerView.e.z(r);
                j(view);
                W2.a(8224);
                fh9Var4 = W2;
            }
            if (fh9Var4 != null) {
                if (fh9Var4.j()) {
                    i6 = ch9Var.g;
                } else {
                    int i12 = fh9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + fh9Var4 + recyclerView.E());
                    }
                    if (ch9Var.g || recyclerView.x.d(fh9Var4.c) == fh9Var4.f) {
                        jg9 jg9Var = recyclerView.x;
                        if (!jg9Var.b || fh9Var4.e == jg9Var.c(fh9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    fh9Var4.a(4);
                    if (fh9Var4.k()) {
                        recyclerView.removeDetachedView(fh9Var4.a, false);
                        fh9Var4.p.l(fh9Var4);
                    } else if (fh9Var4.s()) {
                        fh9Var4.l &= -33;
                    }
                    i(fh9Var4);
                    fh9Var2 = fh9Var;
                } else {
                    fh9Var2 = fh9Var4;
                    i3 = i2;
                }
            } else {
                fh9Var2 = fh9Var4;
            }
        }
        if (fh9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder n2 = zu2.n("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                n2.append(ch9Var.b());
                n2.append(recyclerView.E());
                throw new IndexOutOfBoundsException(n2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            jg9 jg9Var2 = recyclerView.x;
            if (jg9Var2.b) {
                long c2 = jg9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        fh9 fh9Var6 = (fh9) arrayList.get(size5);
                        long j3 = fh9Var6.e;
                        View view2 = fh9Var6.a;
                        if (j3 == c2 && !fh9Var6.s()) {
                            if (d == fh9Var6.f) {
                                fh9Var6.a(32);
                                if (fh9Var6.j() && !ch9Var.g) {
                                    fh9Var6.p(2, 14);
                                }
                                fh9Var2 = fh9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                fh9 W3 = RecyclerView.W(view2);
                                W3.p = null;
                                W3.q = false;
                                W3.l &= -33;
                                i(W3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            fh9 fh9Var7 = (fh9) arrayList2.get(size6);
                            if (fh9Var7.e != c2 || fh9Var7.f()) {
                                size6--;
                            } else if (d == fh9Var7.f) {
                                arrayList2.remove(size6);
                                fh9Var2 = fh9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        fh9Var2 = null;
                    }
                }
                if (fh9Var2 != null) {
                    fh9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (fh9Var2 == null) {
                xg9 xg9Var = (xg9) this.g;
                if (xg9Var == null) {
                    xg9Var = new xg9();
                    this.g = xg9Var;
                }
                wg9 wg9Var = (wg9) xg9Var.a.get(d);
                if (wg9Var != null) {
                    ArrayList arrayList5 = wg9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((fh9) arrayList5.get(size7)).f()) {
                                fh9Var3 = (fh9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                fh9Var3 = null;
                if (fh9Var3 != null) {
                    fh9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                fh9Var2 = fh9Var3;
            }
            if (fh9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((xg9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                fh9Var = null;
                fh9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView L = RecyclerView.L(fh9Var2.a);
                if (L != null) {
                    fh9Var2.b = new WeakReference(L);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                wg9 b = ((xg9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                fh9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = fh9Var2.a;
        if (i3 != 0 && !ch9Var.g && fh9Var2.e(TLObject.FLAG_13)) {
            fh9Var2.p(0, TLObject.FLAG_13);
            if (ch9Var.j) {
                recyclerView.s0(fh9Var2, recyclerView.d0.l(ch9Var, fh9Var2, og9.b(fh9Var2) | TLObject.FLAG_12, fh9Var2.d()));
            }
        }
        if (ch9Var.g && fh9Var2.g()) {
            fh9Var2.g = i;
        } else if (!fh9Var2.g() || (fh9Var2.l & 2) != 0 || fh9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            fh9Var2.t = recyclerView;
            int i13 = fh9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((xg9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        rg9Var = (rg9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(rg9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        rg9Var = (rg9) layoutParams;
                    } else {
                        rg9Var = (rg9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(rg9Var);
                    }
                    rg9Var.a = fh9Var2;
                    rg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return fh9Var2;
                }
            }
            jg9 jg9Var3 = recyclerView.x;
            jg9Var3.getClass();
            fh9Var2.c = f3;
            if (jg9Var3.b) {
                fh9Var2.e = jg9Var3.c(f3);
            }
            fh9Var2.p(i2, 519);
            int i14 = vbc.a;
            Trace.beginSection("RV OnBindView");
            jg9Var3.u(fh9Var2, f3, fh9Var2.d());
            ArrayList arrayList6 = fh9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            fh9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof rg9) {
                ((rg9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            wg9 b2 = ((xg9) this.g).b(fh9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = trc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = trc.e(view3);
                Object r4Var = e == null ? fh9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    fh9Var2.a(TLObject.FLAG_14);
                    trc.l(view3, recyclerView.C0.e);
                }
            }
            if (ch9Var.g) {
                fh9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            rg9Var.a = fh9Var2;
            rg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return fh9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        rg9Var.a = fh9Var2;
        rg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return fh9Var2;
    }

    public final void l(fh9 fh9Var) {
        if (fh9Var.q) {
            ((ArrayList) this.d).remove(fh9Var);
        } else {
            ((ArrayList) this.c).remove(fh9Var);
        }
        fh9Var.p = null;
        fh9Var.q = false;
        fh9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        qg9 qg9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (qg9Var != null ? qg9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(is4 is4Var, is4 is4Var2, int i, int i2, z10 z10Var, r30 r30Var, j2c j2cVar, Object obj) {
        this.c = is4Var;
        this.d = is4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = j2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
