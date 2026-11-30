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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wh2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public wh2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(na9 na9Var, boolean z) {
        RecyclerView.n(na9Var);
        if (na9Var.e(TLObject.FLAG_14)) {
            na9Var.p(0, TLObject.FLAG_14);
            zjc.l(na9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            r99 r99Var = recyclerView.x;
            if (r99Var != null) {
                r99Var.A(na9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(na9Var);
            }
        }
        na9Var.t = null;
        fa9 fa9Var = (fa9) this.g;
        if (fa9Var == null) {
            fa9Var = new fa9();
            this.g = fa9Var;
        }
        int i = na9Var.f;
        ArrayList arrayList = fa9Var.b(i).a;
        if (((ea9) fa9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        na9Var.o();
        arrayList.add(na9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ka9 ka9Var = recyclerView.v0;
        if (i >= 0 && i < ka9Var.b()) {
            return !ka9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder m = ck9.m(i, "invalid position ", ". State item count is ");
        m.append(ka9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final wh2 c(r00 r00Var) {
        return new wh2((ip4) this.c, (ip4) this.d, this.a, this.b, r00Var, (k20) this.f, (qub) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ip4) this.c).t, "audio/raw");
    }

    public final void e(r99 r99Var, r99 r99Var2) {
        ((ArrayList) this.c).clear();
        f();
        fa9 fa9Var = (fa9) this.g;
        if (fa9Var == null) {
            fa9Var = new fa9();
            this.g = fa9Var;
        }
        if (r99Var != null) {
            fa9Var.b--;
        }
        if (fa9Var.b == 0) {
            fa9Var.a();
        }
        if (r99Var2 != null) {
            fa9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        on onVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = onVar.a;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        onVar.d = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((na9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        na9 V = RecyclerView.V(view);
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
    public final void i(na9 na9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        on onVar = recyclerView.u0;
        boolean k = na9Var.k();
        View view = na9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(na9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.D());
            throw new IllegalArgumentException(sb.toString());
        }
        if (na9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + na9Var + recyclerView.D());
        }
        if (na9Var.r()) {
            kr5.i("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.D()));
            return;
        }
        if ((na9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = zjc.a;
            if (view.hasTransientState()) {
                z = true;
                if (na9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || na9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.R0;
                        if (size > 0) {
                            int i = na9Var.c;
                            if (onVar.a != null) {
                                int i2 = onVar.d << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (onVar.a[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((na9) arrayList.get(i4)).c;
                                if (onVar.a == null) {
                                    break;
                                }
                                int i6 = onVar.d << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (onVar.a[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, na9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(na9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.r(na9Var);
                if (r5 && !z3 && z) {
                    na9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (na9Var.i()) {
        }
        recyclerView.f.r(na9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        w99 w99Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        na9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (w99Var = recyclerView.d0) != null && !w99Var.c(V, V.d())) {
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
            kr5.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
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
    public final na9 k(int i, long j) {
        na9 na9Var;
        int i2;
        int i3;
        na9 na9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        z99 z99Var;
        na9 na9Var3;
        View view;
        na9 na9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ka9 ka9Var = recyclerView.v0;
        if (i < 0 || i >= ka9Var.b()) {
            StringBuilder p = ks2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(ka9Var.b());
            p.append(recyclerView.D());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (ka9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        na9Var2 = (na9) ((ArrayList) this.d).get(i7);
                        if (!na9Var2.s() && na9Var2.c() == i) {
                            na9Var2.a(32);
                            na9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            na9 na9Var5 = (na9) ((ArrayList) this.d).get(i8);
                            if (!na9Var5.s()) {
                                na9Var = null;
                                i2 = 1;
                                if (na9Var5.e == c) {
                                    na9Var5.a(32);
                                    na9Var2 = na9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            na9Var = null;
            i2 = 1;
            na9Var2 = null;
            i3 = na9Var2 != null ? i2 : 0;
        } else {
            na9Var = null;
            i2 = 1;
            i3 = 0;
            na9Var2 = null;
        }
        if (na9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                na9Var4 = (na9) arrayList.get(i9);
                if (!na9Var4.s() && na9Var4.c() == i && !na9Var4.h() && (ka9Var.g || !na9Var4.j())) {
                    na9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = na9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                na9 V = RecyclerView.V(view);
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
                        na9Var4 = na9Var;
                        break;
                    }
                    na9Var4 = (na9) arrayList2.get(i11);
                    if (!na9Var4.h() && na9Var4.c() == i && !na9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                na9 V2 = RecyclerView.V(view);
                vy6 vy6Var = recyclerView.e;
                hh2 hh2Var = (hh2) vy6Var.c;
                int indexOfChild = ((RecyclerView) ((r29) vy6Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    kr5.q(view, "view is not a child, cannot hide ");
                    return na9Var;
                }
                if (!hh2Var.w(indexOfChild)) {
                    wtb.h(view, "trying to unhide a view that was not hidden");
                    return na9Var;
                }
                hh2Var.q(indexOfChild);
                vy6Var.A0(view);
                vy6 vy6Var2 = recyclerView.e;
                hh2 hh2Var2 = (hh2) vy6Var2.c;
                int indexOfChild2 = ((RecyclerView) ((r29) vy6Var2.b).b).indexOfChild(view);
                int s = (indexOfChild2 == -1 || hh2Var2.w(indexOfChild2)) ? -1 : indexOfChild2 - hh2Var2.s(indexOfChild2);
                if (s == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(V2);
                    wtb.k(sb, recyclerView.D());
                    return na9Var;
                }
                recyclerView.e.z(s);
                j(view);
                V2.a(8224);
                na9Var4 = V2;
            }
            if (na9Var4 != null) {
                if (na9Var4.j()) {
                    i6 = ka9Var.g;
                } else {
                    int i12 = na9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + na9Var4 + recyclerView.D());
                    }
                    if (ka9Var.g || recyclerView.x.d(na9Var4.c) == na9Var4.f) {
                        r99 r99Var = recyclerView.x;
                        if (!r99Var.b || na9Var4.e == r99Var.c(na9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    na9Var4.a(4);
                    if (na9Var4.k()) {
                        recyclerView.removeDetachedView(na9Var4.a, false);
                        na9Var4.p.l(na9Var4);
                    } else if (na9Var4.s()) {
                        na9Var4.l &= -33;
                    }
                    i(na9Var4);
                    na9Var2 = na9Var;
                } else {
                    na9Var2 = na9Var4;
                    i3 = i2;
                }
            } else {
                na9Var2 = na9Var4;
            }
        }
        if (na9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = ks2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(ka9Var.b());
                p2.append(recyclerView.D());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            r99 r99Var2 = recyclerView.x;
            if (r99Var2.b) {
                long c2 = r99Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        na9 na9Var6 = (na9) arrayList.get(size5);
                        long j3 = na9Var6.e;
                        View view2 = na9Var6.a;
                        if (j3 == c2 && !na9Var6.s()) {
                            if (d == na9Var6.f) {
                                na9Var6.a(32);
                                if (na9Var6.j() && !ka9Var.g) {
                                    na9Var6.p(2, 14);
                                }
                                na9Var2 = na9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                na9 V3 = RecyclerView.V(view2);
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
                            na9 na9Var7 = (na9) arrayList2.get(size6);
                            if (na9Var7.e != c2 || na9Var7.f()) {
                                size6--;
                            } else if (d == na9Var7.f) {
                                arrayList2.remove(size6);
                                na9Var2 = na9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        na9Var2 = null;
                    }
                }
                if (na9Var2 != null) {
                    na9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (na9Var2 == null) {
                fa9 fa9Var = (fa9) this.g;
                if (fa9Var == null) {
                    fa9Var = new fa9();
                    this.g = fa9Var;
                }
                ea9 ea9Var = (ea9) fa9Var.a.get(d);
                if (ea9Var != null) {
                    ArrayList arrayList5 = ea9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((na9) arrayList5.get(size7)).f()) {
                                na9Var3 = (na9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                na9Var3 = null;
                if (na9Var3 != null) {
                    na9Var3.o();
                    int[] iArr = RecyclerView.R0;
                }
                na9Var2 = na9Var3;
            }
            if (na9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((fa9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                na9Var = null;
                na9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.R0;
                RecyclerView K = RecyclerView.K(na9Var2.a);
                if (K != null) {
                    na9Var2.b = new WeakReference(K);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                ea9 b = ((fa9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                na9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = na9Var2.a;
        if (i3 != 0 && !ka9Var.g && na9Var2.e(TLObject.FLAG_13)) {
            na9Var2.p(0, TLObject.FLAG_13);
            if (ka9Var.j) {
                recyclerView.r0(na9Var2, recyclerView.d0.l(ka9Var, na9Var2, w99.b(na9Var2) | TLObject.FLAG_12, na9Var2.d()));
            }
        }
        if (ka9Var.g && na9Var2.g()) {
            na9Var2.g = i;
        } else if (!na9Var2.g() || (na9Var2.l & 2) != 0 || na9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            na9Var2.t = recyclerView;
            int i13 = na9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((fa9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        z99Var = (z99) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(z99Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        z99Var = (z99) layoutParams;
                    } else {
                        z99Var = (z99) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(z99Var);
                    }
                    z99Var.a = na9Var2;
                    z99Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return na9Var2;
                }
            }
            r99 r99Var3 = recyclerView.x;
            r99Var3.getClass();
            na9Var2.c = f3;
            if (r99Var3.b) {
                na9Var2.e = r99Var3.c(f3);
            }
            na9Var2.p(i2, 519);
            int i14 = e4c.a;
            Trace.beginSection("RV OnBindView");
            r99Var3.u(na9Var2, f3, na9Var2.d());
            ArrayList arrayList6 = na9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            na9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof z99) {
                ((z99) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            ea9 b2 = ((fa9) this.g).b(na9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.P;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = zjc.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = zjc.e(view3);
                Object r4Var = e == null ? na9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    na9Var2.a(TLObject.FLAG_14);
                    zjc.l(view3, recyclerView.C0.e);
                }
            }
            if (ka9Var.g) {
                na9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            z99Var.a = na9Var2;
            z99Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return na9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        z99Var.a = na9Var2;
        z99Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return na9Var2;
    }

    public final void l(na9 na9Var) {
        if (na9Var.q) {
            ((ArrayList) this.d).remove(na9Var);
        } else {
            ((ArrayList) this.c).remove(na9Var);
        }
        na9Var.p = null;
        na9Var.q = false;
        na9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        y99 y99Var = ((RecyclerView) this.h).y;
        this.b = this.a + (y99Var != null ? y99Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public wh2(ip4 ip4Var, ip4 ip4Var2, int i, int i2, r00 r00Var, k20 k20Var, qub qubVar, Object obj) {
        this.c = ip4Var;
        this.d = ip4Var2;
        this.a = i;
        this.b = i2;
        this.e = r00Var;
        this.f = k20Var;
        this.g = qubVar;
        this.h = obj;
    }

    public wh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
