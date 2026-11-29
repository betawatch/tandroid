// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class yqb {
    public static int A(int i, int i2, int i3) {
        return lre.t(i) + i2 + i3;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static qkc a(tkc tkcVar, rj2 rj2Var, k33 k33Var) {
        k33Var.getClass();
        Class a = rj2Var.a();
        a.getClass();
        return tkcVar.f(a, k33Var);
    }

    public static void b(y4c y4cVar, n08 n08Var, int i) {
        y4cVar.b(n08Var, i, 0);
    }

    public static final void c(int i, Runnable runnable) {
        ((tb9) rk6.q().b).post(runnable);
    }

    public static int d(int i) {
        if (i == 90) {
            return 81;
        }
        if (i == 91) {
            return 82;
        }
        if (i == 93) {
            return 84;
        }
        if (i == 94) {
            return 85;
        }
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            case 22:
                return 23;
            case 23:
                return 24;
            case 24:
                return 25;
            case 25:
                return 26;
            case 26:
                return 27;
            case 27:
                return 28;
            case 28:
                return 29;
            case 29:
                return 30;
            case op7.S /* 30 */:
                return 31;
            case 31:
                return 32;
            case 32:
                return 33;
            case 33:
                return 34;
            case 34:
                return 35;
            case 35:
                return 36;
            case 36:
                return 37;
            case 37:
                return 38;
            case 38:
                return 39;
            case 39:
                return 40;
            case 40:
                return 41;
            case 41:
                return 42;
            case 42:
                return 43;
            case 43:
                return 44;
            case 44:
                return 45;
            case 45:
                return 46;
            case 46:
                return 47;
            case 47:
                return 48;
            case 48:
                return 49;
            case 49:
                return 50;
            case 50:
                return 51;
            case op7.n0 /* 51 */:
                return 52;
            case op7.o0 /* 52 */:
                return 53;
            case op7.p0 /* 53 */:
                return 54;
            case op7.q0 /* 54 */:
                return 55;
            case op7.r0 /* 55 */:
                return 56;
            case 56:
                return 57;
            case op7.t0 /* 57 */:
                return 58;
            case op7.u0 /* 58 */:
                return 59;
            case op7.v0 /* 59 */:
                return 60;
            case op7.w0 /* 60 */:
                return 61;
            case op7.x0 /* 61 */:
                return 62;
            case op7.y0 /* 62 */:
                return 63;
            case op7.z0 /* 63 */:
                return 64;
            case 64:
                return 65;
            case 65:
                return 66;
            case op7.C0 /* 66 */:
                return 67;
            case op7.D0 /* 67 */:
                return 68;
            case op7.E0 /* 68 */:
                return 69;
            case op7.F0 /* 69 */:
                return 70;
            case op7.G0 /* 70 */:
                return 71;
            case op7.H0 /* 71 */:
                return 72;
            case op7.I0 /* 72 */:
                return 73;
            case op7.J0 /* 73 */:
                return 74;
            case op7.K0 /* 74 */:
                return 75;
            case op7.L0 /* 75 */:
                return 76;
            case op7.M0 /* 76 */:
                return 77;
            case op7.N0 /* 77 */:
                return 78;
            case op7.O0 /* 78 */:
                return 79;
            case op7.P0 /* 79 */:
                return 80;
            default:
                switch (i) {
                    case 96:
                        return 87;
                    case op7.h1 /* 97 */:
                        return 88;
                    case op7.i1 /* 98 */:
                        return 89;
                    case op7.j1 /* 99 */:
                        return 90;
                    case op7.k1 /* 100 */:
                        return 91;
                    case 101:
                        return 92;
                    case op7.m1 /* 102 */:
                        return 83;
                    case op7.n1 /* 103 */:
                        return 86;
                    case op7.o1 /* 104 */:
                        return 93;
                    case op7.p1 /* 105 */:
                        return 94;
                    case op7.q1 /* 106 */:
                        return 95;
                    case op7.r1 /* 107 */:
                        return 96;
                    case op7.s1 /* 108 */:
                        return 97;
                    case op7.t1 /* 109 */:
                        return 98;
                    case op7.u1 /* 110 */:
                        return 99;
                    case op7.v1 /* 111 */:
                        return 100;
                    case op7.w1 /* 112 */:
                        return 101;
                    case op7.x1 /* 113 */:
                        return op7.m1;
                    case op7.y1 /* 114 */:
                        return op7.n1;
                    case op7.z1 /* 115 */:
                        return op7.o1;
                    case op7.A1 /* 116 */:
                        return op7.p1;
                    case op7.B1 /* 117 */:
                        return op7.q1;
                    case op7.C1 /* 118 */:
                        return op7.r1;
                    case op7.D1 /* 119 */:
                        return op7.s1;
                    case op7.E1 /* 120 */:
                        return op7.t1;
                    case 121:
                        return op7.u1;
                    case op7.F1 /* 122 */:
                        return op7.v1;
                    case op7.G1 /* 123 */:
                        return op7.w1;
                    case op7.H1 /* 124 */:
                        return op7.x1;
                    case op7.I1 /* 125 */:
                        return op7.y1;
                    case op7.J1 /* 126 */:
                        return op7.B1;
                    case op7.K1 /* 127 */:
                        return op7.D1;
                    case 128:
                        return op7.E1;
                    case op7.M1 /* 129 */:
                        return 121;
                    case op7.N1 /* 130 */:
                        return op7.F1;
                    case op7.O1 /* 131 */:
                        return op7.G1;
                    case op7.P1 /* 132 */:
                        return op7.H1;
                    case op7.Q1 /* 133 */:
                        return op7.I1;
                    case 134:
                        return op7.J1;
                    case 135:
                        return op7.K1;
                    case op7.R1 /* 136 */:
                        return 128;
                    case op7.S1 /* 137 */:
                        return op7.M1;
                    case op7.T1 /* 138 */:
                        return op7.N1;
                    case op7.U1 /* 139 */:
                        return op7.O1;
                    case op7.V1 /* 140 */:
                        return op7.P1;
                    case op7.W1 /* 141 */:
                        return op7.Q1;
                    case op7.X1 /* 142 */:
                        return 134;
                    case op7.Y1 /* 143 */:
                        return 135;
                    case op7.Z1 /* 144 */:
                        return op7.R1;
                    case op7.a2 /* 145 */:
                        return op7.z1;
                    case op7.b2 /* 146 */:
                        return op7.A1;
                    case op7.c2 /* 147 */:
                        return op7.C1;
                    case op7.d2 /* 148 */:
                        return op7.S1;
                    case op7.e2 /* 149 */:
                        return op7.T1;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ short e(int i) {
        switch (i) {
            case 1:
                return (short) 0;
            case 2:
                return (short) 1;
            case 3:
                return (short) 2;
            case 4:
                return (short) 3;
            case 5:
                return (short) 4;
            case 6:
                return (short) 5;
            case 7:
                return (short) 6;
            case 8:
                return (short) 7;
            case 9:
                return (short) 8;
            case 10:
                return (short) 9;
            case 11:
                return (short) 10;
            case 12:
                return (short) 11;
            case 13:
                return (short) 12;
            case 14:
                return (short) 13;
            case 15:
                return (short) 14;
            case 16:
                return (short) 15;
            case 17:
                return (short) 16;
            case 18:
                return (short) 17;
            case 19:
                return (short) 18;
            case 20:
                return (short) 19;
            case 21:
                return (short) 20;
            case 22:
                return (short) 21;
            case 23:
                return (short) 22;
            case 24:
                return (short) 23;
            case 25:
                return (short) 24;
            case 26:
                return (short) 25;
            case 27:
                return (short) 26;
            case 28:
                return (short) 27;
            case 29:
                return (short) 28;
            case op7.S /* 30 */:
                return (short) 29;
            case 31:
                return (short) 30;
            case 32:
                return (short) 31;
            case 33:
                return (short) 32;
            case 34:
                return (short) 33;
            case 35:
                return (short) 34;
            case 36:
                return (short) 35;
            case 37:
                return (short) 36;
            case 38:
                return (short) 37;
            case 39:
                return (short) 38;
            case 40:
                return (short) 39;
            case 41:
                return (short) 40;
            case 42:
                return (short) 41;
            case 43:
                return (short) 42;
            case 44:
                return (short) 43;
            case 45:
                return (short) 44;
            case 46:
                return (short) 45;
            case 47:
                return (short) 46;
            case 48:
                return (short) 47;
            case 49:
                return (short) 48;
            case 50:
                return (short) 49;
            case op7.n0 /* 51 */:
                return (short) 50;
            case op7.o0 /* 52 */:
                return (short) 51;
            case op7.p0 /* 53 */:
                return (short) 52;
            case op7.q0 /* 54 */:
                return (short) 53;
            case op7.r0 /* 55 */:
                return (short) 54;
            case 56:
                return (short) 55;
            case op7.t0 /* 57 */:
                return (short) 56;
            case op7.u0 /* 58 */:
                return (short) 57;
            case op7.v0 /* 59 */:
                return (short) 58;
            case op7.w0 /* 60 */:
                return (short) 59;
            case op7.x0 /* 61 */:
                return (short) 60;
            case op7.y0 /* 62 */:
                return (short) 61;
            case op7.z0 /* 63 */:
                return (short) 62;
            case 64:
                return (short) 63;
            case 65:
                return (short) 64;
            case op7.C0 /* 66 */:
                return (short) 65;
            case op7.D0 /* 67 */:
                return (short) 66;
            case op7.E0 /* 68 */:
                return (short) 67;
            case op7.F0 /* 69 */:
                return (short) 68;
            case op7.G0 /* 70 */:
                return (short) 69;
            case op7.H0 /* 71 */:
                return (short) 70;
            case op7.I0 /* 72 */:
                return (short) 71;
            case op7.J0 /* 73 */:
                return (short) 72;
            case op7.K0 /* 74 */:
                return (short) 73;
            case op7.L0 /* 75 */:
                return (short) 74;
            case op7.M0 /* 76 */:
                return (short) 75;
            case op7.N0 /* 77 */:
                return (short) 76;
            case op7.O0 /* 78 */:
                return (short) 77;
            case op7.P0 /* 79 */:
                return (short) 78;
            case 80:
                return (short) 79;
            case op7.R0 /* 81 */:
                return (short) 90;
            case op7.S0 /* 82 */:
                return (short) 91;
            case op7.T0 /* 83 */:
                return (short) 102;
            case op7.U0 /* 84 */:
                return (short) 93;
            case op7.V0 /* 85 */:
                return (short) 94;
            case op7.W0 /* 86 */:
                return (short) 103;
            case op7.X0 /* 87 */:
                return (short) 96;
            case op7.Y0 /* 88 */:
                return (short) 97;
            case op7.Z0 /* 89 */:
                return (short) 98;
            case op7.a1 /* 90 */:
                return (short) 99;
            case op7.b1 /* 91 */:
                return (short) 100;
            case op7.c1 /* 92 */:
                return (short) 101;
            case op7.d1 /* 93 */:
                return (short) 104;
            case op7.e1 /* 94 */:
                return (short) 105;
            case op7.f1 /* 95 */:
                return (short) 106;
            case 96:
                return (short) 107;
            case op7.h1 /* 97 */:
                return (short) 108;
            case op7.i1 /* 98 */:
                return (short) 109;
            case op7.j1 /* 99 */:
                return (short) 110;
            case op7.k1 /* 100 */:
                return (short) 111;
            case 101:
                return (short) 112;
            case op7.m1 /* 102 */:
                return (short) 113;
            case op7.n1 /* 103 */:
                return (short) 114;
            case op7.o1 /* 104 */:
                return (short) 115;
            case op7.p1 /* 105 */:
                return (short) 116;
            case op7.q1 /* 106 */:
                return (short) 117;
            case op7.r1 /* 107 */:
                return (short) 118;
            case op7.s1 /* 108 */:
                return (short) 119;
            case op7.t1 /* 109 */:
                return (short) 120;
            case op7.u1 /* 110 */:
                return (short) 121;
            case op7.v1 /* 111 */:
                return (short) 122;
            case op7.w1 /* 112 */:
                return (short) 123;
            case op7.x1 /* 113 */:
                return (short) 124;
            case op7.y1 /* 114 */:
                return (short) 125;
            case op7.z1 /* 115 */:
                return (short) 145;
            case op7.A1 /* 116 */:
                return (short) 146;
            case op7.B1 /* 117 */:
                return (short) 126;
            case op7.C1 /* 118 */:
                return (short) 147;
            case op7.D1 /* 119 */:
                return (short) 127;
            case op7.E1 /* 120 */:
                return (short) 128;
            case 121:
                return (short) 129;
            case op7.F1 /* 122 */:
                return (short) 130;
            case op7.G1 /* 123 */:
                return (short) 131;
            case op7.H1 /* 124 */:
                return (short) 132;
            case op7.I1 /* 125 */:
                return (short) 133;
            case op7.J1 /* 126 */:
                return (short) 134;
            case op7.K1 /* 127 */:
                return (short) 135;
            case 128:
                return (short) 136;
            case op7.M1 /* 129 */:
                return (short) 137;
            case op7.N1 /* 130 */:
                return (short) 138;
            case op7.O1 /* 131 */:
                return (short) 139;
            case op7.P1 /* 132 */:
                return (short) 140;
            case op7.Q1 /* 133 */:
                return (short) 141;
            case 134:
                return (short) 142;
            case 135:
                return (short) 143;
            case op7.R1 /* 136 */:
                return (short) 144;
            case op7.S1 /* 137 */:
                return (short) 148;
            case op7.T1 /* 138 */:
                return (short) 149;
            default:
                throw null;
        }
    }

    public static float f(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f + f2));
    }

    public static int g(int i, int i2, int i3) {
        return c4e.b(i) + i2 + i3;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return c4e.b(i) + i2 + i3 + i4;
    }

    public static c61 i(int i, wqb wqbVar, Context context, boolean z) {
        c61 c61Var = new c61(wqbVar, context, z);
        c61Var.setRoundRadius(i);
        return c61Var;
    }

    public static vb4 j(int i, nz6 nz6Var) {
        bod bodVar = new bod(i);
        HashMap hashMap = (HashMap) nz6Var.c;
        if (hashMap == null) {
            hashMap = new HashMap();
            nz6Var.c = hashMap;
        }
        hashMap.put(gqd.class, bodVar);
        return new vb4((String) nz6Var.b, ((HashMap) nz6Var.c) == null ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(new HashMap((HashMap) nz6Var.c)));
    }

    public static String k(StringBuilder sb, String str, o98 o98Var) {
        sb.append(str);
        return o98Var.e(sb.toString());
    }

    public static StringBuilder l(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException m(Parcel parcel) {
        bpd.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap n(Class cls, fed fedVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, fedVar);
        return hashMap;
    }

    public static HashMap o(Class cls, dfd dfdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, dfdVar);
        return hashMap;
    }

    public static HashMap p(Class cls, bod bodVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, bodVar);
        return hashMap;
    }

    public static HashMap q(Class cls, crd crdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, crdVar);
        return hashMap;
    }

    public static fed r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new fed(i);
    }

    public static dfd s(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new dfd(i);
    }

    public static bod t(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new bod(i);
    }

    public static crd u(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new crd(i);
    }

    public static void v(mp4 mp4Var, y4c y4cVar) {
        y4cVar.g(new np4(mp4Var));
    }

    public static /* synthetic */ void w(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            a3.k((ExecutorService) autoCloseable);
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
            return;
        }
        if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
            return;
        }
        if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
            return;
        }
        if (autoCloseable instanceof DrmManagerClient) {
            ((DrmManagerClient) autoCloseable).release();
        } else if (autoCloseable instanceof ContentProviderClient) {
            ((ContentProviderClient) autoCloseable).release();
        } else {
            vr8.c();
        }
    }

    public static void x(String str, int i, d41 d41Var, wqb wqbVar) {
        d41Var.t(nd6.M0(i, str), wqbVar).j();
    }

    public static void y(HashMap hashMap) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }
}
