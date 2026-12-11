// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zqb {
    public final boolean a;
    public op9 d;
    public op9 f;
    public op9 h;
    public int[] j;
    public int[] l;
    public xqb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ jrb x;
    public int b = TLObject.FLAG_31;
    public int c = TLObject.FLAG_31;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final frb v = new frb(0);
    public final frb w = new frb(-100000);

    public zqb(jrb jrbVar, boolean z) {
        this.x = jrbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, drb drbVar, frb frbVar, boolean z) {
        if (drbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((xqb) obj).a.equals(drbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new xqb(drbVar, frbVar));
        }
    }

    public static boolean m(int[] iArr, xqb xqbVar) {
        if (!xqbVar.c) {
            return false;
        }
        drb drbVar = xqbVar.a;
        int i = drbVar.a;
        int i2 = drbVar.b;
        int i3 = iArr[i] + xqbVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(op9 op9Var, boolean z) {
        for (frb frbVar : (frb[]) ((Object[]) op9Var.d)) {
            frbVar.a = TLObject.FLAG_31;
        }
        arb[] arbVarArr = (arb[]) ((Object[]) f().d);
        for (int i = 0; i < arbVarArr.length; i++) {
            int d = arbVarArr[i].d(z);
            frb frbVar2 = (frb) ((Object[]) op9Var.d)[((int[]) op9Var.b)[i]];
            int i2 = frbVar2.a;
            if (!z) {
                d = -d;
            }
            frbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        jrb jrbVar = this.x;
        int childCount = jrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            crb e = jrbVar.e(i);
            erb erbVar = e.a;
            boolean z2 = this.a;
            drb drbVar = (z2 ? erbVar.b : erbVar.a).b;
            int i2 = z ? drbVar.a : drbVar.b;
            iArr[i2] = Math.max(iArr[i2], jrbVar.g(e, z2, z));
        }
    }

    public final op9 c(boolean z) {
        drb drbVar;
        yqb yqbVar = new yqb(drb.class, frb.class);
        grb[] grbVarArr = (grb[]) ((Object[]) f().c);
        int length = grbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                drbVar = grbVarArr[i].b;
            } else {
                drb drbVar2 = grbVarArr[i].b;
                drbVar = new drb(drbVar2.b, drbVar2.a);
            }
            frb frbVar = new frb();
            frbVar.a = TLObject.FLAG_31;
            yqbVar.add(Pair.create(drbVar, frbVar));
        }
        return yqbVar.h();
    }

    public final xqb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            op9 op9Var = this.f;
            if (op9Var == null) {
                op9Var = c(true);
                this.f = op9Var;
            }
            if (!this.g) {
                a(op9Var, true);
                this.g = true;
            }
            op9 op9Var2 = this.f;
            int i = 0;
            while (true) {
                drb[] drbVarArr = (drb[]) ((Object[]) op9Var2.c);
                if (i >= drbVarArr.length) {
                    break;
                }
                j(arrayList, drbVarArr[i], ((frb[]) ((Object[]) op9Var2.d))[i], false);
                i++;
            }
            op9 op9Var3 = this.h;
            if (op9Var3 == null) {
                op9Var3 = c(false);
                this.h = op9Var3;
            }
            if (!this.i) {
                a(op9Var3, false);
                this.i = true;
            }
            op9 op9Var4 = this.h;
            int i2 = 0;
            while (true) {
                drb[] drbVarArr2 = (drb[]) ((Object[]) op9Var4.c);
                if (i2 >= drbVarArr2.length) {
                    break;
                }
                j(arrayList2, drbVarArr2[i2], ((frb[]) ((Object[]) op9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new drb(i3, i4), new frb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new drb(0, e), this.v, false);
            j(arrayList2, new drb(e, 0), this.w, false);
            xqb[] q = q(arrayList);
            xqb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(xqb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (xqb[]) objArr;
        }
        if (!this.o) {
            op9 op9Var5 = this.f;
            if (op9Var5 == null) {
                op9Var5 = c(true);
                this.f = op9Var5;
            }
            if (!this.g) {
                a(op9Var5, true);
                this.g = true;
            }
            op9 op9Var6 = this.h;
            if (op9Var6 == null) {
                op9Var6 = c(false);
                this.h = op9Var6;
            }
            if (!this.i) {
                a(op9Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        jrb.h("Table grid count out of bounds");
        throw null;
    }

    public final op9 f() {
        grb grbVar;
        int i;
        Object wqbVar;
        op9 op9Var = this.d;
        boolean z = this.a;
        jrb jrbVar = this.x;
        if (op9Var == null) {
            yqb yqbVar = new yqb(grb.class, arb.class);
            int childCount = jrbVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                erb erbVar = jrbVar.e(i2).a;
                grb grbVar2 = z ? erbVar.b : erbVar.a;
                grb grbVar3 = grb.e;
                switch (grbVar2.a(z).a) {
                    case 3:
                        wqbVar = new wqb();
                        break;
                    default:
                        wqbVar = new arb();
                        break;
                }
                yqbVar.add(Pair.create(grbVar2, wqbVar));
            }
            op9Var = yqbVar.h();
            this.d = op9Var;
        }
        if (!this.e) {
            for (arb arbVar : (arb[]) ((Object[]) op9Var.d)) {
                arbVar.c();
            }
            int childCount2 = jrbVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                crb e = jrbVar.e(i3);
                erb erbVar2 = e.a;
                if (z) {
                    grbVar = erbVar2.b;
                    i = e.k;
                } else {
                    grbVar = erbVar2.a;
                    i = e.l;
                }
                int f = jrbVar.f(e, z, false) + jrbVar.f(e, z, true) + i;
                float f2 = grbVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                op9 op9Var2 = this.d;
                arb arbVar2 = (arb) ((Object[]) op9Var2.d)[((int[]) op9Var2.b)[i3]];
                arbVar2.c &= (grbVar.c == jrb.U && f2 == 0.0f) ? 0 : 2;
                int a = grbVar.a(z).a(e, i4);
                arbVar2.b(a, i4 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        boolean z;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            jrb jrbVar = this.x;
            if (!z2) {
                int childCount = jrbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    erb erbVar = jrbVar.e(i).a;
                    if ((z3 ? erbVar.b : erbVar.a).d != 0.0f) {
                        z = true;
                        break;
                    }
                    i++;
                }
                this.r = z;
                this.s = true;
            }
            if (this.r) {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[jrbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (jrbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = jrbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        erb erbVar2 = jrbVar.e(i2).a;
                        f += (z3 ? erbVar2.b : erbVar2.a).d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            } else {
                p(d(), iArr, true);
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        int i = this.c;
        int i2 = TLObject.FLAG_31;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        jrb jrbVar = this.x;
        int childCount = jrbVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            erb erbVar = jrbVar.e(i4).a;
            drb drbVar = (this.a ? erbVar.b : erbVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, drbVar.a), drbVar.b), drbVar.a());
        }
        if (i3 != -1) {
            i2 = i3;
        }
        int max = Math.max(0, i2);
        this.c = max;
        return max;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        frb frbVar = this.w;
        frb frbVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            frbVar2.a = 0;
            frbVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            frbVar2.a = 0;
            frbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        frbVar2.a = size;
        frbVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = TLObject.FLAG_31;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        if (i == Integer.MIN_VALUE || i >= h()) {
            this.b = i;
        } else {
            jrb.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        jrb jrbVar = this.x;
        int childCount = jrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            erb erbVar = jrbVar.e(i2).a;
            float f2 = (this.a ? erbVar.b : erbVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(xqb[] xqbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < xqbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (xqb xqbVar : xqbVarArr) {
                    z2 |= m(iArr, xqbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[xqbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = xqbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, xqbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= xqbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    xqb xqbVar2 = xqbVarArr[i5];
                    drb drbVar = xqbVar2.a;
                    if (drbVar.a >= drbVar.b) {
                        xqbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final xqb[] q(ArrayList arrayList) {
        jac jacVar = new jac(this, (xqb[]) arrayList.toArray(new xqb[0]));
        int length = ((xqb[][]) jacVar.d).length;
        for (int i = 0; i < length; i++) {
            jacVar.w(i);
        }
        return (xqb[]) jacVar.c;
    }
}
