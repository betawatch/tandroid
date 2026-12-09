// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vo8 implements oga, h91 {
    public final String a;
    public final my4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final a86 i;
    public final a86 j;
    public final a86 k;

    /* JADX WARN: Multi-variable type inference failed */
    public vo8(String str, my4 my4Var, int i) {
        this.a = str;
        this.b = my4Var;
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
        this.h = k54.a;
        this.i = n1f.a(new dv4(this) { // from class: to8
            public final /* synthetic */ vo8 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke() {
                byte b2 = b;
                vo8 vo8Var = this.b;
                switch (b2) {
                    case 0:
                        return vo8Var.b.a();
                    default:
                        oga[] ogaVarArr = (oga[]) vo8Var.j.getValue();
                        ogaVarArr.getClass();
                        int hashCode = (vo8Var.a().hashCode() * 31) + Arrays.hashCode(ogaVarArr);
                        int f = vo8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vo8Var.i(vo8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vo8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    b8f e = vo8Var.i(vo8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = n1f.a(new uo8(this));
        final byte b2 = 1;
        this.k = n1f.a(new dv4(this) { // from class: to8
            public final /* synthetic */ vo8 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke() {
                byte b22 = b2;
                vo8 vo8Var = this.b;
                switch (b22) {
                    case 0:
                        return vo8Var.b.a();
                    default:
                        oga[] ogaVarArr = (oga[]) vo8Var.j.getValue();
                        ogaVarArr.getClass();
                        int hashCode = (vo8Var.a().hashCode() * 31) + Arrays.hashCode(ogaVarArr);
                        int f = vo8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = vo8Var.i(vo8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = vo8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    b8f e = vo8Var.i(vo8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // oga
    public final String a() {
        return this.a;
    }

    @Override // h91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // oga
    public final boolean c() {
        return false;
    }

    @Override // oga
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // oga
    public final b8f e() {
        return hmb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof vo8) {
            oga ogaVar = (oga) obj;
            if (this.a.equals(ogaVar.a()) && Arrays.equals((oga[]) this.j.getValue(), (oga[]) ((vo8) obj).j.getValue())) {
                int f = ogaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (hx5.a(i(i).a(), ogaVar.i(i).a()) && hx5.a(i(i).e(), ogaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // oga
    public final int f() {
        return this.c;
    }

    @Override // oga
    public final String g(int i) {
        return this.e[i];
    }

    @Override // oga
    public final List getAnnotations() {
        return j54.a;
    }

    @Override // oga
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? j54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // oga
    public final oga i(int i) {
        return ((x26[]) this.i.getValue())[i].d();
    }

    @Override // oga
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
        return sn2.f(s6f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
