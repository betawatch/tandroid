// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zl8 implements aea, v81 {
    public final String a;
    public final sx4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final d66 i;
    public final d66 j;
    public final d66 k;

    /* JADX WARN: Multi-variable type inference failed */
    public zl8(String str, sx4 sx4Var, int i) {
        this.a = str;
        this.b = sx4Var;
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
        this.h = b54.a;
        this.i = vye.a(new ju4(this) { // from class: xl8
            public final /* synthetic */ zl8 b;

            {
                this.b = this;
            }

            @Override // ju4
            public final Object invoke() {
                byte b2 = b;
                zl8 zl8Var = this.b;
                switch (b2) {
                    case 0:
                        return zl8Var.b.a();
                    default:
                        aea[] aeaVarArr = (aea[]) zl8Var.j.getValue();
                        aeaVarArr.getClass();
                        int hashCode = (zl8Var.a().hashCode() * 31) + Arrays.hashCode(aeaVarArr);
                        int f = zl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = zl8Var.i(zl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = zl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    h5f e = zl8Var.i(zl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = vye.a(new yl8(this));
        final byte b2 = 1;
        this.k = vye.a(new ju4(this) { // from class: xl8
            public final /* synthetic */ zl8 b;

            {
                this.b = this;
            }

            @Override // ju4
            public final Object invoke() {
                byte b22 = b2;
                zl8 zl8Var = this.b;
                switch (b22) {
                    case 0:
                        return zl8Var.b.a();
                    default:
                        aea[] aeaVarArr = (aea[]) zl8Var.j.getValue();
                        aeaVarArr.getClass();
                        int hashCode = (zl8Var.a().hashCode() * 31) + Arrays.hashCode(aeaVarArr);
                        int f = zl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = zl8Var.i(zl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = zl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    h5f e = zl8Var.i(zl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // aea
    public final String a() {
        return this.a;
    }

    @Override // v81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // aea
    public final boolean c() {
        return false;
    }

    @Override // aea
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // aea
    public final h5f e() {
        return pjb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof zl8) {
            aea aeaVar = (aea) obj;
            if (this.a.equals(aeaVar.a()) && Arrays.equals((aea[]) this.j.getValue(), (aea[]) ((zl8) obj).j.getValue())) {
                int f = aeaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (ov5.a(i(i).a(), aeaVar.i(i).a()) && ov5.a(i(i).e(), aeaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // aea
    public final int f() {
        return this.c;
    }

    @Override // aea
    public final String g(int i) {
        return this.e[i];
    }

    @Override // aea
    public final List getAnnotations() {
        return a54.a;
    }

    @Override // aea
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? a54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // aea
    public final aea i(int i) {
        return ((c16[]) this.i.getValue())[i].d();
    }

    @Override // aea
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
        return jn2.f(v3f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
