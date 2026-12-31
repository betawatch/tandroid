// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wpe {
    public final boolean a;
    public c27 d;
    public c27 f;
    public c27 h;
    public int[] j;
    public int[] l;
    public upe[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ fqe x;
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
    public final cqe v = new cqe(0);
    public final cqe w = new cqe(-100000);

    public wpe(fqe fqeVar, boolean z) {
        this.x = fqeVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, aqe aqeVar, cqe cqeVar, boolean z) {
        if (aqeVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((upe) obj).a.equals(aqeVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new upe(aqeVar, cqeVar));
        }
    }

    public static boolean m(int[] iArr, upe upeVar) {
        if (!upeVar.c) {
            return false;
        }
        aqe aqeVar = upeVar.a;
        int i = aqeVar.a;
        int i2 = aqeVar.b;
        int i3 = iArr[i] + upeVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(c27 c27Var, boolean z) {
        for (cqe cqeVar : (cqe[]) ((Object[]) c27Var.d)) {
            cqeVar.a = TLObject.FLAG_31;
        }
        xpe[] xpeVarArr = (xpe[]) ((Object[]) f().d);
        for (int i = 0; i < xpeVarArr.length; i++) {
            int d = xpeVarArr[i].d(z);
            cqe cqeVar2 = (cqe) ((Object[]) c27Var.d)[((int[]) c27Var.b)[i]];
            int i2 = cqeVar2.a;
            if (!z) {
                d = -d;
            }
            cqeVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        fqe fqeVar = this.x;
        int childCount = fqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zpe e = fqeVar.e(i);
            bqe bqeVar = e.a;
            boolean z2 = this.a;
            aqe aqeVar = (z2 ? bqeVar.b : bqeVar.a).b;
            int i2 = z ? aqeVar.a : aqeVar.b;
            iArr[i2] = Math.max(iArr[i2], fqeVar.g(e, z2, z));
        }
    }

    public final c27 c(boolean z) {
        aqe aqeVar;
        vpe vpeVar = new vpe(aqe.class, cqe.class);
        dqe[] dqeVarArr = (dqe[]) ((Object[]) f().c);
        int length = dqeVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                aqeVar = dqeVarArr[i].b;
            } else {
                aqe aqeVar2 = dqeVarArr[i].b;
                aqeVar = new aqe(aqeVar2.b, aqeVar2.a);
            }
            cqe cqeVar = new cqe();
            cqeVar.a = TLObject.FLAG_31;
            vpeVar.add(Pair.create(aqeVar, cqeVar));
        }
        return vpeVar.c();
    }

    public final upe[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            c27 c27Var = this.f;
            if (c27Var == null) {
                c27Var = c(true);
                this.f = c27Var;
            }
            if (!this.g) {
                a(c27Var, true);
                this.g = true;
            }
            c27 c27Var2 = this.f;
            int i = 0;
            while (true) {
                aqe[] aqeVarArr = (aqe[]) ((Object[]) c27Var2.c);
                if (i >= aqeVarArr.length) {
                    break;
                }
                j(arrayList, aqeVarArr[i], ((cqe[]) ((Object[]) c27Var2.d))[i], false);
                i++;
            }
            c27 c27Var3 = this.h;
            if (c27Var3 == null) {
                c27Var3 = c(false);
                this.h = c27Var3;
            }
            if (!this.i) {
                a(c27Var3, false);
                this.i = true;
            }
            c27 c27Var4 = this.h;
            int i2 = 0;
            while (true) {
                aqe[] aqeVarArr2 = (aqe[]) ((Object[]) c27Var4.c);
                if (i2 >= aqeVarArr2.length) {
                    break;
                }
                j(arrayList2, aqeVarArr2[i2], ((cqe[]) ((Object[]) c27Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new aqe(i3, i4), new cqe(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new aqe(0, e), this.v, false);
            j(arrayList2, new aqe(e, 0), this.w, false);
            upe[] q = q(arrayList);
            upe[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(upe[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (upe[]) objArr;
        }
        if (!this.o) {
            c27 c27Var5 = this.f;
            if (c27Var5 == null) {
                c27Var5 = c(true);
                this.f = c27Var5;
            }
            if (!this.g) {
                a(c27Var5, true);
                this.g = true;
            }
            c27 c27Var6 = this.h;
            if (c27Var6 == null) {
                c27Var6 = c(false);
                this.h = c27Var6;
            }
            if (!this.i) {
                a(c27Var6, false);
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
        fqe.h("Table grid count out of bounds");
        throw null;
    }

    public final c27 f() {
        dqe dqeVar;
        int i;
        Object tpeVar;
        c27 c27Var = this.d;
        boolean z = this.a;
        fqe fqeVar = this.x;
        if (c27Var == null) {
            vpe vpeVar = new vpe(dqe.class, xpe.class);
            int childCount = fqeVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                bqe bqeVar = fqeVar.e(i2).a;
                dqe dqeVar2 = z ? bqeVar.b : bqeVar.a;
                dqe dqeVar3 = dqe.e;
                switch (dqeVar2.a(z).a) {
                    case 3:
                        tpeVar = new tpe();
                        break;
                    default:
                        tpeVar = new xpe();
                        break;
                }
                vpeVar.add(Pair.create(dqeVar2, tpeVar));
            }
            c27Var = vpeVar.c();
            this.d = c27Var;
        }
        if (!this.e) {
            for (xpe xpeVar : (xpe[]) ((Object[]) c27Var.d)) {
                xpeVar.c();
            }
            int childCount2 = fqeVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                zpe e = fqeVar.e(i3);
                bqe bqeVar2 = e.a;
                if (z) {
                    dqeVar = bqeVar2.b;
                    i = e.k;
                } else {
                    dqeVar = bqeVar2.a;
                    i = e.l;
                }
                int f = fqeVar.f(e, z, false) + fqeVar.f(e, z, true) + i;
                float f2 = dqeVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                c27 c27Var2 = this.d;
                xpe xpeVar2 = (xpe) ((Object[]) c27Var2.d)[((int[]) c27Var2.b)[i3]];
                xpeVar2.c &= (dqeVar.c == fqe.a0 && f2 == 0.0f) ? 0 : 2;
                int a = dqeVar.a(z).a(e, i4);
                xpeVar2.b(a, i4 - a);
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
            fqe fqeVar = this.x;
            if (!z2) {
                int childCount = fqeVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    bqe bqeVar = fqeVar.e(i).a;
                    if ((z3 ? bqeVar.b : bqeVar.a).d != 0.0f) {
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
                    iArr2 = new int[fqeVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (fqeVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = fqeVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        bqe bqeVar2 = fqeVar.e(i2).a;
                        f += (z3 ? bqeVar2.b : bqeVar2.a).d;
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
        fqe fqeVar = this.x;
        int childCount = fqeVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            bqe bqeVar = fqeVar.e(i4).a;
            aqe aqeVar = (this.a ? bqeVar.b : bqeVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, aqeVar.a), aqeVar.b), aqeVar.a());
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
        cqe cqeVar = this.w;
        cqe cqeVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            cqeVar2.a = 0;
            cqeVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            cqeVar2.a = 0;
            cqeVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        cqeVar2.a = size;
        cqeVar.a = -size;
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
            fqe.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        fqe fqeVar = this.x;
        int childCount = fqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            bqe bqeVar = fqeVar.e(i2).a;
            float f2 = (this.a ? bqeVar.b : bqeVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(upe[] upeVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < upeVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (upe upeVar : upeVarArr) {
                    z2 |= m(iArr, upeVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[upeVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = upeVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, upeVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= upeVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    upe upeVar2 = upeVarArr[i5];
                    aqe aqeVar = upeVar2.a;
                    if (aqeVar.a >= aqeVar.b) {
                        upeVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final upe[] q(ArrayList arrayList) {
        mo6 mo6Var = new mo6(this, (upe[]) arrayList.toArray(new upe[0]));
        int length = ((upe[][]) mo6Var.d).length;
        for (int i = 0; i < length; i++) {
            mo6Var.H(i);
        }
        return (upe[]) mo6Var.c;
    }
}
