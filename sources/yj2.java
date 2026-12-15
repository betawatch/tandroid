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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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

    public final void a(eh9 eh9Var, boolean z) {
        RecyclerView.o(eh9Var);
        if (eh9Var.e(TLObject.FLAG_14)) {
            eh9Var.p(0, TLObject.FLAG_14);
            rrc.l(eh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            ig9 ig9Var = recyclerView.x;
            if (ig9Var != null) {
                ig9Var.A(eh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(eh9Var);
            }
        }
        eh9Var.t = null;
        wg9 wg9Var = (wg9) this.g;
        if (wg9Var == null) {
            wg9Var = new wg9();
            this.g = wg9Var;
        }
        int i = eh9Var.f;
        ArrayList arrayList = wg9Var.b(i).a;
        if (((vg9) wg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        eh9Var.o();
        arrayList.add(eh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        bh9 bh9Var = recyclerView.v0;
        if (i >= 0 && i < bh9Var.b()) {
            return !bh9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = ps9.l(i, "invalid position ", ". State item count is ");
        l.append(bh9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((hs4) this.c, (hs4) this.d, this.a, this.b, z10Var, (r30) this.f, (h2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((hs4) this.c).t, "audio/raw");
    }

    public final void e(ig9 ig9Var, ig9 ig9Var2) {
        ((ArrayList) this.c).clear();
        f();
        wg9 wg9Var = (wg9) this.g;
        if (wg9Var == null) {
            wg9Var = new wg9();
            this.g = wg9Var;
        }
        if (ig9Var != null) {
            wg9Var.b--;
        }
        if (wg9Var.b == 0) {
            wg9Var.a();
        }
        if (ig9Var2 != null) {
            wg9Var.b++;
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
        a((eh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 W = RecyclerView.W(view);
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
    public final void i(eh9 eh9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo qoVar = recyclerView.u0;
        boolean k = eh9Var.k();
        View view = eh9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(eh9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.E());
            throw new IllegalArgumentException(sb.toString());
        }
        if (eh9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + eh9Var + recyclerView.E());
        }
        if (eh9Var.r()) {
            gi6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.E()));
            return;
        }
        if ((eh9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = rrc.a;
            if (view.hasTransientState()) {
                z = true;
                if (eh9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || eh9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = eh9Var.c;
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
                                int i5 = ((eh9) arrayList.get(i4)).c;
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
                        arrayList.add(size, eh9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(eh9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.v(eh9Var);
                if (r5 && !z3 && z) {
                    eh9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (eh9Var.i()) {
        }
        recyclerView.f.v(eh9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        ng9 ng9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (ng9Var = recyclerView.d0) != null && !ng9Var.c(W, W.d())) {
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
            gi6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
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
    public final eh9 k(int i, long j) {
        eh9 eh9Var;
        int i2;
        int i3;
        eh9 eh9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        qg9 qg9Var;
        eh9 eh9Var3;
        View view;
        eh9 eh9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        bh9 bh9Var = recyclerView.v0;
        if (i < 0 || i >= bh9Var.b()) {
            StringBuilder n = zu2.n("Invalid item position ", i, "(", i, "). Item count:");
            n.append(bh9Var.b());
            n.append(recyclerView.E());
            throw new IndexOutOfBoundsException(n.toString());
        }
        if (bh9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        eh9Var2 = (eh9) ((ArrayList) this.d).get(i7);
                        if (!eh9Var2.s() && eh9Var2.c() == i) {
                            eh9Var2.a(32);
                            eh9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            eh9 eh9Var5 = (eh9) ((ArrayList) this.d).get(i8);
                            if (!eh9Var5.s()) {
                                eh9Var = null;
                                i2 = 1;
                                if (eh9Var5.e == c) {
                                    eh9Var5.a(32);
                                    eh9Var2 = eh9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            eh9Var = null;
            i2 = 1;
            eh9Var2 = null;
            i3 = eh9Var2 != null ? i2 : 0;
        } else {
            eh9Var = null;
            i2 = 1;
            i3 = 0;
            eh9Var2 = null;
        }
        if (eh9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                eh9Var4 = (eh9) arrayList.get(i9);
                if (!eh9Var4.s() && eh9Var4.c() == i && !eh9Var4.h() && (bh9Var.g || !eh9Var4.j())) {
                    eh9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = eh9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                eh9 W = RecyclerView.W(view);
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
                        eh9Var4 = eh9Var;
                        break;
                    }
                    eh9Var4 = (eh9) arrayList2.get(i11);
                    if (!eh9Var4.h() && eh9Var4.c() == i && !eh9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                eh9 W2 = RecyclerView.W(view);
                v37 v37Var = recyclerView.e;
                jj2 jj2Var = (jj2) v37Var.c;
                int indexOfChild = ((RecyclerView) ((kx8) v37Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    gi6.i(view, "view is not a child, cannot hide ");
                    return eh9Var;
                }
                if (!jj2Var.v(indexOfChild)) {
                    nfc.f(view, "trying to unhide a view that was not hidden");
                    return eh9Var;
                }
                jj2Var.a(indexOfChild);
                v37Var.v0(view);
                v37 v37Var2 = recyclerView.e;
                jj2 jj2Var2 = (jj2) v37Var2.c;
                int indexOfChild2 = ((RecyclerView) ((kx8) v37Var2.b).b).indexOfChild(view);
                int r = (indexOfChild2 == -1 || jj2Var2.v(indexOfChild2)) ? -1 : indexOfChild2 - jj2Var2.r(indexOfChild2);
                if (r == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(W2);
                    nfc.i(sb, recyclerView.E());
                    return eh9Var;
                }
                recyclerView.e.z(r);
                j(view);
                W2.a(8224);
                eh9Var4 = W2;
            }
            if (eh9Var4 != null) {
                if (eh9Var4.j()) {
                    i6 = bh9Var.g;
                } else {
                    int i12 = eh9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + eh9Var4 + recyclerView.E());
                    }
                    if (bh9Var.g || recyclerView.x.d(eh9Var4.c) == eh9Var4.f) {
                        ig9 ig9Var = recyclerView.x;
                        if (!ig9Var.b || eh9Var4.e == ig9Var.c(eh9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    eh9Var4.a(4);
                    if (eh9Var4.k()) {
                        recyclerView.removeDetachedView(eh9Var4.a, false);
                        eh9Var4.p.l(eh9Var4);
                    } else if (eh9Var4.s()) {
                        eh9Var4.l &= -33;
                    }
                    i(eh9Var4);
                    eh9Var2 = eh9Var;
                } else {
                    eh9Var2 = eh9Var4;
                    i3 = i2;
                }
            } else {
                eh9Var2 = eh9Var4;
            }
        }
        if (eh9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder n2 = zu2.n("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                n2.append(bh9Var.b());
                n2.append(recyclerView.E());
                throw new IndexOutOfBoundsException(n2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            ig9 ig9Var2 = recyclerView.x;
            if (ig9Var2.b) {
                long c2 = ig9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        eh9 eh9Var6 = (eh9) arrayList.get(size5);
                        long j3 = eh9Var6.e;
                        View view2 = eh9Var6.a;
                        if (j3 == c2 && !eh9Var6.s()) {
                            if (d == eh9Var6.f) {
                                eh9Var6.a(32);
                                if (eh9Var6.j() && !bh9Var.g) {
                                    eh9Var6.p(2, 14);
                                }
                                eh9Var2 = eh9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                eh9 W3 = RecyclerView.W(view2);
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
                            eh9 eh9Var7 = (eh9) arrayList2.get(size6);
                            if (eh9Var7.e != c2 || eh9Var7.f()) {
                                size6--;
                            } else if (d == eh9Var7.f) {
                                arrayList2.remove(size6);
                                eh9Var2 = eh9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        eh9Var2 = null;
                    }
                }
                if (eh9Var2 != null) {
                    eh9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (eh9Var2 == null) {
                wg9 wg9Var = (wg9) this.g;
                if (wg9Var == null) {
                    wg9Var = new wg9();
                    this.g = wg9Var;
                }
                vg9 vg9Var = (vg9) wg9Var.a.get(d);
                if (vg9Var != null) {
                    ArrayList arrayList5 = vg9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((eh9) arrayList5.get(size7)).f()) {
                                eh9Var3 = (eh9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                eh9Var3 = null;
                if (eh9Var3 != null) {
                    eh9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                eh9Var2 = eh9Var3;
            }
            if (eh9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((wg9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                eh9Var = null;
                eh9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView L = RecyclerView.L(eh9Var2.a);
                if (L != null) {
                    eh9Var2.b = new WeakReference(L);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                vg9 b = ((wg9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                eh9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = eh9Var2.a;
        if (i3 != 0 && !bh9Var.g && eh9Var2.e(TLObject.FLAG_13)) {
            eh9Var2.p(0, TLObject.FLAG_13);
            if (bh9Var.j) {
                recyclerView.s0(eh9Var2, recyclerView.d0.l(bh9Var, eh9Var2, ng9.b(eh9Var2) | TLObject.FLAG_12, eh9Var2.d()));
            }
        }
        if (bh9Var.g && eh9Var2.g()) {
            eh9Var2.g = i;
        } else if (!eh9Var2.g() || (eh9Var2.l & 2) != 0 || eh9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            eh9Var2.t = recyclerView;
            int i13 = eh9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((wg9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        qg9Var = (qg9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(qg9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        qg9Var = (qg9) layoutParams;
                    } else {
                        qg9Var = (qg9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(qg9Var);
                    }
                    qg9Var.a = eh9Var2;
                    qg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return eh9Var2;
                }
            }
            ig9 ig9Var3 = recyclerView.x;
            ig9Var3.getClass();
            eh9Var2.c = f3;
            if (ig9Var3.b) {
                eh9Var2.e = ig9Var3.c(f3);
            }
            eh9Var2.p(i2, 519);
            int i14 = tbc.a;
            Trace.beginSection("RV OnBindView");
            ig9Var3.u(eh9Var2, f3, eh9Var2.d());
            ArrayList arrayList6 = eh9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            eh9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof qg9) {
                ((qg9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            vg9 b2 = ((wg9) this.g).b(eh9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = rrc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = rrc.e(view3);
                Object r4Var = e == null ? eh9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    eh9Var2.a(TLObject.FLAG_14);
                    rrc.l(view3, recyclerView.C0.e);
                }
            }
            if (bh9Var.g) {
                eh9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            qg9Var.a = eh9Var2;
            qg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return eh9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        qg9Var.a = eh9Var2;
        qg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return eh9Var2;
    }

    public final void l(eh9 eh9Var) {
        if (eh9Var.q) {
            ((ArrayList) this.d).remove(eh9Var);
        } else {
            ((ArrayList) this.c).remove(eh9Var);
        }
        eh9Var.p = null;
        eh9Var.q = false;
        eh9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        pg9 pg9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (pg9Var != null ? pg9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(hs4 hs4Var, hs4 hs4Var2, int i, int i2, z10 z10Var, r30 r30Var, h2c h2cVar, Object obj) {
        this.c = hs4Var;
        this.d = hs4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = h2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
