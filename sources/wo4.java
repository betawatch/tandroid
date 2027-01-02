// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wo4 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String K0;
    public static final String L0;
    public static final String M0;
    public static final String N0;
    public static final String O0;
    public static final wo4 Z = new wo4(new vo4());
    public static final String a0 = "0";
    public static final String b0 = "1";
    public static final String c0 = "2";
    public static final String d0 = "3";
    public static final String e0 = "4";
    public static final String f0 = "5";
    public static final String g0 = "6";
    public static final String h0 = "7";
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
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final float F;
    public final int G;
    public final boolean H;
    public final float I;
    public final byte[] J;
    public final int K;
    public final nl2 L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public int Y;
    public final String a;
    public final String b;
    public final xp5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final tg7 m;
    public final String n;
    public boolean o;
    public long p;
    public int q;
    public String r;
    public final String s;
    public final String t;
    public final int u;
    public final int v;
    public final List w;
    public final xr3 x;
    public final long y;
    public final boolean z;

    static {
        String str = ojf.a;
        i0 = "9";
        j0 = "a";
        k0 = "b";
        l0 = "c";
        m0 = "d";
        n0 = "e";
        o0 = "f";
        p0 = "g";
        q0 = "h";
        r0 = "i";
        s0 = "j";
        t0 = "k";
        u0 = "l";
        v0 = "m";
        w0 = "n";
        x0 = "o";
        y0 = "p";
        z0 = "q";
        A0 = "r";
        B0 = "s";
        C0 = "t";
        D0 = "u";
        E0 = "v";
        F0 = "w";
        G0 = "x";
        H0 = "y";
        I0 = "z";
        J0 = "10";
        K0 = "11";
        L0 = "12";
        M0 = "13";
        N0 = "14";
        O0 = "15";
    }

    public wo4(vo4 vo4Var) {
        boolean z;
        String str;
        this.a = vo4Var.a;
        String Y = ojf.Y(vo4Var.d);
        this.d = Y;
        if (vo4Var.c.isEmpty() && vo4Var.b != null) {
            this.c = xp5.u(new h06(Y, vo4Var.b));
            this.b = vo4Var.b;
        } else if (vo4Var.c.isEmpty() || vo4Var.b != null) {
            if (!vo4Var.c.isEmpty() || vo4Var.b != null) {
                for (int i = 0; i < vo4Var.c.size(); i++) {
                    if (!((h06) vo4Var.c.get(i)).b.equals(vo4Var.b)) {
                    }
                }
                z = false;
                d7i.q(z);
                this.c = vo4Var.c;
                this.b = vo4Var.b;
            }
            z = true;
            d7i.q(z);
            this.c = vo4Var.c;
            this.b = vo4Var.b;
        } else {
            xp5 xp5Var = vo4Var.c;
            this.c = xp5Var;
            int size = xp5Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((h06) xp5Var.get(0)).b;
                    break;
                }
                Object obj = xp5Var.get(i2);
                i2++;
                h06 h06Var = (h06) obj;
                if (TextUtils.equals(h06Var.a, Y)) {
                    str = h06Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = vo4Var.e;
        d7i.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", vo4Var.h == 0 || (vo4Var.f & 32768) != 0);
        this.f = vo4Var.f;
        this.g = vo4Var.g;
        this.h = vo4Var.h;
        int i3 = vo4Var.i;
        this.i = i3;
        int i4 = vo4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = vo4Var.k;
        this.m = vo4Var.l;
        this.n = vo4Var.m;
        this.o = vo4Var.n;
        this.p = vo4Var.o;
        this.q = vo4Var.q;
        this.r = vo4Var.p;
        this.s = vo4Var.r;
        this.t = vo4Var.s;
        this.u = vo4Var.t;
        this.v = vo4Var.u;
        List list = vo4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        xr3 xr3Var = vo4Var.w;
        this.x = xr3Var;
        this.y = vo4Var.x;
        this.z = vo4Var.y;
        this.A = vo4Var.z;
        this.B = vo4Var.A;
        this.C = vo4Var.B;
        this.D = vo4Var.C;
        this.E = vo4Var.D;
        this.F = vo4Var.E;
        int i5 = vo4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = vo4Var.G;
        float f = vo4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = vo4Var.I;
        this.K = vo4Var.J;
        this.L = vo4Var.K;
        this.M = vo4Var.L;
        int i6 = vo4Var.M;
        this.N = i6;
        int i7 = vo4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                fce.b(nbi.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = vo4Var.O;
        this.Q = vo4Var.P;
        int i8 = vo4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = vo4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = vo4Var.S;
        this.U = vo4Var.T;
        this.V = vo4Var.U;
        this.W = vo4Var.V;
        int i10 = vo4Var.W;
        if (i10 != 0 || xr3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String d(wo4 wo4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (wo4Var == null) {
            return "null";
        }
        int i2 = wo4Var.e;
        xp5 xp5Var = wo4Var.c;
        String str3 = wo4Var.d;
        int i3 = wo4Var.P;
        int i4 = wo4Var.O;
        int i5 = wo4Var.N;
        int i6 = wo4Var.M;
        int i7 = wo4Var.G;
        float f3 = wo4Var.F;
        int i8 = wo4Var.C;
        nl2 nl2Var = wo4Var.L;
        float f4 = wo4Var.I;
        int i9 = wo4Var.E;
        int i10 = wo4Var.D;
        int i11 = wo4Var.B;
        int i12 = wo4Var.A;
        xr3 xr3Var = wo4Var.x;
        String str4 = wo4Var.l;
        float f5 = wo4Var.g;
        int i13 = wo4Var.k;
        String str5 = wo4Var.n;
        String str6 = wo4Var.s;
        int i14 = wo4Var.f;
        se3 se3Var = new se3(String.valueOf(','));
        StringBuilder t = vd4.t("id=");
        t.append(wo4Var.a);
        t.append(", mimeType=");
        t.append(wo4Var.t);
        if (str6 != null) {
            t.append(", container=");
            t.append(str6);
        }
        if (str5 != null) {
            t.append(", primaryGroupId=");
            t.append(str5);
        }
        if (i13 != -1) {
            t.append(", bitrate=");
            t.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            t.append(", selectionPriority=");
            t.append(f5);
        }
        if (str4 != null) {
            t.append(", codecs=");
            t.append(str4);
        }
        if (xr3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < xr3Var.d) {
                UUID uuid = xr3Var.a[i15].b;
                if (uuid.equals(q61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(q61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(q61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(q61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(q61.b)) {
                    linkedHashSet.add("universal");
                } else {
                    f2 = f6;
                    linkedHashSet.add("unknown (" + uuid + ")");
                    i15++;
                    f6 = f2;
                }
                f2 = f6;
                i15++;
                f6 = f2;
            }
            f = f6;
            c = 0;
            t.append(", drm=[");
            se3Var.U(t, linkedHashSet.iterator());
            t.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            t.append(", res=");
            t.append(i12);
            t.append("x");
            t.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            t.append(", decRes=");
            t.append(i10);
            t.append("x");
            t.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            t.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str7 = ojf.a;
            t.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (nl2Var != null) {
            int i16 = nl2Var.f;
            int i17 = nl2Var.e;
            if ((i17 != -1 && i16 != -1) || nl2Var.f()) {
                t.append(", color=");
                if (nl2Var.f()) {
                    String c2 = nl2.c(nl2Var.a);
                    String b = nl2.b(nl2Var.b);
                    String e = nl2.e(nl2Var.c);
                    String str8 = ojf.a;
                    Locale locale = Locale.US;
                    str2 = b50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                t.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : vd4.p(i17, i16, "/")));
            }
        }
        if (i8 != -1) {
            t.append(", pixelFormat=");
            t.append(i8);
        }
        if (f3 != f) {
            t.append(", fps=");
            t.append(f3);
        }
        if (i7 != 0) {
            t.append(", rotation=");
            t.append(i7);
        }
        if (wo4Var.H) {
            t.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            t.append(", maxSubLayers=");
            t.append(i6);
        }
        if (i5 != -1) {
            t.append(", channels=");
            t.append(i5);
        }
        if (i4 != -1) {
            t.append(", channel_mask=");
            t.append(i4);
        }
        if (i3 != -1) {
            t.append(", sample_rate=");
            t.append(i3);
        }
        if (str3 != null) {
            t.append(", language=");
            t.append(str3);
        }
        if (!xp5Var.isEmpty()) {
            t.append(", labels=[");
            se3Var.U(t, z2i.b(xp5Var, new p41((byte) 7)).iterator());
            t.append("]");
        }
        if (i2 != 0) {
            t.append(", selectionFlags=[");
            String str9 = ojf.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add(CallAudioDevice.NAME_AUTO);
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            se3Var.U(t, arrayList.iterator());
            t.append("]");
        }
        if (i14 != 0) {
            t.append(", roleFlags=[");
            String str10 = ojf.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & TLObject.FLAG_12) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & TLObject.FLAG_13) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & TLObject.FLAG_14) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            se3Var.U(t, arrayList2.iterator());
            t.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            t.append(", auxiliaryTrackType=");
            int i18 = wo4Var.h;
            String str11 = ojf.a;
            if (i18 == 0) {
                str = "undefined";
            } else if (i18 == 1) {
                str = "original";
            } else if (i18 == 2) {
                str = "depth-linear";
            } else if (i18 == 3) {
                str = "depth-inverse";
            } else {
                if (i18 != 4) {
                    fce.b("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            t.append(str);
        }
        return t.toString();
    }

    public final vo4 a() {
        vo4 vo4Var = new vo4();
        vo4Var.a = this.a;
        vo4Var.b = this.b;
        vo4Var.c = this.c;
        vo4Var.d = this.d;
        vo4Var.e = this.e;
        vo4Var.f = this.f;
        vo4Var.g = this.g;
        vo4Var.i = this.i;
        vo4Var.j = this.j;
        vo4Var.k = this.l;
        vo4Var.l = this.m;
        vo4Var.m = this.n;
        vo4Var.r = this.s;
        vo4Var.s = this.t;
        vo4Var.t = this.u;
        vo4Var.u = this.v;
        vo4Var.v = this.w;
        vo4Var.w = this.x;
        vo4Var.x = this.y;
        vo4Var.y = this.z;
        vo4Var.z = this.A;
        vo4Var.A = this.B;
        vo4Var.B = this.C;
        vo4Var.C = this.D;
        vo4Var.D = this.E;
        vo4Var.E = this.F;
        vo4Var.F = this.G;
        vo4Var.G = this.H;
        vo4Var.H = this.I;
        vo4Var.I = this.J;
        vo4Var.J = this.K;
        vo4Var.K = this.L;
        vo4Var.L = this.M;
        vo4Var.M = this.N;
        vo4Var.N = this.O;
        vo4Var.O = this.P;
        vo4Var.P = this.Q;
        vo4Var.Q = this.R;
        vo4Var.R = this.S;
        vo4Var.S = this.T;
        vo4Var.T = this.U;
        vo4Var.U = this.V;
        vo4Var.V = this.W;
        vo4Var.W = this.X;
        vo4Var.n = this.o;
        vo4Var.o = this.p;
        vo4Var.q = this.q;
        vo4Var.p = this.r;
        return vo4Var;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 == -1 || (i = this.B) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(wo4 wo4Var) {
        List list = this.w;
        if (list.size() != wo4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) wo4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final wo4 e(wo4 wo4Var) {
        String str;
        xp5 xp5Var;
        String str2;
        int i;
        float f;
        if (this == wo4Var) {
            return this;
        }
        int h = ch7.h(this.t);
        String str3 = wo4Var.a;
        float f2 = wo4Var.g;
        int i2 = wo4Var.V;
        int i3 = wo4Var.W;
        String str4 = wo4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        xp5 xp5Var2 = (!wo4Var.c.isEmpty() ? wo4Var : this).c;
        if ((h != 3 && h != 1) || (str = wo4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = wo4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = wo4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = ojf.y(h, wo4Var.l);
            if (ojf.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = wo4Var.n;
        }
        tg7 tg7Var = wo4Var.m;
        tg7 tg7Var2 = this.m;
        if (tg7Var2 != null) {
            tg7Var = tg7Var2.b(tg7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            xp5Var = xp5Var2;
            if (h == 2) {
                f3 = wo4Var.F;
            }
        } else {
            xp5Var = xp5Var2;
        }
        int i6 = this.e | wo4Var.e;
        int i7 = this.f | wo4Var.f;
        xr3 xr3Var = wo4Var.x;
        ArrayList arrayList = new ArrayList();
        if (xr3Var != null) {
            String str7 = xr3Var.c;
            wr3[] wr3VarArr = xr3Var.a;
            int length = wr3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                wr3 wr3Var = wr3VarArr[i9];
                int i10 = length;
                if (wr3Var.e != null) {
                    arrayList.add(wr3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        xr3 xr3Var2 = this.x;
        if (xr3Var2 != null) {
            if (str2 == null) {
                str2 = xr3Var2.c;
            }
            int size = arrayList.size();
            wr3[] wr3VarArr2 = xr3Var2.a;
            String str8 = str2;
            int length2 = wr3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                wr3 wr3Var2 = wr3VarArr2[i12];
                int i13 = length2;
                if (wr3Var2.e != null) {
                    UUID uuid = wr3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(wr3Var2);
                            break;
                        }
                        i = size;
                        if (!((wr3) arrayList.get(i14)).b.equals(uuid)) {
                            i14++;
                            size = i;
                        }
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        xr3 xr3Var3 = arrayList.isEmpty() ? null : new xr3(str2, arrayList);
        vo4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = xp5.q(xp5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = tg7Var;
        a.m = str6;
        a.w = xr3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new wo4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || wo4.class != obj.getClass()) {
            return false;
        }
        wo4 wo4Var = (wo4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = wo4Var.Y) == 0 || i2 == i) && this.e == wo4Var.e && this.f == wo4Var.f && this.h == wo4Var.h && this.i == wo4Var.i && this.j == wo4Var.j && this.u == wo4Var.u && this.y == wo4Var.y && this.A == wo4Var.A && this.B == wo4Var.B && this.C == wo4Var.C && this.D == wo4Var.D && this.E == wo4Var.E && this.G == wo4Var.G && this.H == wo4Var.H && this.K == wo4Var.K && this.M == wo4Var.M && this.N == wo4Var.N && this.O == wo4Var.O && this.P == wo4Var.P && this.Q == wo4Var.Q && this.R == wo4Var.R && this.S == wo4Var.S && this.T == wo4Var.T && this.V == wo4Var.V && this.W == wo4Var.W && this.X == wo4Var.X && Float.compare(this.F, wo4Var.F) == 0 && Float.compare(this.g, wo4Var.g) == 0 && Float.compare(this.I, wo4Var.I) == 0 && Objects.equals(this.a, wo4Var.a) && Objects.equals(this.b, wo4Var.b) && this.c.equals(wo4Var.c) && Objects.equals(this.l, wo4Var.l) && Objects.equals(this.n, wo4Var.n) && Objects.equals(this.s, wo4Var.s) && Objects.equals(this.t, wo4Var.t) && Objects.equals(this.d, wo4Var.d) && Arrays.equals(this.J, wo4Var.J) && Objects.equals(this.m, wo4Var.m) && Objects.equals(this.L, wo4Var.L) && Objects.equals(this.x, wo4Var.x) && c(wo4Var);
    }

    public final int hashCode() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int floatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int hashCode3 = (floatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        tg7 tg7Var = this.m;
        int hashCode4 = (hashCode3 + (tg7Var == null ? 0 : tg7Var.hashCode())) * 961;
        String str5 = this.n;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.t;
        int floatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.I) + ((((((Float.floatToIntBits(this.F) + ((((((((((((((((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.u) * 31) + ((int) this.y)) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31)) * 31) + this.G) * 31) + (this.H ? 1 : 0)) * 31)) * 31) + this.K) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.Q) * 31) + this.R) * 31) + this.S) * 31) + this.T) * 31) + this.V) * 31) + this.W) * 31) + this.X;
        this.Y = floatToIntBits2;
        return floatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.A);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.F);
        sb.append(", ");
        sb.append(this.L);
        sb.append("], [");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(", ");
        return dja.k(sb, this.P, "])");
    }
}
