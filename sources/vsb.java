// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vsb {
    public final boolean a;
    public cn9 d;
    public cn9 f;
    public cn9 h;
    public int[] j;
    public int[] l;
    public tsb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ ftb x;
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
    public final btb v = new btb(0);
    public final btb w = new btb(-100000);

    public vsb(ftb ftbVar, boolean z) {
        this.x = ftbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, zsb zsbVar, btb btbVar, boolean z) {
        if (zsbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((tsb) obj).a.equals(zsbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new tsb(zsbVar, btbVar));
        }
    }

    public static boolean m(int[] iArr, tsb tsbVar) {
        if (!tsbVar.c) {
            return false;
        }
        zsb zsbVar = tsbVar.a;
        int i = zsbVar.a;
        int i2 = zsbVar.b;
        int i3 = iArr[i] + tsbVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(cn9 cn9Var, boolean z) {
        for (btb btbVar : (btb[]) ((Object[]) cn9Var.d)) {
            btbVar.a = TLObject.FLAG_31;
        }
        wsb[] wsbVarArr = (wsb[]) ((Object[]) f().d);
        for (int i = 0; i < wsbVarArr.length; i++) {
            int d = wsbVarArr[i].d(z);
            btb btbVar2 = (btb) ((Object[]) cn9Var.d)[((int[]) cn9Var.b)[i]];
            int i2 = btbVar2.a;
            if (!z) {
                d = -d;
            }
            btbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        ftb ftbVar = this.x;
        int childCount = ftbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ysb e = ftbVar.e(i);
            atb atbVar = e.a;
            boolean z2 = this.a;
            zsb zsbVar = (z2 ? atbVar.b : atbVar.a).b;
            int i2 = z ? zsbVar.a : zsbVar.b;
            iArr[i2] = Math.max(iArr[i2], ftbVar.g(e, z2, z));
        }
    }

    public final cn9 c(boolean z) {
        zsb zsbVar;
        usb usbVar = new usb(zsb.class, btb.class);
        ctb[] ctbVarArr = (ctb[]) ((Object[]) f().c);
        int length = ctbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                zsbVar = ctbVarArr[i].b;
            } else {
                zsb zsbVar2 = ctbVarArr[i].b;
                zsbVar = new zsb(zsbVar2.b, zsbVar2.a);
            }
            btb btbVar = new btb();
            btbVar.a = TLObject.FLAG_31;
            usbVar.add(Pair.create(zsbVar, btbVar));
        }
        return usbVar.h();
    }

    public final tsb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            cn9 cn9Var = this.f;
            if (cn9Var == null) {
                cn9Var = c(true);
                this.f = cn9Var;
            }
            if (!this.g) {
                a(cn9Var, true);
                this.g = true;
            }
            cn9 cn9Var2 = this.f;
            int i = 0;
            while (true) {
                zsb[] zsbVarArr = (zsb[]) ((Object[]) cn9Var2.c);
                if (i >= zsbVarArr.length) {
                    break;
                }
                j(arrayList, zsbVarArr[i], ((btb[]) ((Object[]) cn9Var2.d))[i], false);
                i++;
            }
            cn9 cn9Var3 = this.h;
            if (cn9Var3 == null) {
                cn9Var3 = c(false);
                this.h = cn9Var3;
            }
            if (!this.i) {
                a(cn9Var3, false);
                this.i = true;
            }
            cn9 cn9Var4 = this.h;
            int i2 = 0;
            while (true) {
                zsb[] zsbVarArr2 = (zsb[]) ((Object[]) cn9Var4.c);
                if (i2 >= zsbVarArr2.length) {
                    break;
                }
                j(arrayList2, zsbVarArr2[i2], ((btb[]) ((Object[]) cn9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new zsb(i3, i4), new btb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new zsb(0, e), this.v, false);
            j(arrayList2, new zsb(e, 0), this.w, false);
            tsb[] q = q(arrayList);
            tsb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(tsb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (tsb[]) objArr;
        }
        if (!this.o) {
            cn9 cn9Var5 = this.f;
            if (cn9Var5 == null) {
                cn9Var5 = c(true);
                this.f = cn9Var5;
            }
            if (!this.g) {
                a(cn9Var5, true);
                this.g = true;
            }
            cn9 cn9Var6 = this.h;
            if (cn9Var6 == null) {
                cn9Var6 = c(false);
                this.h = cn9Var6;
            }
            if (!this.i) {
                a(cn9Var6, false);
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
        ftb.h("Table grid count out of bounds");
        throw null;
    }

    public final cn9 f() {
        ctb ctbVar;
        int i;
        Object ssbVar;
        cn9 cn9Var = this.d;
        boolean z = this.a;
        ftb ftbVar = this.x;
        if (cn9Var == null) {
            usb usbVar = new usb(ctb.class, wsb.class);
            int childCount = ftbVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                atb atbVar = ftbVar.e(i2).a;
                ctb ctbVar2 = z ? atbVar.b : atbVar.a;
                ctb ctbVar3 = ctb.e;
                switch (ctbVar2.a(z).a) {
                    case 3:
                        ssbVar = new ssb();
                        break;
                    default:
                        ssbVar = new wsb();
                        break;
                }
                usbVar.add(Pair.create(ctbVar2, ssbVar));
            }
            cn9Var = usbVar.h();
            this.d = cn9Var;
        }
        if (!this.e) {
            for (wsb wsbVar : (wsb[]) ((Object[]) cn9Var.d)) {
                wsbVar.c();
            }
            int childCount2 = ftbVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                ysb e = ftbVar.e(i3);
                atb atbVar2 = e.a;
                if (z) {
                    ctbVar = atbVar2.b;
                    i = e.k;
                } else {
                    ctbVar = atbVar2.a;
                    i = e.l;
                }
                int f = ftbVar.f(e, z, false) + ftbVar.f(e, z, true) + i;
                float f2 = ctbVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                cn9 cn9Var2 = this.d;
                wsb wsbVar2 = (wsb) ((Object[]) cn9Var2.d)[((int[]) cn9Var2.b)[i3]];
                wsbVar2.c &= (ctbVar.c == ftb.U && f2 == 0.0f) ? 0 : 2;
                int a = ctbVar.a(z).a(e, i4);
                wsbVar2.b(a, i4 - a);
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
            ftb ftbVar = this.x;
            if (!z2) {
                int childCount = ftbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    atb atbVar = ftbVar.e(i).a;
                    if ((z3 ? atbVar.b : atbVar.a).d != 0.0f) {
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
                    iArr2 = new int[ftbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (ftbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = ftbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        atb atbVar2 = ftbVar.e(i2).a;
                        f += (z3 ? atbVar2.b : atbVar2.a).d;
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
        ftb ftbVar = this.x;
        int childCount = ftbVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            atb atbVar = ftbVar.e(i4).a;
            zsb zsbVar = (this.a ? atbVar.b : atbVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, zsbVar.a), zsbVar.b), zsbVar.a());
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
        btb btbVar = this.w;
        btb btbVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            btbVar2.a = 0;
            btbVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            btbVar2.a = 0;
            btbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        btbVar2.a = size;
        btbVar.a = -size;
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
            ftb.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        ftb ftbVar = this.x;
        int childCount = ftbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            atb atbVar = ftbVar.e(i2).a;
            float f2 = (this.a ? atbVar.b : atbVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(tsb[] tsbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < tsbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (tsb tsbVar : tsbVarArr) {
                    z2 |= m(iArr, tsbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[tsbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = tsbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, tsbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= tsbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    tsb tsbVar2 = tsbVarArr[i5];
                    zsb zsbVar = tsbVar2.a;
                    if (zsbVar.a >= zsbVar.b) {
                        tsbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final tsb[] q(ArrayList arrayList) {
        lcc lccVar = new lcc(this, (tsb[]) arrayList.toArray(new tsb[0]));
        int length = ((tsb[][]) lccVar.d).length;
        for (int i = 0; i < length; i++) {
            lccVar.w(i);
        }
        return (tsb[]) lccVar.c;
    }
}
