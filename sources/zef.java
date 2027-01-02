// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zef extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public xjf D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public xjf G;
    public Object H;
    public Object I;
    public boolean J;
    public View c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;
    public mm2 l;
    public CharSequence m;
    public CharSequence n;
    public CharSequence o;
    public CharSequence p;
    public String[] q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean x;
    public long y;
    public int z;

    public zef(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static zef A(int i, CharSequence charSequence) {
        zef zefVar = new zef(35);
        zefVar.d = i;
        zefVar.m = charSequence;
        return zefVar;
    }

    public static zef B(String str, CharSequence charSequence, int i) {
        zef zefVar = new zef(41);
        zefVar.d = i;
        zefVar.m = charSequence;
        zefVar.p = str;
        return zefVar;
    }

    public static zef C(int i, int i2, String str, String str2) {
        zef zefVar = new zef(43);
        zefVar.d = i;
        zefVar.k = i2;
        zefVar.m = str;
        zefVar.n = str2;
        return zefVar;
    }

    public static zef D(int i, CharSequence charSequence) {
        zef zefVar = new zef(7);
        zefVar.d = i;
        zefVar.m = charSequence;
        return zefVar;
    }

    public static zef E(CharSequence charSequence) {
        zef zefVar = new zef(7);
        zefVar.m = charSequence;
        return zefVar;
    }

    public static zef F(int i) {
        zef zefVar = new zef(28);
        zefVar.A = i;
        return zefVar;
    }

    public static zef G(int i, int i2) {
        zef zefVar = new zef(28);
        zefVar.d = i;
        zefVar.A = i2;
        return zefVar;
    }

    public static zef H(int i, String str) {
        zef zefVar = new zef(39);
        zefVar.d = i;
        zefVar.m = str;
        zefVar.A = 1;
        return zefVar;
    }

    public static yef I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (yef) longSparseArray.get(i);
    }

    public static zef M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        yef yefVar = (yef) M.get(cls);
        if (yefVar != null) {
            return new zef(yefVar.a);
        }
        o7f.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static zef b(String str) {
        zef zefVar = new zef(1);
        zefVar.m = str;
        return zefVar;
    }

    public static zef c(int i, int i2, String str) {
        zef zefVar = new zef(3);
        zefVar.d = i;
        zefVar.k = i2;
        zefVar.m = str;
        return zefVar;
    }

    public static zef d(int i, int i2, String str, String str2) {
        zef zefVar = new zef(3);
        zefVar.d = i;
        zefVar.k = i2;
        zefVar.m = str;
        zefVar.o = str2;
        return zefVar;
    }

    public static zef e(int i, String str) {
        zef zefVar = new zef(3);
        zefVar.d = i;
        zefVar.m = str;
        return zefVar;
    }

    public static zef f(String str, CharSequence charSequence, int i) {
        zef zefVar = new zef(3);
        zefVar.d = i;
        zefVar.m = str;
        zefVar.o = charSequence;
        return zefVar;
    }

    public static zef g(CharSequence charSequence) {
        zef zefVar = new zef(7);
        zefVar.m = charSequence;
        zefVar.r = true;
        return zefVar;
    }

    public static zef h(int i, int i2, hza hzaVar) {
        zef zefVar = new zef(i + 18);
        zefVar.A = i2;
        zefVar.H = hzaVar;
        return zefVar;
    }

    public static zef i(int i, CharSequence charSequence) {
        zef zefVar = new zef(4);
        zefVar.d = i;
        zefVar.m = charSequence;
        return zefVar;
    }

    public static zef j(int i, View view) {
        zef zefVar = new zef(-1);
        zefVar.d = i;
        zefVar.c = view;
        zefVar.A = -1;
        return zefVar;
    }

    public static zef k(View view) {
        zef zefVar = new zef(-1);
        zefVar.c = view;
        zefVar.A = -1;
        return zefVar;
    }

    public static zef l(int i, View view) {
        zef zefVar = new zef(-4);
        zefVar.d = i;
        zefVar.c = view;
        zefVar.A = -1;
        return zefVar;
    }

    public static zef m(View view) {
        zef zefVar = new zef(-4);
        zefVar.c = view;
        zefVar.A = -1;
        return zefVar;
    }

    public static zef n(View view, int i) {
        zef zefVar = new zef(-4);
        zefVar.c = view;
        zefVar.A = i;
        return zefVar;
    }

    public static zef o(int i, String str, String str2) {
        zef zefVar = new zef(40);
        zefVar.d = i;
        zefVar.m = str;
        zefVar.p = str2;
        return zefVar;
    }

    public static zef p(int i) {
        zef zefVar = new zef(34);
        zefVar.A = i;
        return zefVar;
    }

    public static zef q(int i, int i2) {
        zef zefVar = new zef(34);
        zefVar.d = i;
        zefVar.A = i2;
        return zefVar;
    }

    public static zef r(View view, boolean z) {
        zef zefVar = new zef(-3);
        zefVar.c = view;
        zefVar.A = 0;
        zefVar.z = z ? 1 : 0;
        return zefVar;
    }

    public static zef s(String str) {
        zef zefVar = new zef(31);
        zefVar.m = str;
        return zefVar;
    }

    public static zef t(String str, String str2, View.OnClickListener onClickListener) {
        zef zefVar = new zef(31);
        zefVar.m = str;
        zefVar.n = str2;
        zefVar.E = onClickListener;
        return zefVar;
    }

    public static zef u(int i, String str) {
        zef zefVar = new zef(0);
        zefVar.d = i;
        zefVar.m = str;
        return zefVar;
    }

    public static zef v(String str) {
        zef zefVar = new zef(0);
        zefVar.m = str;
        return zefVar;
    }

    public static zef w(xj1 xj1Var) {
        zef zefVar = new zef(24);
        zefVar.H = xj1Var;
        return zefVar;
    }

    public static zef x(TLObject tLObject) {
        zef zefVar = new zef(32);
        zefVar.H = tLObject;
        return zefVar;
    }

    public static zef y(int i, CharSequence charSequence) {
        zef zefVar = new zef(10);
        zefVar.d = i;
        zefVar.m = charSequence;
        return zefVar;
    }

    public static zef z(int i, String str, String str2) {
        zef zefVar = new zef(44);
        zefVar.d = i;
        zefVar.m = str;
        zefVar.o = str2;
        return zefVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        yef yefVar;
        return this.a >= 10000 && (hashMap = M) != null && (yefVar = (yef) hashMap.get(cls)) != null && yefVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(zef zefVar) {
        int i = this.a;
        if (i != zefVar.a || this.d != zefVar.d || this.g != zefVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != zefVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != zefVar.H || !TextUtils.equals(this.m, zefVar.m) || !TextUtils.equals(this.o, zefVar.o) || this.k != zefVar.k || this.r != zefVar.r || this.s != zefVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, zefVar.m);
    }

    public final boolean L(zef zefVar) {
        return this.d == zefVar.d && this.i == zefVar.i && this.y == zefVar.y && this.k == zefVar.k && this.j == zefVar.j && this.t == zefVar.t && this.s == zefVar.s && this.u == zefVar.u && this.r == zefVar.r && this.c == zefVar.c && TextUtils.equals(this.m, zefVar.m) && TextUtils.equals(this.n, zefVar.n) && TextUtils.equals(this.o, zefVar.o) && this.c == zefVar.c && this.A == zefVar.A && Math.abs(this.B - zefVar.B) < 0.01f && this.C == zefVar.C && this.l == zefVar.l && Objects.equals(this.H, zefVar.H) && Objects.equals(this.I, zefVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        yef I;
        if (this == naVar) {
            return true;
        }
        if (zef.class != naVar.getClass()) {
            return false;
        }
        zef zefVar = (zef) naVar;
        int i = this.a;
        if (i == zefVar.a) {
            return i == 31 ? TextUtils.equals(this.m, zefVar.m) && TextUtils.equals(this.n, zefVar.n) : i == 28 ? this.A == zefVar.A : (i == 35 || i == 37) ? this.d == zefVar.d && TextUtils.equals(this.m, zefVar.m) && this.e == zefVar.e : (i < 10000 || (I = I(i)) == null) ? K(zefVar) : I.c(this, zefVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        yef I;
        if (this == obj) {
            return true;
        }
        if (obj == null || zef.class != obj.getClass()) {
            return false;
        }
        zef zefVar = (zef) obj;
        int i = this.a;
        if (i == zefVar.a) {
            return (i == 36 || i == 35) ? this.d == zefVar.d : i == 28 ? this.d == zefVar.d : i == 31 ? TextUtils.equals(this.m, zefVar.m) : (i < 10000 || (I = I(i)) == null) ? L(zefVar) : I.e(this, zefVar);
        }
        return false;
    }
}
