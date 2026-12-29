// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yq8 implements oia, r91 {
    public final String a;
    public final d05 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final g96 i;
    public final g96 j;
    public final g96 k;

    /* JADX WARN: Multi-variable type inference failed */
    public yq8(String str, d05 d05Var, int i) {
        this.a = str;
        this.b = d05Var;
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
        this.h = e64.a;
        this.i = huh.a(new vw4(this) { // from class: wq8
            public final /* synthetic */ yq8 b;

            {
                this.b = this;
            }

            @Override // vw4
            public final Object invoke() {
                byte b2 = b;
                yq8 yq8Var = this.b;
                switch (b2) {
                    case 0:
                        return yq8Var.b.a();
                    default:
                        oia[] oiaVarArr = (oia[]) yq8Var.j.getValue();
                        oiaVarArr.getClass();
                        int hashCode = (yq8Var.a().hashCode() * 31) + Arrays.hashCode(oiaVarArr);
                        int f = yq8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = yq8Var.i(yq8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = yq8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    y0i e = yq8Var.i(yq8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = huh.a(new xq8(this));
        final byte b2 = 1;
        this.k = huh.a(new vw4(this) { // from class: wq8
            public final /* synthetic */ yq8 b;

            {
                this.b = this;
            }

            @Override // vw4
            public final Object invoke() {
                byte b22 = b2;
                yq8 yq8Var = this.b;
                switch (b22) {
                    case 0:
                        return yq8Var.b.a();
                    default:
                        oia[] oiaVarArr = (oia[]) yq8Var.j.getValue();
                        oiaVarArr.getClass();
                        int hashCode = (yq8Var.a().hashCode() * 31) + Arrays.hashCode(oiaVarArr);
                        int f = yq8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = yq8Var.i(yq8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = yq8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    y0i e = yq8Var.i(yq8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // oia
    public final String a() {
        return this.a;
    }

    @Override // r91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // oia
    public final boolean c() {
        return false;
    }

    @Override // oia
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // oia
    public final y0i e() {
        return ynb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof yq8) {
            oia oiaVar = (oia) obj;
            if (this.a.equals(oiaVar.a()) && Arrays.equals((oia[]) this.j.getValue(), (oia[]) ((yq8) obj).j.getValue())) {
                int f = oiaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (vy5.a(i(i).a(), oiaVar.i(i).a()) && vy5.a(i(i).e(), oiaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // oia
    public final int f() {
        return this.c;
    }

    @Override // oia
    public final String g(int i) {
        return this.e[i];
    }

    @Override // oia
    public final List getAnnotations() {
        return d64.a;
    }

    @Override // oia
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? d64.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // oia
    public final oia i(int i) {
        return ((e46[]) this.i.getValue())[i].d();
    }

    @Override // oia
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
        return nn2.f(qzh.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
