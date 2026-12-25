// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vw8 implements fqa, za1 {
    public final String a;
    public final g45 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final jf6 i;
    public final jf6 j;
    public final jf6 k;

    /* JADX WARN: Multi-variable type inference failed */
    public vw8(String str, g45 g45Var, int i) {
        this.a = str;
        this.b = g45Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = x94.a;
        this.i = hff.a(new y05(this) { // from class: tw8
            public final /* synthetic */ vw8 b;

            {
                this.b = this;
            }

            @Override // y05
            public final Object invoke() {
                byte b2 = b;
                vw8 vw8Var = this.b;
                switch (b2) {
                    case 0:
                        return vw8Var.b.a();
                    default:
                        fqa[] fqaVarArr = (fqa[]) vw8Var.j.getValue();
                        fqaVarArr.getClass();
                        int hashCode = (vw8Var.a().hashCode() * 31) + Arrays.hashCode(fqaVarArr);
                        int f = vw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vw8Var.i(vw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    xlf e = vw8Var.i(vw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = hff.a(new uw8(this));
        final byte b2 = 1;
        this.k = hff.a(new y05(this) { // from class: tw8
            public final /* synthetic */ vw8 b;

            {
                this.b = this;
            }

            @Override // y05
            public final Object invoke() {
                byte b22 = b2;
                vw8 vw8Var = this.b;
                switch (b22) {
                    case 0:
                        return vw8Var.b.a();
                    default:
                        fqa[] fqaVarArr = (fqa[]) vw8Var.j.getValue();
                        fqaVarArr.getClass();
                        int hashCode = (vw8Var.a().hashCode() * 31) + Arrays.hashCode(fqaVarArr);
                        int f = vw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vw8Var.i(vw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    xlf e = vw8Var.i(vw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // fqa
    public final String a() {
        return this.a;
    }

    @Override // za1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // fqa
    public final boolean c() {
        return false;
    }

    @Override // fqa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // fqa
    public final xlf e() {
        return vwb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof vw8) {
            fqa fqaVar = (fqa) obj;
            if (this.a.equals(fqaVar.a()) && Arrays.equals((fqa[]) this.j.getValue(), (fqa[]) ((vw8) obj).j.getValue())) {
                int f = fqaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (n46.a(i(i).a(), fqaVar.i(i).a()) && n46.a(i(i).e(), fqaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fqa
    public final int f() {
        return this.c;
    }

    @Override // fqa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // fqa
    public final List getAnnotations() {
        return w94.a;
    }

    @Override // fqa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? w94.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // fqa
    public final fqa i(int i) {
        return ((fa6[]) this.i.getValue())[i].d();
    }

    @Override // fqa
    public final boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = hashMap;
        }
    }

    public final String toString() {
        return hq2.f(skf.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
