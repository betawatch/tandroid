// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wi8 implements bba, y71 {
    public final String a;
    public final hv4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final j36 i;
    public final j36 j;
    public final j36 k;

    /* JADX WARN: Multi-variable type inference failed */
    public wi8(String str, hv4 hv4Var, int i) {
        this.a = str;
        this.b = hv4Var;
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
        this.h = h34.a;
        this.i = rue.a(new ps4(this) { // from class: ui8
            public final /* synthetic */ wi8 b;

            {
                this.b = this;
            }

            @Override // ps4
            public final Object invoke() {
                byte b2 = b;
                wi8 wi8Var = this.b;
                switch (b2) {
                    case 0:
                        return wi8Var.b.a();
                    default:
                        bba[] bbaVarArr = (bba[]) wi8Var.j.getValue();
                        bbaVarArr.getClass();
                        int hashCode = (wi8Var.a().hashCode() * 31) + Arrays.hashCode(bbaVarArr);
                        int f = wi8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = wi8Var.i(wi8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = wi8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    m1f e = wi8Var.i(wi8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = rue.a(new vi8(this));
        final byte b2 = 1;
        this.k = rue.a(new ps4(this) { // from class: ui8
            public final /* synthetic */ wi8 b;

            {
                this.b = this;
            }

            @Override // ps4
            public final Object invoke() {
                byte b22 = b2;
                wi8 wi8Var = this.b;
                switch (b22) {
                    case 0:
                        return wi8Var.b.a();
                    default:
                        bba[] bbaVarArr = (bba[]) wi8Var.j.getValue();
                        bbaVarArr.getClass();
                        int hashCode = (wi8Var.a().hashCode() * 31) + Arrays.hashCode(bbaVarArr);
                        int f = wi8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = wi8Var.i(wi8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = wi8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    m1f e = wi8Var.i(wi8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // bba
    public final String a() {
        return this.a;
    }

    @Override // y71
    public final Set b() {
        return this.h.keySet();
    }

    @Override // bba
    public final boolean c() {
        return false;
    }

    @Override // bba
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // bba
    public final m1f e() {
        return kgb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof wi8) {
            bba bbaVar = (bba) obj;
            if (this.a.equals(bbaVar.a()) && Arrays.equals((bba[]) this.j.getValue(), (bba[]) ((wi8) obj).j.getValue())) {
                int f = bbaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (us5.a(i(i).a(), bbaVar.i(i).a()) && us5.a(i(i).e(), bbaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bba
    public final int f() {
        return this.c;
    }

    @Override // bba
    public final String g(int i) {
        return this.e[i];
    }

    @Override // bba
    public final List getAnnotations() {
        return g34.a;
    }

    @Override // bba
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? g34.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // bba
    public final bba i(int i) {
        return ((iy5[]) this.i.getValue())[i].d();
    }

    @Override // bba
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
        return bm2.f(zze.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
