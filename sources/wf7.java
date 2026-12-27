// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wf7 extends rv2 {
    public static final x57 s;
    public final kj0[] k;
    public final ArrayList l;
    public final nud[] m;
    public final ArrayList n;
    public final yn2 o;
    public int p;
    public long[][] q;
    public ep2 r;

    static {
        k57 k57Var = new k57();
        k57Var.b = "MergingMediaSource";
        s = k57Var.a();
    }

    public wf7(kj0... kj0VarArr) {
        yn2 yn2Var = new yn2((byte) 18);
        this.k = kj0VarArr;
        this.o = yn2Var;
        this.n = new ArrayList(Arrays.asList(kj0VarArr));
        this.p = -1;
        this.l = new ArrayList(kj0VarArr.length);
        for (int i = 0; i < kj0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new nud[kj0VarArr.length];
        this.q = new long[0][];
        l4g.b(8, "expectedKeys");
        l4g.b(2, "expectedValuesPerKey");
        vt2 c = vt2.c(8);
        hw7 hw7Var = new hw7();
        l4g.b(2, "expectedValuesPerKey");
        new iw7(c).h = hw7Var;
    }

    @Override // kj0
    public final boolean a(x57 x57Var) {
        kj0[] kj0VarArr = this.k;
        return kj0VarArr.length > 0 && kj0VarArr[0].a(x57Var);
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        kj0[] kj0VarArr = this.k;
        int length = kj0VarArr.length;
        o67[] o67VarArr = new o67[length];
        nud[] nudVarArr = this.m;
        int b = nudVarArr[0].b(jc7Var.a);
        for (int i = 0; i < length; i++) {
            jc7 a = jc7Var.a(nudVarArr[i].l(b));
            o67VarArr[i] = kj0VarArr[i].c(a, s63Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new vf7(a, o67VarArr[i]));
        }
        return new uf7(this.o, this.q[b], o67VarArr);
    }

    @Override // kj0
    public final x57 i() {
        kj0[] kj0VarArr = this.k;
        return kj0VarArr.length > 0 ? kj0VarArr[0].i() : s;
    }

    @Override // rv2, kj0
    public final void k() {
        ep2 ep2Var = this.r;
        if (ep2Var != null) {
            throw ep2Var;
        }
        super.k();
    }

    @Override // kj0
    public final void m(k5e k5eVar) {
        this.j = ufe.r(null);
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i >= kj0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), kj0VarArr[i]);
            i++;
        }
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        uf7 uf7Var = (uf7) o67Var;
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i >= kj0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = uf7Var.b;
            o67[] o67VarArr = uf7Var.a;
            o67 o67Var2 = zArr[i] ? ((dud) o67VarArr[i]).a : o67VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((vf7) list.get(i2)).b.equals(o67Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            kj0VarArr[i].o(uf7Var.b[i] ? ((dud) o67VarArr[i]).a : o67VarArr[i]);
            i++;
        }
    }

    @Override // rv2, kj0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // kj0
    public final void t(x57 x57Var) {
        this.k[0].t(x57Var);
    }

    @Override // rv2
    public final jc7 u(Integer num, jc7 jc7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((vf7) list.get(i)).a.equals(jc7Var)) {
                return ((vf7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // rv2
    public final void x(Integer num, kj0 kj0Var, nud nudVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = nudVar.h();
                this.p = i;
            } else {
                int h = nudVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new ep2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            nud[] nudVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, nudVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(kj0Var);
            nudVarArr[num.intValue()] = nudVar;
            if (arrayList.isEmpty()) {
                n(nudVarArr[0]);
            }
        }
    }
}
