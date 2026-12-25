// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yrc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public cxc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public cxc G;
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
    public qr2 l;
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

    public yrc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static yrc A(int i, CharSequence charSequence) {
        yrc yrcVar = new yrc(35);
        yrcVar.d = i;
        yrcVar.m = charSequence;
        return yrcVar;
    }

    public static yrc B(String str, CharSequence charSequence, int i) {
        yrc yrcVar = new yrc(41);
        yrcVar.d = i;
        yrcVar.m = charSequence;
        yrcVar.p = str;
        return yrcVar;
    }

    public static yrc C(int i, int i2, String str, String str2) {
        yrc yrcVar = new yrc(43);
        yrcVar.d = i;
        yrcVar.k = i2;
        yrcVar.m = str;
        yrcVar.n = str2;
        return yrcVar;
    }

    public static yrc D(int i, CharSequence charSequence) {
        yrc yrcVar = new yrc(7);
        yrcVar.d = i;
        yrcVar.m = charSequence;
        return yrcVar;
    }

    public static yrc E(CharSequence charSequence) {
        yrc yrcVar = new yrc(7);
        yrcVar.m = charSequence;
        return yrcVar;
    }

    public static yrc F(int i) {
        yrc yrcVar = new yrc(28);
        yrcVar.A = i;
        return yrcVar;
    }

    public static yrc G(int i, int i2) {
        yrc yrcVar = new yrc(28);
        yrcVar.d = i;
        yrcVar.A = i2;
        return yrcVar;
    }

    public static yrc H(int i, String str) {
        yrc yrcVar = new yrc(39);
        yrcVar.d = i;
        yrcVar.m = str;
        yrcVar.A = 1;
        return yrcVar;
    }

    public static xrc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (xrc) longSparseArray.get(i);
    }

    public static yrc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        xrc xrcVar = (xrc) M.get(cls);
        if (xrcVar != null) {
            return new yrc(xrcVar.a);
        }
        qac.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static yrc b(String str) {
        yrc yrcVar = new yrc(1);
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc c(int i, int i2, String str) {
        yrc yrcVar = new yrc(3);
        yrcVar.d = i;
        yrcVar.k = i2;
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc d(int i, int i2, String str, String str2) {
        yrc yrcVar = new yrc(3);
        yrcVar.d = i;
        yrcVar.k = i2;
        yrcVar.m = str;
        yrcVar.o = str2;
        return yrcVar;
    }

    public static yrc e(int i, String str) {
        yrc yrcVar = new yrc(3);
        yrcVar.d = i;
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc f(String str, CharSequence charSequence, int i) {
        yrc yrcVar = new yrc(3);
        yrcVar.d = i;
        yrcVar.m = str;
        yrcVar.o = charSequence;
        return yrcVar;
    }

    public static yrc g(CharSequence charSequence) {
        yrc yrcVar = new yrc(7);
        yrcVar.m = charSequence;
        yrcVar.r = true;
        return yrcVar;
    }

    public static yrc h(int i, int i2, zjb zjbVar) {
        yrc yrcVar = new yrc(i + 18);
        yrcVar.A = i2;
        yrcVar.H = zjbVar;
        return yrcVar;
    }

    public static yrc i(int i, CharSequence charSequence) {
        yrc yrcVar = new yrc(4);
        yrcVar.d = i;
        yrcVar.m = charSequence;
        return yrcVar;
    }

    public static yrc j(int i, View view) {
        yrc yrcVar = new yrc(-1);
        yrcVar.d = i;
        yrcVar.c = view;
        yrcVar.A = -1;
        return yrcVar;
    }

    public static yrc k(View view) {
        yrc yrcVar = new yrc(-1);
        yrcVar.c = view;
        yrcVar.A = -1;
        return yrcVar;
    }

    public static yrc l(int i, View view) {
        yrc yrcVar = new yrc(-4);
        yrcVar.d = i;
        yrcVar.c = view;
        yrcVar.A = -1;
        return yrcVar;
    }

    public static yrc m(View view) {
        yrc yrcVar = new yrc(-4);
        yrcVar.c = view;
        yrcVar.A = -1;
        return yrcVar;
    }

    public static yrc n(View view, int i) {
        yrc yrcVar = new yrc(-4);
        yrcVar.c = view;
        yrcVar.A = i;
        return yrcVar;
    }

    public static yrc o(int i, String str, String str2) {
        yrc yrcVar = new yrc(40);
        yrcVar.d = i;
        yrcVar.m = str;
        yrcVar.p = str2;
        return yrcVar;
    }

    public static yrc p(int i) {
        yrc yrcVar = new yrc(34);
        yrcVar.A = i;
        return yrcVar;
    }

    public static yrc q(int i, int i2) {
        yrc yrcVar = new yrc(34);
        yrcVar.d = i;
        yrcVar.A = i2;
        return yrcVar;
    }

    public static yrc r(View view, boolean z) {
        yrc yrcVar = new yrc(-3);
        yrcVar.c = view;
        yrcVar.A = 0;
        yrcVar.z = z ? 1 : 0;
        return yrcVar;
    }

    public static yrc s(String str) {
        yrc yrcVar = new yrc(31);
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc t(String str, String str2, View.OnClickListener onClickListener) {
        yrc yrcVar = new yrc(31);
        yrcVar.m = str;
        yrcVar.n = str2;
        yrcVar.E = onClickListener;
        return yrcVar;
    }

    public static yrc u(int i, String str) {
        yrc yrcVar = new yrc(0);
        yrcVar.d = i;
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc v(String str) {
        yrc yrcVar = new yrc(0);
        yrcVar.m = str;
        return yrcVar;
    }

    public static yrc w(km1 km1Var) {
        yrc yrcVar = new yrc(24);
        yrcVar.H = km1Var;
        return yrcVar;
    }

    public static yrc x(TLObject tLObject) {
        yrc yrcVar = new yrc(32);
        yrcVar.H = tLObject;
        return yrcVar;
    }

    public static yrc y(int i, CharSequence charSequence) {
        yrc yrcVar = new yrc(10);
        yrcVar.d = i;
        yrcVar.m = charSequence;
        return yrcVar;
    }

    public static yrc z(int i, String str, String str2) {
        yrc yrcVar = new yrc(44);
        yrcVar.d = i;
        yrcVar.m = str;
        yrcVar.o = str2;
        return yrcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        xrc xrcVar;
        return this.a >= 10000 && (hashMap = M) != null && (xrcVar = (xrc) hashMap.get(cls)) != null && xrcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(yrc yrcVar) {
        int i = this.a;
        if (i != yrcVar.a || this.d != yrcVar.d || this.g != yrcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != yrcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != yrcVar.H || !TextUtils.equals(this.m, yrcVar.m) || !TextUtils.equals(this.o, yrcVar.o) || this.k != yrcVar.k || this.r != yrcVar.r || this.s != yrcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, yrcVar.m);
    }

    public final boolean L(yrc yrcVar) {
        return this.d == yrcVar.d && this.i == yrcVar.i && this.y == yrcVar.y && this.k == yrcVar.k && this.j == yrcVar.j && this.t == yrcVar.t && this.s == yrcVar.s && this.u == yrcVar.u && this.r == yrcVar.r && this.c == yrcVar.c && TextUtils.equals(this.m, yrcVar.m) && TextUtils.equals(this.n, yrcVar.n) && TextUtils.equals(this.o, yrcVar.o) && this.c == yrcVar.c && this.A == yrcVar.A && Math.abs(this.B - yrcVar.B) < 0.01f && this.C == yrcVar.C && this.l == yrcVar.l && Objects.equals(this.H, yrcVar.H) && Objects.equals(this.I, yrcVar.I);
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // na
    public final boolean a(na naVar) {
        xrc I;
        if (this == naVar) {
            return true;
        }
        if (yrc.class != naVar.getClass()) {
            return false;
        }
        yrc yrcVar = (yrc) naVar;
        int i = this.a;
        if (i == yrcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, yrcVar.m) && TextUtils.equals(this.n, yrcVar.n) : i == 28 ? this.A == yrcVar.A : (i == 35 || i == 37) ? this.d == yrcVar.d && TextUtils.equals(this.m, yrcVar.m) && this.e == yrcVar.e : (i < 10000 || (I = I(i)) == null) ? K(yrcVar) : I.c(this, yrcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        xrc I;
        if (this == obj) {
            return true;
        }
        if (obj == null || yrc.class != obj.getClass()) {
            return false;
        }
        yrc yrcVar = (yrc) obj;
        int i = this.a;
        if (i == yrcVar.a) {
            return (i == 36 || i == 35) ? this.d == yrcVar.d : i == 28 ? this.d == yrcVar.d : i == 31 ? TextUtils.equals(this.m, yrcVar.m) : (i < 10000 || (I = I(i)) == null) ? L(yrcVar) : I.e(this, yrcVar);
        }
        return false;
    }
}
