// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class z7c {
    public static final z7c J = new z7c(new y7c());
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final ms5 H;
    public final us5 I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final se9 m;
    public final se9 n;
    public final se9 o;
    public final int p;
    public final se9 q;
    public final se9 r;
    public final int s;
    public final int t;
    public final int u;
    public final se9 v;
    public final x7c w;
    public final boolean x;
    public final se9 y;
    public final se9 z;

    static {
        String str = gic.a;
        K = "1";
        L = "2";
        M = "3";
        N = "4";
        O = "5";
        P = "6";
        Q = "7";
        R = "8";
        S = "9";
        T = "a";
        U = "b";
        V = "c";
        W = "d";
        X = "e";
        Y = "f";
        Z = "g";
        a0 = "h";
        b0 = "i";
        c0 = "j";
        d0 = "k";
        e0 = "l";
        f0 = "m";
        g0 = "n";
        h0 = "o";
        i0 = "p";
        j0 = "q";
        k0 = "r";
        l0 = "s";
        m0 = "t";
        n0 = "u";
        o0 = "v";
        p0 = "w";
        q0 = "x";
        r0 = "y";
        s0 = "z";
        t0 = "10";
        u0 = "11";
        v0 = "12";
    }

    public z7c(y7c y7cVar) {
        this.a = y7cVar.a;
        this.b = y7cVar.b;
        this.c = y7cVar.c;
        this.d = y7cVar.d;
        this.e = y7cVar.e;
        this.f = y7cVar.f;
        this.g = y7cVar.g;
        this.h = y7cVar.h;
        this.i = y7cVar.i;
        this.j = y7cVar.j;
        this.k = y7cVar.k;
        this.l = y7cVar.l;
        this.m = y7cVar.m;
        this.n = y7cVar.n;
        this.o = y7cVar.o;
        this.p = y7cVar.p;
        this.q = y7cVar.q;
        this.s = y7cVar.s;
        this.t = y7cVar.t;
        this.r = y7cVar.r;
        this.u = y7cVar.u;
        this.v = y7cVar.v;
        this.w = y7cVar.w;
        this.x = y7cVar.x;
        this.y = y7cVar.y;
        this.A = y7cVar.z;
        this.B = y7cVar.A;
        this.z = y7cVar.B;
        this.C = y7cVar.C;
        this.D = y7cVar.D;
        this.E = y7cVar.E;
        this.F = y7cVar.F;
        this.G = y7cVar.G;
        this.H = ms5.b(y7cVar.H);
        this.I = us5.q(y7cVar.I);
    }

    public static z7c b(Bundle bundle) {
        x7c x7cVar;
        y7c y7cVar = new y7c();
        z7c z7cVar = J;
        y7cVar.a = bundle.getInt(P, z7cVar.a);
        y7cVar.b = bundle.getInt(Q, z7cVar.b);
        y7cVar.c = bundle.getInt(R, z7cVar.c);
        y7cVar.d = bundle.getInt(S, z7cVar.d);
        y7cVar.e = bundle.getInt(T, z7cVar.e);
        y7cVar.f = bundle.getInt(U, z7cVar.f);
        y7cVar.g = bundle.getInt(V, z7cVar.g);
        y7cVar.h = bundle.getInt(W, z7cVar.h);
        y7cVar.i = bundle.getInt(X, z7cVar.i);
        int i = bundle.getInt(Y, z7cVar.j);
        y7cVar.j = i;
        y7cVar.k = y7cVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, z7cVar.k);
        y7cVar.l = bundle.getBoolean(Z, z7cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        y7cVar.m = is5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        y7cVar.n = is5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        y7cVar.o = is5.r(stringArray3);
        y7cVar.p = bundle.getInt(i0, z7cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        y7cVar.q = y7c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        y7cVar.r = is5.r(stringArray5);
        y7cVar.s = bundle.getInt(L, z7cVar.s);
        y7cVar.t = bundle.getInt(b0, z7cVar.t);
        y7cVar.u = bundle.getInt(c0, z7cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        y7cVar.v = is5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            v02 v02Var = new v02();
            String str = x7c.e;
            x7c x7cVar2 = x7c.d;
            v02Var.a = bundle2.getInt(str, x7cVar2.a);
            v02Var.b = bundle2.getBoolean(x7c.f, x7cVar2.b);
            v02Var.c = bundle2.getBoolean(x7c.g, x7cVar2.c);
            x7cVar = new x7c(v02Var);
        } else {
            v02 v02Var2 = new v02();
            x7c x7cVar3 = x7c.d;
            v02Var2.a = bundle.getInt(k0, x7cVar3.a);
            v02Var2.b = bundle.getBoolean(l0, x7cVar3.b);
            v02Var2.c = bundle.getBoolean(m0, x7cVar3.c);
            x7cVar = new x7c(v02Var2);
        }
        y7cVar.w = x7cVar;
        y7cVar.x = bundle.getBoolean(s0, z7cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        y7cVar.y = y7c.e(stringArray7);
        y7cVar.z = bundle.getInt(N, z7cVar.A);
        y7cVar.A = y7cVar.y.isEmpty() && y7cVar.z == 0 && bundle.getBoolean(r0, z7cVar.B);
        y7cVar.C = bundle.getInt(j0, z7cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        y7cVar.B = is5.r(stringArray8);
        y7cVar.D = bundle.getBoolean(O, z7cVar.D);
        y7cVar.E = bundle.getBoolean(o0, z7cVar.E);
        y7cVar.F = bundle.getBoolean(e0, z7cVar.F);
        y7cVar.G = bundle.getBoolean(f0, z7cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        se9 b = parcelableArrayList == null ? se9.e : c41.b(new n41((byte) 19), parcelableArrayList);
        y7cVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            w7c w7cVar = (w7c) b.get(i2);
            y7cVar.H.put(w7cVar.a, w7cVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        y7cVar.I = new HashSet();
        for (int i3 : intArray) {
            y7cVar.I.add(Integer.valueOf(i3));
        }
        return new z7c(y7cVar);
    }

    public y7c a() {
        y7c y7cVar = new y7c();
        y7cVar.d(this);
        return y7cVar;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(P, this.a);
        bundle.putInt(Q, this.b);
        bundle.putInt(R, this.c);
        bundle.putInt(S, this.d);
        bundle.putInt(T, this.e);
        bundle.putInt(U, this.f);
        bundle.putInt(V, this.g);
        bundle.putInt(W, this.h);
        bundle.putInt(X, this.i);
        bundle.putInt(Y, this.j);
        bundle.putBoolean(q0, this.k);
        bundle.putBoolean(Z, this.l);
        bundle.putStringArray(a0, (String[]) this.m.toArray(new String[0]));
        bundle.putStringArray(p0, (String[]) this.o.toArray(new String[0]));
        bundle.putStringArray(t0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(i0, this.p);
        bundle.putStringArray(K, (String[]) this.q.toArray(new String[0]));
        bundle.putInt(L, this.s);
        bundle.putInt(b0, this.t);
        bundle.putInt(c0, this.u);
        bundle.putStringArray(u0, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(d0, (String[]) this.v.toArray(new String[0]));
        bundle.putBoolean(s0, this.x);
        bundle.putStringArray(M, (String[]) this.y.toArray(new String[0]));
        bundle.putInt(N, this.A);
        bundle.putBoolean(r0, this.B);
        bundle.putStringArray(v0, (String[]) this.z.toArray(new String[0]));
        bundle.putInt(j0, this.C);
        bundle.putBoolean(O, this.D);
        x7c x7cVar = this.w;
        bundle.putInt(k0, x7cVar.a);
        boolean z = x7cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = x7cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(x7c.e, x7cVar.a);
        bundle2.putBoolean(x7c.f, z);
        bundle2.putBoolean(x7c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        cs5<w7c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (w7c w7cVar : values) {
            w7cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(w7c.c, w7cVar.a.c());
            bundle3.putIntArray(w7c.d, twe.e(w7cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, twe.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z7c z7cVar = (z7c) obj;
        return this.a == z7cVar.a && this.b == z7cVar.b && this.c == z7cVar.c && this.d == z7cVar.d && this.e == z7cVar.e && this.f == z7cVar.f && this.g == z7cVar.g && this.h == z7cVar.h && this.l == z7cVar.l && this.i == z7cVar.i && this.j == z7cVar.j && this.k == z7cVar.k && this.m.equals(z7cVar.m) && this.n.equals(z7cVar.n) && this.o.equals(z7cVar.o) && this.p == z7cVar.p && this.q.equals(z7cVar.q) && this.s == z7cVar.s && this.t == z7cVar.t && this.r.equals(z7cVar.r) && this.u == z7cVar.u && this.v.equals(z7cVar.v) && this.w.equals(z7cVar.w) && this.x == z7cVar.x && this.z.equals(z7cVar.z) && this.y.equals(z7cVar.y) && this.A == z7cVar.A && this.B == z7cVar.B && this.C == z7cVar.C && this.D == z7cVar.D && this.E == z7cVar.E && this.F == z7cVar.F && this.G == z7cVar.G && tze.b(this.H, z7cVar.H) && this.I.equals(z7cVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
