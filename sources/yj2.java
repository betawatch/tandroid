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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    public final void a(hh9 hh9Var, boolean z) {
        RecyclerView.o(hh9Var);
        if (hh9Var.e(TLObject.FLAG_14)) {
            hh9Var.p(0, TLObject.FLAG_14);
            vrc.l(hh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            lg9 lg9Var = recyclerView.x;
            if (lg9Var != null) {
                lg9Var.A(hh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(hh9Var);
            }
        }
        hh9Var.t = null;
        zg9 zg9Var = (zg9) this.g;
        if (zg9Var == null) {
            zg9Var = new zg9();
            this.g = zg9Var;
        }
        int i = hh9Var.f;
        ArrayList arrayList = zg9Var.b(i).a;
        if (((yg9) zg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        hh9Var.o();
        arrayList.add(hh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 eh9Var = recyclerView.v0;
        if (i >= 0 && i < eh9Var.b()) {
            return !eh9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = ss9.l(i, "invalid position ", ". State item count is ");
        l.append(eh9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((is4) this.c, (is4) this.d, this.a, this.b, z10Var, (r30) this.f, (l2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((is4) this.c).t, "audio/raw");
    }

    public final void e(lg9 lg9Var, lg9 lg9Var2) {
        ((ArrayList) this.c).clear();
        f();
        zg9 zg9Var = (zg9) this.g;
        if (zg9Var == null) {
            zg9Var = new zg9();
            this.g = zg9Var;
        }
        if (lg9Var != null) {
            zg9Var.b--;
        }
        if (zg9Var.b == 0) {
            zg9Var.a();
        }
        if (lg9Var2 != null) {
            zg9Var.b++;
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
        a((hh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        hh9 W = RecyclerView.W(view);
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
    public final void i(hh9 hh9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo qoVar = recyclerView.u0;
        boolean k = hh9Var.k();
        View view = hh9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(hh9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.E());
            throw new IllegalArgumentException(sb.toString());
        }
        if (hh9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + hh9Var + recyclerView.E());
        }
        if (hh9Var.r()) {
            ji6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.E()));
            return;
        }
        if ((hh9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = vrc.a;
            if (view.hasTransientState()) {
                z = true;
                if (hh9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || hh9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = hh9Var.c;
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
                                int i5 = ((hh9) arrayList.get(i4)).c;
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
                        arrayList.add(size, hh9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(hh9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.v(hh9Var);
                if (r5 && !z3 && z) {
                    hh9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (hh9Var.i()) {
        }
        recyclerView.f.v(hh9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        qg9 qg9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        hh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (qg9Var = recyclerView.d0) != null && !qg9Var.c(W, W.d())) {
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
            ji6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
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
    public final hh9 k(int i, long j) {
        hh9 hh9Var;
        int i2;
        int i3;
        hh9 hh9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        tg9 tg9Var;
        hh9 hh9Var3;
        View view;
        hh9 hh9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 eh9Var = recyclerView.v0;
        if (i < 0 || i >= eh9Var.b()) {
            StringBuilder n = zu2.n("Invalid item position ", i, "(", i, "). Item count:");
            n.append(eh9Var.b());
            n.append(recyclerView.E());
            throw new IndexOutOfBoundsException(n.toString());
        }
        if (eh9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        hh9Var2 = (hh9) ((ArrayList) this.d).get(i7);
                        if (!hh9Var2.s() && hh9Var2.c() == i) {
                            hh9Var2.a(32);
                            hh9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            hh9 hh9Var5 = (hh9) ((ArrayList) this.d).get(i8);
                            if (!hh9Var5.s()) {
                                hh9Var = null;
                                i2 = 1;
                                if (hh9Var5.e == c) {
                                    hh9Var5.a(32);
                                    hh9Var2 = hh9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            hh9Var = null;
            i2 = 1;
            hh9Var2 = null;
            i3 = hh9Var2 != null ? i2 : 0;
        } else {
            hh9Var = null;
            i2 = 1;
            i3 = 0;
            hh9Var2 = null;
        }
        if (hh9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                hh9Var4 = (hh9) arrayList.get(i9);
                if (!hh9Var4.s() && hh9Var4.c() == i && !hh9Var4.h() && (eh9Var.g || !hh9Var4.j())) {
                    hh9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = hh9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                hh9 W = RecyclerView.W(view);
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
                        hh9Var4 = hh9Var;
                        break;
                    }
                    hh9Var4 = (hh9) arrayList2.get(i11);
                    if (!hh9Var4.h() && hh9Var4.c() == i && !hh9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                hh9 W2 = RecyclerView.W(view);
                y37 y37Var = recyclerView.e;
                jj2 jj2Var = (jj2) y37Var.c;
                int indexOfChild = ((RecyclerView) ((nx8) y37Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    ji6.i(view, "view is not a child, cannot hide ");
                    return hh9Var;
                }
                if (!jj2Var.v(indexOfChild)) {
                    rfc.f(view, "trying to unhide a view that was not hidden");
                    return hh9Var;
                }
                jj2Var.a(indexOfChild);
                y37Var.v0(view);
                y37 y37Var2 = recyclerView.e;
                jj2 jj2Var2 = (jj2) y37Var2.c;
                int indexOfChild2 = ((RecyclerView) ((nx8) y37Var2.b).b).indexOfChild(view);
                int r = (indexOfChild2 == -1 || jj2Var2.v(indexOfChild2)) ? -1 : indexOfChild2 - jj2Var2.r(indexOfChild2);
                if (r == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(W2);
                    rfc.i(sb, recyclerView.E());
                    return hh9Var;
                }
                recyclerView.e.z(r);
                j(view);
                W2.a(8224);
                hh9Var4 = W2;
            }
            if (hh9Var4 != null) {
                if (hh9Var4.j()) {
                    i6 = eh9Var.g;
                } else {
                    int i12 = hh9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + hh9Var4 + recyclerView.E());
                    }
                    if (eh9Var.g || recyclerView.x.d(hh9Var4.c) == hh9Var4.f) {
                        lg9 lg9Var = recyclerView.x;
                        if (!lg9Var.b || hh9Var4.e == lg9Var.c(hh9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    hh9Var4.a(4);
                    if (hh9Var4.k()) {
                        recyclerView.removeDetachedView(hh9Var4.a, false);
                        hh9Var4.p.l(hh9Var4);
                    } else if (hh9Var4.s()) {
                        hh9Var4.l &= -33;
                    }
                    i(hh9Var4);
                    hh9Var2 = hh9Var;
                } else {
                    hh9Var2 = hh9Var4;
                    i3 = i2;
                }
            } else {
                hh9Var2 = hh9Var4;
            }
        }
        if (hh9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder n2 = zu2.n("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                n2.append(eh9Var.b());
                n2.append(recyclerView.E());
                throw new IndexOutOfBoundsException(n2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            lg9 lg9Var2 = recyclerView.x;
            if (lg9Var2.b) {
                long c2 = lg9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        hh9 hh9Var6 = (hh9) arrayList.get(size5);
                        long j3 = hh9Var6.e;
                        View view2 = hh9Var6.a;
                        if (j3 == c2 && !hh9Var6.s()) {
                            if (d == hh9Var6.f) {
                                hh9Var6.a(32);
                                if (hh9Var6.j() && !eh9Var.g) {
                                    hh9Var6.p(2, 14);
                                }
                                hh9Var2 = hh9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                hh9 W3 = RecyclerView.W(view2);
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
                            hh9 hh9Var7 = (hh9) arrayList2.get(size6);
                            if (hh9Var7.e != c2 || hh9Var7.f()) {
                                size6--;
                            } else if (d == hh9Var7.f) {
                                arrayList2.remove(size6);
                                hh9Var2 = hh9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        hh9Var2 = null;
                    }
                }
                if (hh9Var2 != null) {
                    hh9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (hh9Var2 == null) {
                zg9 zg9Var = (zg9) this.g;
                if (zg9Var == null) {
                    zg9Var = new zg9();
                    this.g = zg9Var;
                }
                yg9 yg9Var = (yg9) zg9Var.a.get(d);
                if (yg9Var != null) {
                    ArrayList arrayList5 = yg9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((hh9) arrayList5.get(size7)).f()) {
                                hh9Var3 = (hh9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                hh9Var3 = null;
                if (hh9Var3 != null) {
                    hh9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                hh9Var2 = hh9Var3;
            }
            if (hh9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((zg9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                hh9Var = null;
                hh9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView L = RecyclerView.L(hh9Var2.a);
                if (L != null) {
                    hh9Var2.b = new WeakReference(L);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                yg9 b = ((zg9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                hh9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = hh9Var2.a;
        if (i3 != 0 && !eh9Var.g && hh9Var2.e(TLObject.FLAG_13)) {
            hh9Var2.p(0, TLObject.FLAG_13);
            if (eh9Var.j) {
                recyclerView.s0(hh9Var2, recyclerView.d0.l(eh9Var, hh9Var2, qg9.b(hh9Var2) | TLObject.FLAG_12, hh9Var2.d()));
            }
        }
        if (eh9Var.g && hh9Var2.g()) {
            hh9Var2.g = i;
        } else if (!hh9Var2.g() || (hh9Var2.l & 2) != 0 || hh9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            hh9Var2.t = recyclerView;
            int i13 = hh9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((zg9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        tg9Var = (tg9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(tg9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        tg9Var = (tg9) layoutParams;
                    } else {
                        tg9Var = (tg9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(tg9Var);
                    }
                    tg9Var.a = hh9Var2;
                    tg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return hh9Var2;
                }
            }
            lg9 lg9Var3 = recyclerView.x;
            lg9Var3.getClass();
            hh9Var2.c = f3;
            if (lg9Var3.b) {
                hh9Var2.e = lg9Var3.c(f3);
            }
            hh9Var2.p(i2, 519);
            int i14 = xbc.a;
            Trace.beginSection("RV OnBindView");
            lg9Var3.u(hh9Var2, f3, hh9Var2.d());
            ArrayList arrayList6 = hh9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            hh9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof tg9) {
                ((tg9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            yg9 b2 = ((zg9) this.g).b(hh9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = vrc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = vrc.e(view3);
                Object r4Var = e == null ? hh9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    hh9Var2.a(TLObject.FLAG_14);
                    vrc.l(view3, recyclerView.C0.e);
                }
            }
            if (eh9Var.g) {
                hh9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            tg9Var.a = hh9Var2;
            tg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return hh9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        tg9Var.a = hh9Var2;
        tg9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return hh9Var2;
    }

    public final void l(hh9 hh9Var) {
        if (hh9Var.q) {
            ((ArrayList) this.d).remove(hh9Var);
        } else {
            ((ArrayList) this.c).remove(hh9Var);
        }
        hh9Var.p = null;
        hh9Var.q = false;
        hh9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        sg9 sg9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (sg9Var != null ? sg9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(is4 is4Var, is4 is4Var2, int i, int i2, z10 z10Var, r30 r30Var, l2c l2cVar, Object obj) {
        this.c = is4Var;
        this.d = is4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = l2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
