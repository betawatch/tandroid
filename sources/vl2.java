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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vl2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public vl2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(pp9 pp9Var, boolean z) {
        RecyclerView.p(pp9Var);
        if (pp9Var.e(TLObject.FLAG_14)) {
            pp9Var.p(0, TLObject.FLAG_14);
            sne.l(pp9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            to9 to9Var = recyclerView.x;
            if (to9Var != null) {
                to9Var.A(pp9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.B(pp9Var);
            }
        }
        pp9Var.t = null;
        hp9 hp9Var = (hp9) this.g;
        if (hp9Var == null) {
            hp9Var = new hp9();
            this.g = hp9Var;
        }
        int i = pp9Var.f;
        ArrayList arrayList = hp9Var.b(i).a;
        if (((gp9) hp9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        pp9Var.o();
        arrayList.add(pp9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        mp9 mp9Var = recyclerView.y0;
        if (i >= 0 && i < mp9Var.b()) {
            return !mp9Var.g ? i : recyclerView.d.f(i, 0);
        }
        StringBuilder l = ayb.l(i, "invalid position ", ". State item count is ");
        l.append(mp9Var.b());
        l.append(recyclerView.F());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final vl2 c(i30 i30Var) {
        return new vl2((cx4) this.c, (cx4) this.d, this.a, this.b, i30Var, (a50) this.f, (awd) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((cx4) this.c).t, "audio/raw");
    }

    public final void e(to9 to9Var, to9 to9Var2) {
        ((ArrayList) this.c).clear();
        f();
        hp9 hp9Var = (hp9) this.g;
        if (hp9Var == null) {
            hp9Var = new hp9();
            this.g = hp9Var;
        }
        if (to9Var != null) {
            hp9Var.b--;
        }
        if (hp9Var.b == 0) {
            hp9Var.a();
        }
        if (to9Var2 != null) {
            hp9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        pp ppVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = ppVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        ppVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((pp9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp9 X = RecyclerView.X(view);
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
    public final void i(pp9 pp9Var) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp ppVar = recyclerView.x0;
        boolean k = pp9Var.k();
        View view = pp9Var.a;
        boolean z3 = true;
        if (k || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(pp9Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (pp9Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + pp9Var + recyclerView.F());
        }
        if (pp9Var.r()) {
            po6.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        if ((pp9Var.l & 16) == 0) {
            WeakHashMap weakHashMap = sne.a;
            if (view.hasTransientState()) {
                z = true;
                if (pp9Var.i()) {
                    z3 = false;
                } else {
                    if (this.b <= 0 || pp9Var.e(526)) {
                        z2 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.b && size > 0) {
                            g(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.U0;
                        if (size > 0) {
                            int i = pp9Var.c;
                            if (ppVar.b != null) {
                                int i2 = ppVar.e << 1;
                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                    if (ppVar.b[i3] == i) {
                                        break;
                                    }
                                }
                            }
                            int i4 = size - 1;
                            loop1: while (i4 >= 0) {
                                int i5 = ((pp9) arrayList.get(i4)).c;
                                if (ppVar.b == null) {
                                    break;
                                }
                                int i6 = ppVar.e << 1;
                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                    if (ppVar.b[i7] == i5) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i4 + 1;
                        }
                        arrayList.add(size, pp9Var);
                        z2 = true;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        a(pp9Var, true);
                    }
                    r5 = z2;
                }
                recyclerView.f.B(pp9Var);
                if (r5 && !z3 && z) {
                    pp9Var.t = null;
                    return;
                }
                return;
            }
        }
        z = false;
        if (pp9Var.i()) {
        }
        recyclerView.f.B(pp9Var);
        if (r5) {
        }
    }

    public final void j(View view) {
        yo9 yo9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (yo9Var = recyclerView.g0) != null && !yo9Var.c(X, X.d())) {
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
            po6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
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
    public final pp9 k(int i, long j) {
        pp9 pp9Var;
        int i2;
        int i3;
        pp9 pp9Var2;
        long j2;
        boolean z;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        bp9 bp9Var;
        pp9 pp9Var3;
        View view;
        pp9 pp9Var4;
        int i6;
        int size;
        int f;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        RecyclerView recyclerView = (RecyclerView) this.h;
        mp9 mp9Var = recyclerView.y0;
        if (i < 0 || i >= mp9Var.b()) {
            StringBuilder p = sw2.p("Invalid item position ", i, "(", i, "). Item count:");
            p.append(mp9Var.b());
            p.append(recyclerView.F());
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (mp9Var.g) {
            ArrayList arrayList3 = (ArrayList) this.d;
            if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        pp9Var2 = (pp9) ((ArrayList) this.d).get(i7);
                        if (!pp9Var2.s() && pp9Var2.c() == i) {
                            pp9Var2.a(32);
                            pp9Var = null;
                            i2 = 1;
                            break;
                        }
                        i7++;
                    } else if (recyclerView.x.b && (f = recyclerView.d.f(i, 0)) > 0 && f < recyclerView.x.b()) {
                        long c = recyclerView.x.c(f);
                        for (int i8 = 0; i8 < size; i8++) {
                            pp9 pp9Var5 = (pp9) ((ArrayList) this.d).get(i8);
                            if (!pp9Var5.s()) {
                                pp9Var = null;
                                i2 = 1;
                                if (pp9Var5.e == c) {
                                    pp9Var5.a(32);
                                    pp9Var2 = pp9Var5;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            pp9Var = null;
            i2 = 1;
            pp9Var2 = null;
            i3 = pp9Var2 != null ? i2 : 0;
        } else {
            pp9Var = null;
            i2 = 1;
            i3 = 0;
            pp9Var2 = null;
        }
        if (pp9Var2 == null) {
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                pp9Var4 = (pp9) arrayList.get(i9);
                if (!pp9Var4.s() && pp9Var4.c() == i && !pp9Var4.h() && (mp9Var.g || !pp9Var4.j())) {
                    pp9Var4.a(32);
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.e.d;
            int size3 = arrayList4.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size3) {
                    view = pp9Var;
                    break;
                }
                view = (View) arrayList4.get(i10);
                pp9 X = RecyclerView.X(view);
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
                        pp9Var4 = pp9Var;
                        break;
                    }
                    pp9Var4 = (pp9) arrayList2.get(i11);
                    if (!pp9Var4.h() && pp9Var4.c() == i && !pp9Var4.f()) {
                        arrayList2.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                pp9 X2 = RecyclerView.X(view);
                ta7 ta7Var = recyclerView.e;
                gl2 gl2Var = (gl2) ta7Var.c;
                int indexOfChild = ((RecyclerView) ((kc5) ta7Var.b).b).indexOfChild(view);
                if (indexOfChild < 0) {
                    po6.i(view, "view is not a child, cannot hide ");
                    return pp9Var;
                }
                if (!gl2Var.F(indexOfChild)) {
                    zwd.g(view, "trying to unhide a view that was not hidden");
                    return pp9Var;
                }
                gl2Var.x(indexOfChild);
                ta7Var.D0(view);
                ta7 ta7Var2 = recyclerView.e;
                gl2 gl2Var2 = (gl2) ta7Var2.c;
                int indexOfChild2 = ((RecyclerView) ((kc5) ta7Var2.b).b).indexOfChild(view);
                int z2 = (indexOfChild2 == -1 || gl2Var2.F(indexOfChild2)) ? -1 : indexOfChild2 - gl2Var2.z(indexOfChild2);
                if (z2 == -1) {
                    StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                    sb.append(X2);
                    zwd.i(sb, recyclerView.F());
                    return pp9Var;
                }
                recyclerView.e.y(z2);
                j(view);
                X2.a(8224);
                pp9Var4 = X2;
            }
            if (pp9Var4 != null) {
                if (pp9Var4.j()) {
                    i6 = mp9Var.g;
                } else {
                    int i12 = pp9Var4.c;
                    if (i12 < 0 || i12 >= recyclerView.x.b()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + pp9Var4 + recyclerView.F());
                    }
                    if (mp9Var.g || recyclerView.x.d(pp9Var4.c) == pp9Var4.f) {
                        to9 to9Var = recyclerView.x;
                        if (!to9Var.b || pp9Var4.e == to9Var.c(pp9Var4.c)) {
                            i6 = i2;
                        }
                    }
                    i6 = 0;
                }
                if (i6 == 0) {
                    pp9Var4.a(4);
                    if (pp9Var4.k()) {
                        recyclerView.removeDetachedView(pp9Var4.a, false);
                        pp9Var4.p.l(pp9Var4);
                    } else if (pp9Var4.s()) {
                        pp9Var4.l &= -33;
                    }
                    i(pp9Var4);
                    pp9Var2 = pp9Var;
                } else {
                    pp9Var2 = pp9Var4;
                    i3 = i2;
                }
            } else {
                pp9Var2 = pp9Var4;
            }
        }
        if (pp9Var2 == null) {
            int f2 = recyclerView.d.f(i, 0);
            if (f2 < 0 || f2 >= recyclerView.x.b()) {
                StringBuilder p2 = sw2.p("Inconsistency detected. Invalid item position ", i, "(offset:", f2, ").state:");
                p2.append(mp9Var.b());
                p2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(p2.toString());
            }
            int d = recyclerView.x.d(f2);
            j2 = 4;
            to9 to9Var2 = recyclerView.x;
            if (to9Var2.b) {
                long c2 = to9Var2.c(f2);
                int size5 = arrayList.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        pp9 pp9Var6 = (pp9) arrayList.get(size5);
                        long j3 = pp9Var6.e;
                        View view2 = pp9Var6.a;
                        if (j3 == c2 && !pp9Var6.s()) {
                            if (d == pp9Var6.f) {
                                pp9Var6.a(32);
                                if (pp9Var6.j() && !mp9Var.g) {
                                    pp9Var6.p(2, 14);
                                }
                                pp9Var2 = pp9Var6;
                            } else {
                                arrayList.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                pp9 X3 = RecyclerView.X(view2);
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
                            pp9 pp9Var7 = (pp9) arrayList2.get(size6);
                            if (pp9Var7.e != c2 || pp9Var7.f()) {
                                size6--;
                            } else if (d == pp9Var7.f) {
                                arrayList2.remove(size6);
                                pp9Var2 = pp9Var7;
                            } else {
                                g(size6);
                            }
                        }
                        pp9Var2 = null;
                    }
                }
                if (pp9Var2 != null) {
                    pp9Var2.c = f2;
                    i3 = i2;
                }
            }
            if (pp9Var2 == null) {
                hp9 hp9Var = (hp9) this.g;
                if (hp9Var == null) {
                    hp9Var = new hp9();
                    this.g = hp9Var;
                }
                gp9 gp9Var = (gp9) hp9Var.a.get(d);
                if (gp9Var != null) {
                    ArrayList arrayList5 = gp9Var.a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((pp9) arrayList5.get(size7)).f()) {
                                pp9Var3 = (pp9) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                pp9Var3 = null;
                if (pp9Var3 != null) {
                    pp9Var3.o();
                    int[] iArr = RecyclerView.U0;
                }
                pp9Var2 = pp9Var3;
            }
            if (pp9Var2 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = ((hp9) this.g).b(d).c;
                    if (j4 != 0 && j4 + nanoTime >= j) {
                        return null;
                    }
                }
                pp9Var = null;
                pp9Var2 = recyclerView.x.a(recyclerView, d);
                int[] iArr2 = RecyclerView.U0;
                RecyclerView M = RecyclerView.M(pp9Var2.a);
                if (M != null) {
                    pp9Var2.b = new WeakReference(M);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                gp9 b = ((hp9) this.g).b(d);
                long j5 = b.c;
                if (j5 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j5 / 4) * 3);
                }
                b.c = nanoTime2;
            } else {
                pp9Var = null;
            }
        } else {
            j2 = 4;
        }
        View view3 = pp9Var2.a;
        if (i3 != 0 && !mp9Var.g && pp9Var2.e(TLObject.FLAG_13)) {
            pp9Var2.p(0, TLObject.FLAG_13);
            if (mp9Var.j) {
                recyclerView.t0(pp9Var2, recyclerView.g0.l(mp9Var, pp9Var2, yo9.b(pp9Var2) | TLObject.FLAG_12, pp9Var2.d()));
            }
        }
        if (mp9Var.g && pp9Var2.g()) {
            pp9Var2.g = i;
        } else if (!pp9Var2.g() || (pp9Var2.l & 2) != 0 || pp9Var2.h()) {
            z = false;
            int f3 = recyclerView.d.f(i, 0);
            pp9Var2.t = recyclerView;
            int i13 = pp9Var2.f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j6 = ((hp9) this.g).b(i13).d;
                if (j6 != 0 && j6 + nanoTime3 >= j) {
                    i5 = 0;
                    i4 = i2;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams == null) {
                        bp9Var = (bp9) recyclerView.generateDefaultLayoutParams();
                        view3.setLayoutParams(bp9Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        bp9Var = (bp9) layoutParams;
                    } else {
                        bp9Var = (bp9) recyclerView.generateLayoutParams(layoutParams);
                        view3.setLayoutParams(bp9Var);
                    }
                    bp9Var.a = pp9Var2;
                    bp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
                    return pp9Var2;
                }
            }
            to9 to9Var3 = recyclerView.x;
            to9Var3.getClass();
            pp9Var2.c = f3;
            if (to9Var3.b) {
                pp9Var2.e = to9Var3.c(f3);
            }
            pp9Var2.p(i2, 519);
            int i14 = o5e.a;
            Trace.beginSection("RV OnBindView");
            to9Var3.w(pp9Var2, f3, pp9Var2.d());
            ArrayList arrayList6 = pp9Var2.m;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            pp9Var2.l &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if (layoutParams2 instanceof bp9) {
                ((bp9) layoutParams2).c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            gp9 b2 = ((hp9) this.g).b(pp9Var2.f);
            long j7 = b2.d;
            if (j7 != 0) {
                nanoTime4 = (nanoTime4 / j2) + ((j7 / j2) * 3);
            }
            b2.d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.S;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                i4 = 1;
            } else {
                WeakHashMap weakHashMap = sne.a;
                i4 = 1;
                if (view3.getImportantForAccessibility() == 0) {
                    view3.setImportantForAccessibility(1);
                }
                View.AccessibilityDelegate e = sne.e(view3);
                Object r4Var = e == null ? pp9Var : e instanceof q4 ? ((q4) e).a : new r4(e);
                if (r4Var == null || r4Var.getClass().equals(r4.class)) {
                    pp9Var2.a(TLObject.FLAG_14);
                    sne.l(view3, recyclerView.F0.e);
                }
            }
            if (mp9Var.g) {
                pp9Var2.g = i;
            }
            i5 = i4;
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
            }
            bp9Var.a = pp9Var2;
            bp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
            return pp9Var2;
        }
        i4 = i2;
        i5 = 0;
        z = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
        }
        bp9Var.a = pp9Var2;
        bp9Var.d = (i3 != 0 || i5 == 0) ? z : i4;
        return pp9Var2;
    }

    public final void l(pp9 pp9Var) {
        if (pp9Var.q) {
            ((ArrayList) this.d).remove(pp9Var);
        } else {
            ((ArrayList) this.c).remove(pp9Var);
        }
        pp9Var.p = null;
        pp9Var.q = false;
        pp9Var.l &= -33;
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.e;
        ap9 ap9Var = ((RecyclerView) this.h).y;
        this.b = this.a + (ap9Var != null ? ap9Var.i : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public vl2(cx4 cx4Var, cx4 cx4Var2, int i, int i2, i30 i30Var, a50 a50Var, awd awdVar, Object obj) {
        this.c = cx4Var;
        this.d = cx4Var2;
        this.a = i;
        this.b = i2;
        this.e = i30Var;
        this.f = a50Var;
        this.g = awdVar;
        this.h = obj;
    }

    public vl2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
