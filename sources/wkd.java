// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wkd {
    public final boolean a;
    public sg8 d;
    public sg8 f;
    public sg8 h;
    public int[] j;
    public int[] l;
    public ukd[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ gld x;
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
    public final cld v = new cld(0);
    public final cld w = new cld(-100000);

    public wkd(gld gldVar, boolean z) {
        this.x = gldVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, ald aldVar, cld cldVar, boolean z) {
        if (aldVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((ukd) obj).a.equals(aldVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new ukd(aldVar, cldVar));
        }
    }

    public static boolean m(int[] iArr, ukd ukdVar) {
        if (!ukdVar.c) {
            return false;
        }
        ald aldVar = ukdVar.a;
        int i = aldVar.a;
        int i2 = aldVar.b;
        int i3 = iArr[i] + ukdVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(sg8 sg8Var, boolean z) {
        for (cld cldVar : (cld[]) ((Object[]) sg8Var.d)) {
            cldVar.a = TLObject.FLAG_31;
        }
        xkd[] xkdVarArr = (xkd[]) ((Object[]) f().d);
        for (int i = 0; i < xkdVarArr.length; i++) {
            int d = xkdVarArr[i].d(z);
            cld cldVar2 = (cld) ((Object[]) sg8Var.d)[((int[]) sg8Var.b)[i]];
            int i2 = cldVar2.a;
            if (!z) {
                d = -d;
            }
            cldVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        gld gldVar = this.x;
        int childCount = gldVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zkd e = gldVar.e(i);
            bld bldVar = e.a;
            boolean z2 = this.a;
            ald aldVar = (z2 ? bldVar.b : bldVar.a).b;
            int i2 = z ? aldVar.a : aldVar.b;
            iArr[i2] = Math.max(iArr[i2], gldVar.g(e, z2, z));
        }
    }

    public final sg8 c(boolean z) {
        ald aldVar;
        vkd vkdVar = new vkd(ald.class, cld.class);
        dld[] dldVarArr = (dld[]) ((Object[]) f().c);
        int length = dldVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                aldVar = dldVarArr[i].b;
            } else {
                ald aldVar2 = dldVarArr[i].b;
                aldVar = new ald(aldVar2.b, aldVar2.a);
            }
            cld cldVar = new cld();
            cldVar.a = TLObject.FLAG_31;
            vkdVar.add(Pair.create(aldVar, cldVar));
        }
        return vkdVar.c();
    }

    public final ukd[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            sg8 sg8Var = this.f;
            if (sg8Var == null) {
                sg8Var = c(true);
                this.f = sg8Var;
            }
            if (!this.g) {
                a(sg8Var, true);
                this.g = true;
            }
            sg8 sg8Var2 = this.f;
            int i = 0;
            while (true) {
                ald[] aldVarArr = (ald[]) ((Object[]) sg8Var2.c);
                if (i >= aldVarArr.length) {
                    break;
                }
                j(arrayList, aldVarArr[i], ((cld[]) ((Object[]) sg8Var2.d))[i], false);
                i++;
            }
            sg8 sg8Var3 = this.h;
            if (sg8Var3 == null) {
                sg8Var3 = c(false);
                this.h = sg8Var3;
            }
            if (!this.i) {
                a(sg8Var3, false);
                this.i = true;
            }
            sg8 sg8Var4 = this.h;
            int i2 = 0;
            while (true) {
                ald[] aldVarArr2 = (ald[]) ((Object[]) sg8Var4.c);
                if (i2 >= aldVarArr2.length) {
                    break;
                }
                j(arrayList2, aldVarArr2[i2], ((cld[]) ((Object[]) sg8Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new ald(i3, i4), new cld(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new ald(0, e), this.v, false);
            j(arrayList2, new ald(e, 0), this.w, false);
            ukd[] q = q(arrayList);
            ukd[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(ukd[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (ukd[]) objArr;
        }
        if (!this.o) {
            sg8 sg8Var5 = this.f;
            if (sg8Var5 == null) {
                sg8Var5 = c(true);
                this.f = sg8Var5;
            }
            if (!this.g) {
                a(sg8Var5, true);
                this.g = true;
            }
            sg8 sg8Var6 = this.h;
            if (sg8Var6 == null) {
                sg8Var6 = c(false);
                this.h = sg8Var6;
            }
            if (!this.i) {
                a(sg8Var6, false);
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
        gld.h("Table grid count out of bounds");
        throw null;
    }

    public final sg8 f() {
        dld dldVar;
        int i;
        Object tkdVar;
        sg8 sg8Var = this.d;
        boolean z = this.a;
        gld gldVar = this.x;
        if (sg8Var == null) {
            vkd vkdVar = new vkd(dld.class, xkd.class);
            int childCount = gldVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                bld bldVar = gldVar.e(i2).a;
                dld dldVar2 = z ? bldVar.b : bldVar.a;
                dld dldVar3 = dld.e;
                switch (dldVar2.a(z).a) {
                    case 3:
                        tkdVar = new tkd();
                        break;
                    default:
                        tkdVar = new xkd();
                        break;
                }
                vkdVar.add(Pair.create(dldVar2, tkdVar));
            }
            sg8Var = vkdVar.c();
            this.d = sg8Var;
        }
        if (!this.e) {
            for (xkd xkdVar : (xkd[]) ((Object[]) sg8Var.d)) {
                xkdVar.c();
            }
            int childCount2 = gldVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                zkd e = gldVar.e(i3);
                bld bldVar2 = e.a;
                if (z) {
                    dldVar = bldVar2.b;
                    i = e.k;
                } else {
                    dldVar = bldVar2.a;
                    i = e.l;
                }
                int f = gldVar.f(e, z, false) + gldVar.f(e, z, true) + i;
                float f2 = dldVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                sg8 sg8Var2 = this.d;
                xkd xkdVar2 = (xkd) ((Object[]) sg8Var2.d)[((int[]) sg8Var2.b)[i3]];
                xkdVar2.c &= (dldVar.c == gld.a0 && f2 == 0.0f) ? 0 : 2;
                int a = dldVar.a(z).a(e, i4);
                xkdVar2.b(a, i4 - a);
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
            gld gldVar = this.x;
            if (!z2) {
                int childCount = gldVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    bld bldVar = gldVar.e(i).a;
                    if ((z3 ? bldVar.b : bldVar.a).d != 0.0f) {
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
                    iArr2 = new int[gldVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (gldVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = gldVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        bld bldVar2 = gldVar.e(i2).a;
                        f += (z3 ? bldVar2.b : bldVar2.a).d;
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
        gld gldVar = this.x;
        int childCount = gldVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            bld bldVar = gldVar.e(i4).a;
            ald aldVar = (this.a ? bldVar.b : bldVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, aldVar.a), aldVar.b), aldVar.a());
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
        cld cldVar = this.w;
        cld cldVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            cldVar2.a = 0;
            cldVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            cldVar2.a = 0;
            cldVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        cldVar2.a = size;
        cldVar.a = -size;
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
            gld.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        gld gldVar = this.x;
        int childCount = gldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            bld bldVar = gldVar.e(i2).a;
            float f2 = (this.a ? bldVar.b : bldVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(ukd[] ukdVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < ukdVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (ukd ukdVar : ukdVarArr) {
                    z2 |= m(iArr, ukdVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[ukdVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = ukdVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, ukdVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= ukdVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    ukd ukdVar2 = ukdVarArr[i5];
                    ald aldVar = ukdVar2.a;
                    if (aldVar.a >= aldVar.b) {
                        ukdVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final ukd[] q(ArrayList arrayList) {
        s4e s4eVar = new s4e(this, (ukd[]) arrayList.toArray(new ukd[0]));
        int length = ((ukd[][]) s4eVar.d).length;
        for (int i = 0; i < length; i++) {
            s4eVar.y(i);
        }
        return (ukd[]) s4eVar.c;
    }
}
