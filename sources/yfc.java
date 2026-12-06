// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yfc extends ma {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public mkc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public mkc G;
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
    public uo2 l;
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

    public yfc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static yfc A(int i, CharSequence charSequence) {
        yfc yfcVar = new yfc(35);
        yfcVar.d = i;
        yfcVar.m = charSequence;
        return yfcVar;
    }

    public static yfc B(String str, CharSequence charSequence, int i) {
        yfc yfcVar = new yfc(41);
        yfcVar.d = i;
        yfcVar.m = charSequence;
        yfcVar.p = str;
        return yfcVar;
    }

    public static yfc C(int i, CharSequence charSequence) {
        yfc yfcVar = new yfc(7);
        yfcVar.d = i;
        yfcVar.m = charSequence;
        return yfcVar;
    }

    public static yfc D(CharSequence charSequence) {
        yfc yfcVar = new yfc(7);
        yfcVar.m = charSequence;
        return yfcVar;
    }

    public static yfc E(int i) {
        yfc yfcVar = new yfc(28);
        yfcVar.A = i;
        return yfcVar;
    }

    public static yfc F(int i, int i2) {
        yfc yfcVar = new yfc(28);
        yfcVar.d = i;
        yfcVar.A = i2;
        return yfcVar;
    }

    public static yfc G(int i, String str) {
        yfc yfcVar = new yfc(39);
        yfcVar.d = i;
        yfcVar.m = str;
        yfcVar.A = 1;
        return yfcVar;
    }

    public static xfc H(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (xfc) longSparseArray.get(i);
    }

    public static yfc L(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        xfc xfcVar = (xfc) M.get(cls);
        if (xfcVar != null) {
            return new yfc(xfcVar.a);
        }
        lec.e(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static yfc b(String str) {
        yfc yfcVar = new yfc(1);
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc c(int i, int i2, String str) {
        yfc yfcVar = new yfc(3);
        yfcVar.d = i;
        yfcVar.k = i2;
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc d(int i, int i2, String str, String str2) {
        yfc yfcVar = new yfc(3);
        yfcVar.d = i;
        yfcVar.k = i2;
        yfcVar.m = str;
        yfcVar.o = str2;
        return yfcVar;
    }

    public static yfc e(int i, String str) {
        yfc yfcVar = new yfc(3);
        yfcVar.d = i;
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc f(String str, CharSequence charSequence, int i) {
        yfc yfcVar = new yfc(3);
        yfcVar.d = i;
        yfcVar.m = str;
        yfcVar.o = charSequence;
        return yfcVar;
    }

    public static yfc g(CharSequence charSequence) {
        yfc yfcVar = new yfc(7);
        yfcVar.m = charSequence;
        yfcVar.r = true;
        return yfcVar;
    }

    public static yfc h(int i, int i2, x8b x8bVar) {
        yfc yfcVar = new yfc(i + 18);
        yfcVar.A = i2;
        yfcVar.H = x8bVar;
        return yfcVar;
    }

    public static yfc i(int i, CharSequence charSequence) {
        yfc yfcVar = new yfc(4);
        yfcVar.d = i;
        yfcVar.m = charSequence;
        return yfcVar;
    }

    public static yfc j(int i, View view) {
        yfc yfcVar = new yfc(-1);
        yfcVar.d = i;
        yfcVar.c = view;
        yfcVar.A = -1;
        return yfcVar;
    }

    public static yfc k(View view) {
        yfc yfcVar = new yfc(-1);
        yfcVar.c = view;
        yfcVar.A = -1;
        return yfcVar;
    }

    public static yfc l(int i, View view) {
        yfc yfcVar = new yfc(-4);
        yfcVar.d = i;
        yfcVar.c = view;
        yfcVar.A = -1;
        return yfcVar;
    }

    public static yfc m(View view) {
        yfc yfcVar = new yfc(-4);
        yfcVar.c = view;
        yfcVar.A = -1;
        return yfcVar;
    }

    public static yfc n(View view, int i) {
        yfc yfcVar = new yfc(-4);
        yfcVar.c = view;
        yfcVar.A = i;
        return yfcVar;
    }

    public static yfc o(int i, String str, String str2) {
        yfc yfcVar = new yfc(40);
        yfcVar.d = i;
        yfcVar.m = str;
        yfcVar.p = str2;
        return yfcVar;
    }

    public static yfc p(int i) {
        yfc yfcVar = new yfc(34);
        yfcVar.A = i;
        return yfcVar;
    }

    public static yfc q(int i, int i2) {
        yfc yfcVar = new yfc(34);
        yfcVar.d = i;
        yfcVar.A = i2;
        return yfcVar;
    }

    public static yfc r(View view, boolean z) {
        yfc yfcVar = new yfc(-3);
        yfcVar.c = view;
        yfcVar.A = 0;
        yfcVar.z = z ? 1 : 0;
        return yfcVar;
    }

    public static yfc s(String str) {
        yfc yfcVar = new yfc(31);
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc t(String str, String str2, View.OnClickListener onClickListener) {
        yfc yfcVar = new yfc(31);
        yfcVar.m = str;
        yfcVar.n = str2;
        yfcVar.E = onClickListener;
        return yfcVar;
    }

    public static yfc u(int i, String str) {
        yfc yfcVar = new yfc(0);
        yfcVar.d = i;
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc v(String str) {
        yfc yfcVar = new yfc(0);
        yfcVar.m = str;
        return yfcVar;
    }

    public static yfc w(mk1 mk1Var) {
        yfc yfcVar = new yfc(24);
        yfcVar.H = mk1Var;
        return yfcVar;
    }

    public static yfc x(TLObject tLObject) {
        yfc yfcVar = new yfc(32);
        yfcVar.H = tLObject;
        return yfcVar;
    }

    public static yfc y(int i, CharSequence charSequence) {
        yfc yfcVar = new yfc(10);
        yfcVar.d = i;
        yfcVar.m = charSequence;
        return yfcVar;
    }

    public static yfc z(int i, String str, String str2) {
        yfc yfcVar = new yfc(44);
        yfcVar.d = i;
        yfcVar.m = str;
        yfcVar.o = str2;
        return yfcVar;
    }

    public final boolean I(Class cls) {
        HashMap hashMap;
        xfc xfcVar;
        return this.a >= 10000 && (hashMap = M) != null && (xfcVar = (xfc) hashMap.get(cls)) != null && xfcVar.a == this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r4.m == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J(yfc yfcVar) {
        int i = this.a;
        if (i != yfcVar.a || this.d != yfcVar.d || this.g != yfcVar.g) {
            return false;
        }
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 26) {
                        if (i != 34 || this.A != yfcVar.A) {
                            return false;
                        }
                    }
                } else if (this.m == null) {
                }
            } else if (this.H != yfcVar.H || !TextUtils.equals(this.m, yfcVar.m) || !TextUtils.equals(this.o, yfcVar.o) || this.k != yfcVar.k || this.r != yfcVar.r || this.s != yfcVar.s) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(this.m, yfcVar.m);
    }

    public final boolean K(yfc yfcVar) {
        return this.d == yfcVar.d && this.i == yfcVar.i && this.y == yfcVar.y && this.k == yfcVar.k && this.j == yfcVar.j && this.t == yfcVar.t && this.s == yfcVar.s && this.u == yfcVar.u && this.r == yfcVar.r && this.c == yfcVar.c && TextUtils.equals(this.m, yfcVar.m) && TextUtils.equals(this.n, yfcVar.n) && TextUtils.equals(this.o, yfcVar.o) && this.c == yfcVar.c && this.A == yfcVar.A && Math.abs(this.B - yfcVar.B) < 0.01f && this.C == yfcVar.C && this.l == yfcVar.l && Objects.equals(this.H, yfcVar.H) && Objects.equals(this.I, yfcVar.I);
    }

    public final void M(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override // ma
    public final boolean a(ma maVar) {
        xfc H;
        if (this == maVar) {
            return true;
        }
        if (yfc.class != maVar.getClass()) {
            return false;
        }
        yfc yfcVar = (yfc) maVar;
        int i = this.a;
        if (i == yfcVar.a) {
            return i == 31 ? TextUtils.equals(this.m, yfcVar.m) && TextUtils.equals(this.n, yfcVar.n) : i == 28 ? this.A == yfcVar.A : (i == 35 || i == 37) ? this.d == yfcVar.d && TextUtils.equals(this.m, yfcVar.m) && this.e == yfcVar.e : (i < 10000 || (H = H(i)) == null) ? J(yfcVar) : H.c(this, yfcVar);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        xfc H;
        if (this == obj) {
            return true;
        }
        if (obj == null || yfc.class != obj.getClass()) {
            return false;
        }
        yfc yfcVar = (yfc) obj;
        int i = this.a;
        if (i == yfcVar.a) {
            return (i == 36 || i == 35) ? this.d == yfcVar.d : i == 28 ? this.d == yfcVar.d : i == 31 ? TextUtils.equals(this.m, yfcVar.m) : (i < 10000 || (H = H(i)) == null) ? K(yfcVar) : H.e(this, yfcVar);
        }
        return false;
    }
}
