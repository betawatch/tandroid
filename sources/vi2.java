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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vi2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public vi2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(xa9 xa9Var, boolean z) {
        RecyclerView.n(xa9Var);
        if (xa9Var.e(TLObject.FLAG_14)) {
            xa9Var.p(0, TLObject.FLAG_14);
            lkc.l(xa9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            aa9 aa9Var = recyclerView.x;
            if (aa9Var != null) {
                aa9Var.A(xa9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(xa9Var);
            }
        }
        xa9Var.t = null;
        pa9 pa9Var = (pa9) this.g;
        if (pa9Var == null) {
            pa9Var = new pa9();
            this.g = pa9Var;
        }
        int i = xa9Var.f;
        ArrayList arrayList = pa9Var.b(i).a;
        if (((oa9) pa9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        xa9Var.o();
        arrayList.add(xa9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ua9 ua9Var = recyclerView.v0;
        if (i >= 0 && i < ua9Var.b()) {
            return !ua9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = mk9.m(i, "invalid position ", ". State item count is ");
        m.append(ua9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final vi2 c(r10 r10Var) {
        return new vi2((np4) this.c, (np4) this.d, this.a, this.b, r10Var, (k30) this.f, (cvb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((np4) this.c).t, "audio/raw");
    }

    public final void e(aa9 aa9Var, aa9 aa9Var2) {
        ((ArrayList) this.c).clear();
        f();
        pa9 pa9Var = (pa9) this.g;
        if (pa9Var == null) {
            pa9Var = new pa9();
            this.g = pa9Var;
        }
        if (aa9Var != null) {
            pa9Var.b--;
        }
        if (pa9Var.b == 0) {
            pa9Var.a();
        }
        if (aa9Var2 != null) {
            pa9Var.b++;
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
        a((xa9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        xa9 V = RecyclerView.V(view);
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
    public final void i(xa9 xa9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        qo qoVar = recyclerView.u0;
        boolean k = xa9Var.k();
        View view = xa9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(xa9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (xa9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + xa9Var + recyclerView.D());
        }
        if (xa9Var.r()) {
            no5.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((xa9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = lkc.a;
            if (view.hasTransientState()) {
                z = true;
                if (xa9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || xa9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = xa9Var.c;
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
                                int i5 = ((xa9) arrayList.get(i4)).c;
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
                        arrayList.add(size, xa9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(xa9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.p(xa9Var);
                if (r5 && !z3 && z) {
                    xa9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (xa9Var.i()) {
        }
        recyclerView.f.p(xa9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        fa9 fa9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        xa9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (fa9Var = recyclerView.d0) != null && !fa9Var.c(V, V.d())) {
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
            no5.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final xa9 k(int i, long j) {
        xa9 xa9Var;
        int i2;
        int i3;
        xa9 xa9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        ja9 ja9Var;
        xa9 xa9Var3;
        View view;
        xa9 xa9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ua9 ua9Var = recyclerView.v0;
        if (i < 0 || i >= ua9Var.b()) {
            StringBuilder p = ht2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(ua9Var.b());
            p.append(recyclerView.D());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (ua9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        xa9Var2 = (xa9) ((ArrayList) this.d).get(i7);
                        if (!xa9Var2.s() && xa9Var2.c() == i) {
                            xa9Var2.a(32);
                            xa9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            xa9 xa9Var5 = (xa9) ((ArrayList) this.d).get(i8);
                            if (!xa9Var5.s()) {
                                xa9Var = null;
                                i2 = 1;
                                if (xa9Var5.e == c) {
                                    xa9Var5.a(32);
                                    xa9Var2 = xa9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            xa9Var = null;
            i2 = 1;
            xa9Var2 = null;
            i3 = xa9Var2 != null ? i2 : 0;
        } else {
            xa9Var = null;
            i2 = 1;
            i3 = 0;
            xa9Var2 = null;
        }
        if (xa9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                xa9Var4 = (xa9) arrayList.get(i9);
                if (!xa9Var4.s() && xa9Var4.c() == i && !xa9Var4.h() && (ua9Var.g || !xa9Var4.j())) {
                    xa9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = xa9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                xa9 V = RecyclerView.V(view);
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
                        xa9Var4 = xa9Var;
                        break;
                    }
                    xa9Var4 = (xa9) arrayList2.get(i11);
                    if (!xa9Var4.h() && xa9Var4.c() == i && !xa9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                xa9 V2 = RecyclerView.V(view);
                oz6 oz6Var = recyclerView.e;
                gi2 gi2Var = (gi2) oz6Var.c;
                int indexOfChild = ((RecyclerView) ((a54) oz6Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    mo6.f(view, "view is not a child, cannot hide ");
                    return xa9Var;
                }
                if (!gi2Var.x(indexOfChild)) {
                    okb.e(view, "trying to unhide a view that was not hidden");
                    return xa9Var;
                }
                gi2Var.o(indexOfChild);
                oz6Var.x0(view);
                oz6 oz6Var2 = recyclerView.e;
                gi2 gi2Var2 = (gi2) oz6Var2.c;
                int indexOfChild2 = ((RecyclerView) ((a54) oz6Var2.b).b).indexOfChild(view);
                int q = (indexOfChild2 == -1 || gi2Var2.x(indexOfChild2)) ? -1 : indexOfChild2 - gi2Var2.q(indexOfChild2);
                if (q == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    xjc.g(sb, recyclerView.D());
                    return xa9Var;
                }
                recyclerView.e.z(q);
                j(view);
                V2.a(8224);
                xa9Var4 = V2;
            }
            if (xa9Var4 != null) {
                if (xa9Var4.j()) {
                    i6 = ua9Var.g;
                } else {
                    int i12 = xa9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + xa9Var4 + recyclerView.D());
                    }
                    if (ua9Var.g || recyclerView.x.d(xa9Var4.c) == xa9Var4.f) {
                        aa9 aa9Var = recyclerView.x;
                        if (!aa9Var.b || xa9Var4.e == aa9Var.c(xa9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    xa9Var4.a(4);
                    if (xa9Var4.k()) {
                        recyclerView.removeDetachedView(xa9Var4.a, false);
                        xa9Var4.p.l(xa9Var4);
                    } else if (xa9Var4.s()) {
                        xa9Var4.l &= -33;
                    }
                    i(xa9Var4);
                    xa9Var2 = xa9Var;
                } else {
                    xa9Var2 = xa9Var4;
                    i3 = i2;
                }
            } else {
                xa9Var2 = xa9Var4;
            }
        }
        if (xa9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = ht2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(ua9Var.b());
                p2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            aa9 aa9Var2 = recyclerView.x;
            if (aa9Var2.b) {
                long c2 = aa9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        xa9 xa9Var6 = (xa9) arrayList.get(size5);
                        long j3 = xa9Var6.e;
                        View view2 = xa9Var6.a;
                        if (j3 == c2 && !xa9Var6.s()) {
                            if (d == xa9Var6.f) {
                                xa9Var6.a(32);
                                if (xa9Var6.j() && !ua9Var.g) {
                                    xa9Var6.p(2, 14);
                                }
                                xa9Var2 = xa9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                xa9 V3 = RecyclerView.V(view2);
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
                            xa9 xa9Var7 = (xa9) arrayList2.get(size6);
                            if (xa9Var7.e != c2 || xa9Var7.f()) {
                                size6--;
                            } else if (d == xa9Var7.f) {
                                arrayList2.remove(size6);
                                xa9Var2 = xa9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        xa9Var2 = null;
                    }
                }
                if (xa9Var2 != null) {
                    xa9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (xa9Var2 == null) {
                pa9 pa9Var = (pa9) this.g;
                if (pa9Var == null) {
                    pa9Var = new pa9();
                    this.g = pa9Var;
                }
                oa9 oa9Var = (oa9) pa9Var.a.get(d);
                if (oa9Var != null) {
                    ArrayList arrayList5 = oa9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((xa9) arrayList5.get(size7)).f()) {
                                xa9Var3 = (xa9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                xa9Var3 = null;
                if (xa9Var3 != null) {
                    xa9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                xa9Var2 = xa9Var3;
            }
            if (xa9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((pa9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                xa9Var = null;
                xa9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(xa9Var2.a);
                if (K != null) {
                    xa9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                oa9 b = ((pa9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                xa9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = xa9Var2.a;
        if (i3 != 0 && !ua9Var.g && xa9Var2.e(TLObject.FLAG_13)) {
            xa9Var2.p(0, TLObject.FLAG_13);
            if (ua9Var.j) {
                recyclerView.q0(xa9Var2, recyclerView.d0.l(ua9Var, xa9Var2, fa9.b(xa9Var2) | TLObject.FLAG_12, xa9Var2.d()));
            }
        }
        if (ua9Var.g && xa9Var2.g()) {
            xa9Var2.g = i;
        } else if (!xa9Var2.g() || (xa9Var2.l & 2) != 0 || xa9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            xa9Var2.t = recyclerView;
            int i13 = xa9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((pa9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        ja9Var = (ja9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(ja9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        ja9Var = (ja9) layoutParams;
                    } else {
                        ja9Var = (ja9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(ja9Var);
                    }
                    ja9Var.a = xa9Var2;
                    ja9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return xa9Var2;
                }
            }
            aa9 aa9Var3 = recyclerView.x;
            aa9Var3.getClass();
            xa9Var2.c = f3;
            if (aa9Var3.b) {
                xa9Var2.e = aa9Var3.c(f3);
            }
            xa9Var2.p(i2, 519);
            int i14 = o4c.a;
            Trace.beginSection("RV OnBindView");
            aa9Var3.w(xa9Var2, f3, xa9Var2.d());
            ArrayList arrayList6 = xa9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            xa9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof ja9) {
                ((ja9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            oa9 b2 = ((pa9) this.g).b(xa9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = lkc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = lkc.e(view3);
                Object r4Var = e == null ? xa9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    xa9Var2.a(TLObject.FLAG_14);
                    lkc.l(view3, recyclerView.C0.e);
                }
            }
            if (ua9Var.g) {
                xa9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            ja9Var.a = xa9Var2;
            ja9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return xa9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        ja9Var.a = xa9Var2;
        ja9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return xa9Var2;
    }

    public final void l(xa9 xa9Var) {
        if (xa9Var.q) {
            ((ArrayList) this.d).remove(xa9Var);
        } else {
            ((ArrayList) this.c).remove(xa9Var);
        }
        xa9Var.p = null;
        xa9Var.q = false;
        xa9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        ia9 ia9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (ia9Var != null ? ia9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public vi2(np4 np4Var, np4 np4Var2, int i, int i2, r10 r10Var, k30 k30Var, cvb cvbVar, Object obj) {
        this.c = np4Var;
        this.d = np4Var2;
        this.a = i;
        this.b = i2;
        this.e = r10Var;
        this.f = k30Var;
        this.g = cvbVar;
        this.h = obj;
    }

    public vi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
