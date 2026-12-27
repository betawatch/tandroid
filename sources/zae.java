// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zae extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public ege D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public ege G;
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
    public jr2 l;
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

    public zae(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static zae A(int i, CharSequence charSequence) {
        zae zaeVar = new zae(35);
        zaeVar.d = i;
        zaeVar.m = charSequence;
        return zaeVar;
    }

    public static zae B(String str, CharSequence charSequence, int i) {
        zae zaeVar = new zae(41);
        zaeVar.d = i;
        zaeVar.m = charSequence;
        zaeVar.p = str;
        return zaeVar;
    }

    public static zae C(int i, int i2, String str, String str2) {
        zae zaeVar = new zae(43);
        zaeVar.d = i;
        zaeVar.k = i2;
        zaeVar.m = str;
        zaeVar.n = str2;
        return zaeVar;
    }

    public static zae D(int i, CharSequence charSequence) {
        zae zaeVar = new zae(7);
        zaeVar.d = i;
        zaeVar.m = charSequence;
        return zaeVar;
    }

    public static zae E(CharSequence charSequence) {
        zae zaeVar = new zae(7);
        zaeVar.m = charSequence;
        return zaeVar;
    }

    public static zae F(int i) {
        zae zaeVar = new zae(28);
        zaeVar.A = i;
        return zaeVar;
    }

    public static zae G(int i, int i2) {
        zae zaeVar = new zae(28);
        zaeVar.d = i;
        zaeVar.A = i2;
        return zaeVar;
    }

    public static zae H(int i, String str) {
        zae zaeVar = new zae(39);
        zaeVar.d = i;
        zaeVar.m = str;
        zaeVar.A = 1;
        return zaeVar;
    }

    public static yae I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (yae) longSparseArray.get(i);
    }

    public static zae M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        yae yaeVar = (yae) M.get(cls);
        if (yaeVar != null) {
            return new zae(yaeVar.a);
        }
        mvd.g(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static zae b(String str) {
        zae zaeVar = new zae(1);
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae c(int i, int i2, String str) {
        zae zaeVar = new zae(3);
        zaeVar.d = i;
        zaeVar.k = i2;
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae d(int i, int i2, String str, String str2) {
        zae zaeVar = new zae(3);
        zaeVar.d = i;
        zaeVar.k = i2;
        zaeVar.m = str;
        zaeVar.o = str2;
        return zaeVar;
    }

    public static zae e(int i, String str) {
        zae zaeVar = new zae(3);
        zaeVar.d = i;
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae f(String str, CharSequence charSequence, int i) {
        zae zaeVar = new zae(3);
        zaeVar.d = i;
        zaeVar.m = str;
        zaeVar.o = charSequence;
        return zaeVar;
    }

    public static zae g(CharSequence charSequence) {
        zae zaeVar = new zae(7);
        zaeVar.m = charSequence;
        zaeVar.r = true;
        return zaeVar;
    }

    public static zae h(int i, int i2, sjb sjbVar) {
        zae zaeVar = new zae(i + 18);
        zaeVar.A = i2;
        zaeVar.H = sjbVar;
        return zaeVar;
    }

    public static zae i(int i, CharSequence charSequence) {
        zae zaeVar = new zae(4);
        zaeVar.d = i;
        zaeVar.m = charSequence;
        return zaeVar;
    }

    public static zae j(int i, View view) {
        zae zaeVar = new zae(-1);
        zaeVar.d = i;
        zaeVar.c = view;
        zaeVar.A = -1;
        return zaeVar;
    }

    public static zae k(View view) {
        zae zaeVar = new zae(-1);
        zaeVar.c = view;
        zaeVar.A = -1;
        return zaeVar;
    }

    public static zae l(int i, View view) {
        zae zaeVar = new zae(-4);
        zaeVar.d = i;
        zaeVar.c = view;
        zaeVar.A = -1;
        return zaeVar;
    }

    public static zae m(View view) {
        zae zaeVar = new zae(-4);
        zaeVar.c = view;
        zaeVar.A = -1;
        return zaeVar;
    }

    public static zae n(View view, int i) {
        zae zaeVar = new zae(-4);
        zaeVar.c = view;
        zaeVar.A = i;
        return zaeVar;
    }

    public static zae o(int i, String str, String str2) {
        zae zaeVar = new zae(40);
        zaeVar.d = i;
        zaeVar.m = str;
        zaeVar.p = str2;
        return zaeVar;
    }

    public static zae p(int i) {
        zae zaeVar = new zae(34);
        zaeVar.A = i;
        return zaeVar;
    }

    public static zae q(int i, int i2) {
        zae zaeVar = new zae(34);
        zaeVar.d = i;
        zaeVar.A = i2;
        return zaeVar;
    }

    public static zae r(View view, boolean z) {
        zae zaeVar = new zae(-3);
        zaeVar.c = view;
        zaeVar.A = 0;
        zaeVar.z = z ? 1 : 0;
        return zaeVar;
    }

    public static zae s(String str) {
        zae zaeVar = new zae(31);
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae t(String str, String str2, View.OnClickListener onClickListener) {
        zae zaeVar = new zae(31);
        zaeVar.m = str;
        zaeVar.n = str2;
        zaeVar.E = onClickListener;
        return zaeVar;
    }

    public static zae u(int i, String str) {
        zae zaeVar = new zae(0);
        zaeVar.d = i;
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae v(String str) {
        zae zaeVar = new zae(0);
        zaeVar.m = str;
        return zaeVar;
    }

    public static zae w(fm1 fm1Var) {
        zae zaeVar = new zae(24);
        zaeVar.H = fm1Var;
        return zaeVar;
    }

    public static zae x(TLObject tLObject) {
        zae zaeVar = new zae(32);
        zaeVar.H = tLObject;
        return zaeVar;
    }

    public static zae y(int i, CharSequence charSequence) {
        zae zaeVar = new zae(10);
        zaeVar.d = i;
        zaeVar.m = charSequence;
        return zaeVar;
    }

    public static zae z(int i, String str, String str2) {
        zae zaeVar = new zae(44);
        zaeVar.d = i;
        zaeVar.m = str;
        zaeVar.o = str2;
        return zaeVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        yae yaeVar;
        return this.a >= 10000 && (hashMap = M) != null && (yaeVar = (yae) hashMap.get(cls)) != null && yaeVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(zae zaeVar) {
        int i = this.a;
        if (i != zaeVar.a || this.d != zaeVar.d || this.g != zaeVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != zaeVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != zaeVar.H || !TextUtils.equals(this.m, zaeVar.m) || !TextUtils.equals(this.o, zaeVar.o) || this.k != zaeVar.k || this.r != zaeVar.r || this.s != zaeVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, zaeVar.m);
    }

    public final boolean L(zae zaeVar) {
        return this.d == zaeVar.d && this.i == zaeVar.i && this.y == zaeVar.y && this.k == zaeVar.k && this.j == zaeVar.j && this.t == zaeVar.t && this.s == zaeVar.s && this.u == zaeVar.u && this.r == zaeVar.r && this.c == zaeVar.c && TextUtils.equals(this.m, zaeVar.m) && TextUtils.equals(this.n, zaeVar.n) && TextUtils.equals(this.o, zaeVar.o) && this.c == zaeVar.c && this.A == zaeVar.A && Math.abs(this.B - zaeVar.B) < 0.01f && this.C == zaeVar.C && this.l == zaeVar.l && Objects.equals(this.H, zaeVar.H) && Objects.equals(this.I, zaeVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        yae I;
        if (this == naVar) {
            return true;
        }
        if (zae.class != naVar.getClass()) {
            return false;
        }
        zae zaeVar = (zae) naVar;
        int i = this.a;
        if (i == zaeVar.a) {
            return i == 31 ? TextUtils.equals(this.m, zaeVar.m) && TextUtils.equals(this.n, zaeVar.n) : i == 28 ? this.A == zaeVar.A : (i == 35 || i == 37) ? this.d == zaeVar.d && TextUtils.equals(this.m, zaeVar.m) && this.e == zaeVar.e : (i < 10000 || (I = I(i)) == null) ? K(zaeVar) : I.c(this, zaeVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        yae I;
        if (this == obj) {
            return true;
        }
        if (obj == null || zae.class != obj.getClass()) {
            return false;
        }
        zae zaeVar = (zae) obj;
        int i = this.a;
        if (i == zaeVar.a) {
            return (i == 36 || i == 35) ? this.d == zaeVar.d : i == 28 ? this.d == zaeVar.d : i == 31 ? TextUtils.equals(this.m, zaeVar.m) : (i < 10000 || (I = I(i)) == null) ? L(zaeVar) : I.e(this, zaeVar);
        }
        return false;
    }
}
