// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class wkc {
    public static final wkc J = new wkc(new vkc());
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
    public final yz5 H;
    public final g06 I;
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
    public final hp9 m;
    public final hp9 n;
    public final hp9 o;
    public final int p;
    public final hp9 q;
    public final hp9 r;
    public final int s;
    public final int t;
    public final int u;
    public final hp9 v;
    public final ukc w;
    public final boolean x;
    public final hp9 y;
    public final hp9 z;

    static {
        String str = ovc.a;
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

    public wkc(vkc vkcVar) {
        this.a = vkcVar.a;
        this.b = vkcVar.b;
        this.c = vkcVar.c;
        this.d = vkcVar.d;
        this.e = vkcVar.e;
        this.f = vkcVar.f;
        this.g = vkcVar.g;
        this.h = vkcVar.h;
        this.i = vkcVar.i;
        this.j = vkcVar.j;
        this.k = vkcVar.k;
        this.l = vkcVar.l;
        this.m = vkcVar.m;
        this.n = vkcVar.n;
        this.o = vkcVar.o;
        this.p = vkcVar.p;
        this.q = vkcVar.q;
        this.s = vkcVar.s;
        this.t = vkcVar.t;
        this.r = vkcVar.r;
        this.u = vkcVar.u;
        this.v = vkcVar.v;
        this.w = vkcVar.w;
        this.x = vkcVar.x;
        this.y = vkcVar.y;
        this.A = vkcVar.z;
        this.B = vkcVar.A;
        this.z = vkcVar.B;
        this.C = vkcVar.C;
        this.D = vkcVar.D;
        this.E = vkcVar.E;
        this.F = vkcVar.F;
        this.G = vkcVar.G;
        this.H = yz5.b(vkcVar.H);
        this.I = g06.q(vkcVar.I);
    }

    public static wkc b(Bundle bundle) {
        ukc ukcVar;
        vkc vkcVar = new vkc();
        wkc wkcVar = J;
        vkcVar.a = bundle.getInt(P, wkcVar.a);
        vkcVar.b = bundle.getInt(Q, wkcVar.b);
        vkcVar.c = bundle.getInt(R, wkcVar.c);
        vkcVar.d = bundle.getInt(S, wkcVar.d);
        vkcVar.e = bundle.getInt(T, wkcVar.e);
        vkcVar.f = bundle.getInt(U, wkcVar.f);
        vkcVar.g = bundle.getInt(V, wkcVar.g);
        vkcVar.h = bundle.getInt(W, wkcVar.h);
        vkcVar.i = bundle.getInt(X, wkcVar.i);
        int i = bundle.getInt(Y, wkcVar.j);
        vkcVar.j = i;
        vkcVar.k = vkcVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, wkcVar.k);
        vkcVar.l = bundle.getBoolean(Z, wkcVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        vkcVar.m = uz5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        vkcVar.n = uz5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        vkcVar.o = uz5.r(stringArray3);
        vkcVar.p = bundle.getInt(i0, wkcVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        vkcVar.q = vkc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        vkcVar.r = uz5.r(stringArray5);
        vkcVar.s = bundle.getInt(L, wkcVar.s);
        vkcVar.t = bundle.getInt(b0, wkcVar.t);
        vkcVar.u = bundle.getInt(c0, wkcVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        vkcVar.v = uz5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            d22 d22Var = new d22();
            String str = ukc.e;
            ukc ukcVar2 = ukc.d;
            d22Var.a = bundle2.getInt(str, ukcVar2.a);
            d22Var.b = bundle2.getBoolean(ukc.f, ukcVar2.b);
            d22Var.c = bundle2.getBoolean(ukc.g, ukcVar2.c);
            ukcVar = new ukc(d22Var);
        } else {
            d22 d22Var2 = new d22();
            ukc ukcVar3 = ukc.d;
            d22Var2.a = bundle.getInt(k0, ukcVar3.a);
            d22Var2.b = bundle.getBoolean(l0, ukcVar3.b);
            d22Var2.c = bundle.getBoolean(m0, ukcVar3.c);
            ukcVar = new ukc(d22Var2);
        }
        vkcVar.w = ukcVar;
        vkcVar.x = bundle.getBoolean(s0, wkcVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        vkcVar.y = vkc.e(stringArray7);
        vkcVar.z = bundle.getInt(N, wkcVar.A);
        vkcVar.A = vkcVar.y.isEmpty() && vkcVar.z == 0 && bundle.getBoolean(r0, wkcVar.B);
        vkcVar.C = bundle.getInt(j0, wkcVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        vkcVar.B = uz5.r(stringArray8);
        vkcVar.D = bundle.getBoolean(O, wkcVar.D);
        vkcVar.E = bundle.getBoolean(o0, wkcVar.E);
        vkcVar.F = bundle.getBoolean(e0, wkcVar.F);
        vkcVar.G = bundle.getBoolean(f0, wkcVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        hp9 b = parcelableArrayList == null ? hp9.e : e51.b(new p51((byte) 19), parcelableArrayList);
        vkcVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            tkc tkcVar = (tkc) b.get(i2);
            vkcVar.H.put(tkcVar.a, tkcVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        vkcVar.I = new HashSet();
        for (int i3 : intArray) {
            vkcVar.I.add(Integer.valueOf(i3));
        }
        return new wkc(vkcVar);
    }

    public vkc a() {
        vkc vkcVar = new vkc();
        vkcVar.d(this);
        return vkcVar;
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
        ukc ukcVar = this.w;
        bundle.putInt(k0, ukcVar.a);
        boolean z = ukcVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = ukcVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ukc.e, ukcVar.a);
        bundle2.putBoolean(ukc.f, z);
        bundle2.putBoolean(ukc.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        pz5<tkc> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (tkc tkcVar : values) {
            tkcVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(tkc.c, tkcVar.a.c());
            bundle3.putIntArray(tkc.d, bcf.f(tkcVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, bcf.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        wkc wkcVar = (wkc) obj;
        return this.a == wkcVar.a && this.b == wkcVar.b && this.c == wkcVar.c && this.d == wkcVar.d && this.e == wkcVar.e && this.f == wkcVar.f && this.g == wkcVar.g && this.h == wkcVar.h && this.l == wkcVar.l && this.i == wkcVar.i && this.j == wkcVar.j && this.k == wkcVar.k && this.m.equals(wkcVar.m) && this.n.equals(wkcVar.n) && this.o.equals(wkcVar.o) && this.p == wkcVar.p && this.q.equals(wkcVar.q) && this.s == wkcVar.s && this.t == wkcVar.t && this.r.equals(wkcVar.r) && this.u == wkcVar.u && this.v.equals(wkcVar.v) && this.w.equals(wkcVar.w) && this.x == wkcVar.x && this.z.equals(wkcVar.z) && this.y.equals(wkcVar.y) && this.A == wkcVar.A && this.B == wkcVar.B && this.C == wkcVar.C && this.D == wkcVar.D && this.E == wkcVar.E && this.F == wkcVar.F && this.G == wkcVar.G && xef.b(this.H, wkcVar.H) && this.I.equals(wkcVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
