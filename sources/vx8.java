// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vx8 implements fra, bb1 {
    public final String a;
    public final i45 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final mf6 i;
    public final mf6 j;
    public final mf6 k;

    /* JADX WARN: Multi-variable type inference failed */
    public vx8(String str, i45 i45Var, int i) {
        this.a = str;
        this.b = i45Var;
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
        this.h = z94.a;
        this.i = ngf.a(new a15(this) { // from class: tx8
            public final /* synthetic */ vx8 b;

            {
                this.b = this;
            }

            @Override // a15
            public final Object invoke() {
                byte b2 = b;
                vx8 vx8Var = this.b;
                switch (b2) {
                    case 0:
                        return vx8Var.b.a();
                    default:
                        fra[] fraVarArr = (fra[]) vx8Var.j.getValue();
                        fraVarArr.getClass();
                        int hashCode = (vx8Var.a().hashCode() * 31) + Arrays.hashCode(fraVarArr);
                        int f = vx8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vx8Var.i(vx8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vx8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    fnf e = vx8Var.i(vx8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = ngf.a(new ux8(this));
        final byte b2 = 1;
        this.k = ngf.a(new a15(this) { // from class: tx8
            public final /* synthetic */ vx8 b;

            {
                this.b = this;
            }

            @Override // a15
            public final Object invoke() {
                byte b22 = b2;
                vx8 vx8Var = this.b;
                switch (b22) {
                    case 0:
                        return vx8Var.b.a();
                    default:
                        fra[] fraVarArr = (fra[]) vx8Var.j.getValue();
                        fraVarArr.getClass();
                        int hashCode = (vx8Var.a().hashCode() * 31) + Arrays.hashCode(fraVarArr);
                        int f = vx8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vx8Var.i(vx8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vx8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    fnf e = vx8Var.i(vx8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // fra
    public final String a() {
        return this.a;
    }

    @Override // bb1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // fra
    public final boolean c() {
        return false;
    }

    @Override // fra
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // fra
    public final fnf e() {
        return txb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof vx8) {
            fra fraVar = (fra) obj;
            if (this.a.equals(fraVar.a()) && Arrays.equals((fra[]) this.j.getValue(), (fra[]) ((vx8) obj).j.getValue())) {
                int f = fraVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (q46.a(i(i).a(), fraVar.i(i).a()) && q46.a(i(i).e(), fraVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fra
    public final int f() {
        return this.c;
    }

    @Override // fra
    public final String g(int i) {
        return this.e[i];
    }

    @Override // fra
    public final List getAnnotations() {
        return y94.a;
    }

    @Override // fra
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? y94.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // fra
    public final fra i(int i) {
        return ((ia6[]) this.i.getValue())[i].d();
    }

    @Override // fra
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
        return jq2.f(amf.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
