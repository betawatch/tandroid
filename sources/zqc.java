// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zqc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public yvc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public yvc G;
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
    public pq2 l;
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

    public zqc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static zqc A(int i, CharSequence charSequence) {
        zqc zqcVar = new zqc(35);
        zqcVar.d = i;
        zqcVar.m = charSequence;
        return zqcVar;
    }

    public static zqc B(String str, CharSequence charSequence, int i) {
        zqc zqcVar = new zqc(41);
        zqcVar.d = i;
        zqcVar.m = charSequence;
        zqcVar.p = str;
        return zqcVar;
    }

    public static zqc C(int i, int i2, String str, String str2) {
        zqc zqcVar = new zqc(43);
        zqcVar.d = i;
        zqcVar.k = i2;
        zqcVar.m = str;
        zqcVar.n = str2;
        return zqcVar;
    }

    public static zqc D(int i, CharSequence charSequence) {
        zqc zqcVar = new zqc(7);
        zqcVar.d = i;
        zqcVar.m = charSequence;
        return zqcVar;
    }

    public static zqc E(CharSequence charSequence) {
        zqc zqcVar = new zqc(7);
        zqcVar.m = charSequence;
        return zqcVar;
    }

    public static zqc F(int i) {
        zqc zqcVar = new zqc(28);
        zqcVar.A = i;
        return zqcVar;
    }

    public static zqc G(int i, int i2) {
        zqc zqcVar = new zqc(28);
        zqcVar.d = i;
        zqcVar.A = i2;
        return zqcVar;
    }

    public static zqc H(int i, String str) {
        zqc zqcVar = new zqc(39);
        zqcVar.d = i;
        zqcVar.m = str;
        zqcVar.A = 1;
        return zqcVar;
    }

    public static yqc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (yqc) longSparseArray.get(i);
    }

    public static zqc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        yqc yqcVar = (yqc) M.get(cls);
        if (yqcVar != null) {
            return new zqc(yqcVar.a);
        }
        nhc.h(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static zqc b(String str) {
        zqc zqcVar = new zqc(1);
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc c(int i, int i2, String str) {
        zqc zqcVar = new zqc(3);
        zqcVar.d = i;
        zqcVar.k = i2;
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc d(int i, int i2, String str, String str2) {
        zqc zqcVar = new zqc(3);
        zqcVar.d = i;
        zqcVar.k = i2;
        zqcVar.m = str;
        zqcVar.o = str2;
        return zqcVar;
    }

    public static zqc e(int i, String str) {
        zqc zqcVar = new zqc(3);
        zqcVar.d = i;
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc f(String str, CharSequence charSequence, int i) {
        zqc zqcVar = new zqc(3);
        zqcVar.d = i;
        zqcVar.m = str;
        zqcVar.o = charSequence;
        return zqcVar;
    }

    public static zqc g(CharSequence charSequence) {
        zqc zqcVar = new zqc(7);
        zqcVar.m = charSequence;
        zqcVar.r = true;
        return zqcVar;
    }

    public static zqc h(int i, int i2, ajb ajbVar) {
        zqc zqcVar = new zqc(i + 18);
        zqcVar.A = i2;
        zqcVar.H = ajbVar;
        return zqcVar;
    }

    public static zqc i(int i, CharSequence charSequence) {
        zqc zqcVar = new zqc(4);
        zqcVar.d = i;
        zqcVar.m = charSequence;
        return zqcVar;
    }

    public static zqc j(int i, View view) {
        zqc zqcVar = new zqc(-1);
        zqcVar.d = i;
        zqcVar.c = view;
        zqcVar.A = -1;
        return zqcVar;
    }

    public static zqc k(View view) {
        zqc zqcVar = new zqc(-1);
        zqcVar.c = view;
        zqcVar.A = -1;
        return zqcVar;
    }

    public static zqc l(int i, View view) {
        zqc zqcVar = new zqc(-4);
        zqcVar.d = i;
        zqcVar.c = view;
        zqcVar.A = -1;
        return zqcVar;
    }

    public static zqc m(View view) {
        zqc zqcVar = new zqc(-4);
        zqcVar.c = view;
        zqcVar.A = -1;
        return zqcVar;
    }

    public static zqc n(View view, int i) {
        zqc zqcVar = new zqc(-4);
        zqcVar.c = view;
        zqcVar.A = i;
        return zqcVar;
    }

    public static zqc o(int i, String str, String str2) {
        zqc zqcVar = new zqc(40);
        zqcVar.d = i;
        zqcVar.m = str;
        zqcVar.p = str2;
        return zqcVar;
    }

    public static zqc p(int i) {
        zqc zqcVar = new zqc(34);
        zqcVar.A = i;
        return zqcVar;
    }

    public static zqc q(int i, int i2) {
        zqc zqcVar = new zqc(34);
        zqcVar.d = i;
        zqcVar.A = i2;
        return zqcVar;
    }

    public static zqc r(View view, boolean z) {
        zqc zqcVar = new zqc(-3);
        zqcVar.c = view;
        zqcVar.A = 0;
        zqcVar.z = z ? 1 : 0;
        return zqcVar;
    }

    public static zqc s(String str) {
        zqc zqcVar = new zqc(31);
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc t(String str, String str2, View.OnClickListener onClickListener) {
        zqc zqcVar = new zqc(31);
        zqcVar.m = str;
        zqcVar.n = str2;
        zqcVar.E = onClickListener;
        return zqcVar;
    }

    public static zqc u(int i, String str) {
        zqc zqcVar = new zqc(0);
        zqcVar.d = i;
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc v(String str) {
        zqc zqcVar = new zqc(0);
        zqcVar.m = str;
        return zqcVar;
    }

    public static zqc w(ol1 ol1Var) {
        zqc zqcVar = new zqc(24);
        zqcVar.H = ol1Var;
        return zqcVar;
    }

    public static zqc x(TLObject tLObject) {
        zqc zqcVar = new zqc(32);
        zqcVar.H = tLObject;
        return zqcVar;
    }

    public static zqc y(int i, CharSequence charSequence) {
        zqc zqcVar = new zqc(10);
        zqcVar.d = i;
        zqcVar.m = charSequence;
        return zqcVar;
    }

    public static zqc z(int i, String str, String str2) {
        zqc zqcVar = new zqc(44);
        zqcVar.d = i;
        zqcVar.m = str;
        zqcVar.o = str2;
        return zqcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        yqc yqcVar;
        return this.a >= 10000 && (hashMap = M) != null && (yqcVar = (yqc) hashMap.get(cls)) != null && yqcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(zqc zqcVar) {
        int i = this.a;
        if (i != zqcVar.a || this.d != zqcVar.d || this.g != zqcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != zqcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != zqcVar.H || !TextUtils.equals(this.m, zqcVar.m) || !TextUtils.equals(this.o, zqcVar.o) || this.k != zqcVar.k || this.r != zqcVar.r || this.s != zqcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, zqcVar.m);
    }

    public final boolean L(zqc zqcVar) {
        return this.d == zqcVar.d && this.i == zqcVar.i && this.y == zqcVar.y && this.k == zqcVar.k && this.j == zqcVar.j && this.t == zqcVar.t && this.s == zqcVar.s && this.u == zqcVar.u && this.r == zqcVar.r && this.c == zqcVar.c && TextUtils.equals(this.m, zqcVar.m) && TextUtils.equals(this.n, zqcVar.n) && TextUtils.equals(this.o, zqcVar.o) && this.c == zqcVar.c && this.A == zqcVar.A && Math.abs(this.B - zqcVar.B) < 0.01f && this.C == zqcVar.C && this.l == zqcVar.l && Objects.equals(this.H, zqcVar.H) && Objects.equals(this.I, zqcVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        yqc I;
        if (this == naVar) {
            return true;
        }
        if (zqc.class != naVar.getClass()) {
            return false;
        }
        zqc zqcVar = (zqc) naVar;
        int i = this.a;
        if (i == zqcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, zqcVar.m) && TextUtils.equals(this.n, zqcVar.n) : i == 28 ? this.A == zqcVar.A : (i == 35 || i == 37) ? this.d == zqcVar.d && TextUtils.equals(this.m, zqcVar.m) && this.e == zqcVar.e : (i < 10000 || (I = I(i)) == null) ? K(zqcVar) : I.c(this, zqcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        yqc I;
        if (this == obj) {
            return true;
        }
        if (obj == null || zqc.class != obj.getClass()) {
            return false;
        }
        zqc zqcVar = (zqc) obj;
        int i = this.a;
        if (i == zqcVar.a) {
            return (i == 36 || i == 35) ? this.d == zqcVar.d : i == 28 ? this.d == zqcVar.d : i == 31 ? TextUtils.equals(this.m, zqcVar.m) : (i < 10000 || (I = I(i)) == null) ? L(zqcVar) : I.e(this, zqcVar);
        }
        return false;
    }
}
