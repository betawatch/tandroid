// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ykc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public cqc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public cqc G;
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
    public jp2 l;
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

    public ykc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static ykc A(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(35);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc B(String str, CharSequence charSequence, int i) {
        ykc ykcVar = new ykc(41);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        ykcVar.p = str;
        return ykcVar;
    }

    public static ykc C(int i, int i2, String str, String str2) {
        ykc ykcVar = new ykc(43);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        ykcVar.n = str2;
        return ykcVar;
    }

    public static ykc D(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc E(CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc F(int i) {
        ykc ykcVar = new ykc(28);
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc G(int i, int i2) {
        ykc ykcVar = new ykc(28);
        ykcVar.d = i;
        ykcVar.A = i2;
        return ykcVar;
    }

    public static ykc H(int i, String str) {
        ykc ykcVar = new ykc(39);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.A = 1;
        return ykcVar;
    }

    public static xkc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (xkc) longSparseArray.get(i);
    }

    public static ykc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        xkc xkcVar = (xkc) M.get(cls);
        if (xkcVar != null) {
            return new ykc(xkcVar.a);
        }
        xhc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static ykc b(String str) {
        ykc ykcVar = new ykc(1);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc c(int i, int i2, String str) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc d(int i, int i2, String str, String str2) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        ykcVar.o = str2;
        return ykcVar;
    }

    public static ykc e(int i, String str) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc f(String str, CharSequence charSequence, int i) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.o = charSequence;
        return ykcVar;
    }

    public static ykc g(CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.m = charSequence;
        ykcVar.r = true;
        return ykcVar;
    }

    public static ykc h(int i, int i2, bdb bdbVar) {
        ykc ykcVar = new ykc(i + 18);
        ykcVar.A = i2;
        ykcVar.H = bdbVar;
        return ykcVar;
    }

    public static ykc i(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(4);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc j(int i, View view) {
        ykc ykcVar = new ykc(-1);
        ykcVar.d = i;
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc k(View view) {
        ykc ykcVar = new ykc(-1);
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc l(int i, View view) {
        ykc ykcVar = new ykc(-4);
        ykcVar.d = i;
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc m(View view) {
        ykc ykcVar = new ykc(-4);
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc n(View view, int i) {
        ykc ykcVar = new ykc(-4);
        ykcVar.c = view;
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc o(int i, String str, String str2) {
        ykc ykcVar = new ykc(40);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.p = str2;
        return ykcVar;
    }

    public static ykc p(int i) {
        ykc ykcVar = new ykc(34);
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc q(int i, int i2) {
        ykc ykcVar = new ykc(34);
        ykcVar.d = i;
        ykcVar.A = i2;
        return ykcVar;
    }

    public static ykc r(View view, boolean z) {
        ykc ykcVar = new ykc(-3);
        ykcVar.c = view;
        ykcVar.A = 0;
        ykcVar.z = z ? 1 : 0;
        return ykcVar;
    }

    public static ykc s(String str) {
        ykc ykcVar = new ykc(31);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc t(String str, String str2, View.OnClickListener onClickListener) {
        ykc ykcVar = new ykc(31);
        ykcVar.m = str;
        ykcVar.n = str2;
        ykcVar.E = onClickListener;
        return ykcVar;
    }

    public static ykc u(int i, String str) {
        ykc ykcVar = new ykc(0);
        ykcVar.d = i;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc v(String str) {
        ykc ykcVar = new ykc(0);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc w(pk1 pk1Var) {
        ykc ykcVar = new ykc(24);
        ykcVar.H = pk1Var;
        return ykcVar;
    }

    public static ykc x(TLObject tLObject) {
        ykc ykcVar = new ykc(32);
        ykcVar.H = tLObject;
        return ykcVar;
    }

    public static ykc y(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(10);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc z(int i, String str, String str2) {
        ykc ykcVar = new ykc(44);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.o = str2;
        return ykcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        xkc xkcVar;
        return this.a >= 10000 && (hashMap = M) != null && (xkcVar = (xkc) hashMap.get(cls)) != null && xkcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(ykc ykcVar) {
        int i = this.a;
        if (i != ykcVar.a || this.d != ykcVar.d || this.g != ykcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != ykcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != ykcVar.H || !TextUtils.equals(this.m, ykcVar.m) || !TextUtils.equals(this.o, ykcVar.o) || this.k != ykcVar.k || this.r != ykcVar.r || this.s != ykcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, ykcVar.m);
    }

    public final boolean L(ykc ykcVar) {
        return this.d == ykcVar.d && this.i == ykcVar.i && this.y == ykcVar.y && this.k == ykcVar.k && this.j == ykcVar.j && this.t == ykcVar.t && this.s == ykcVar.s && this.u == ykcVar.u && this.r == ykcVar.r && this.c == ykcVar.c && TextUtils.equals(this.m, ykcVar.m) && TextUtils.equals(this.n, ykcVar.n) && TextUtils.equals(this.o, ykcVar.o) && this.c == ykcVar.c && this.A == ykcVar.A && Math.abs(this.B - ykcVar.B) < 0.01f && this.C == ykcVar.C && this.l == ykcVar.l && Objects.equals(this.H, ykcVar.H) && Objects.equals(this.I, ykcVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        xkc I;
        if (this == naVar) {
            return true;
        }
        if (ykc.class != naVar.getClass()) {
            return false;
        }
        ykc ykcVar = (ykc) naVar;
        int i = this.a;
        if (i == ykcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, ykcVar.m) && TextUtils.equals(this.n, ykcVar.n) : i == 28 ? this.A == ykcVar.A : (i == 35 || i == 37) ? this.d == ykcVar.d && TextUtils.equals(this.m, ykcVar.m) && this.e == ykcVar.e : (i < 10000 || (I = I(i)) == null) ? K(ykcVar) : I.c(this, ykcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        xkc I;
        if (this == obj) {
            return true;
        }
        if (obj == null || ykc.class != obj.getClass()) {
            return false;
        }
        ykc ykcVar = (ykc) obj;
        int i = this.a;
        if (i == ykcVar.a) {
            return (i == 36 || i == 35) ? this.d == ykcVar.d : i == 28 ? this.d == ykcVar.d : i == 31 ? TextUtils.equals(this.m, ykcVar.m) : (i < 10000 || (I = I(i)) == null) ? L(ykcVar) : I.e(this, ykcVar);
        }
        return false;
    }
}
