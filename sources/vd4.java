// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class vd4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(tv5 tv5Var, boolean z) {
        ((View) tv5Var).setVisibility(z ? 4 : 0);
    }

    public static sc3 b(rn6 rn6Var, Context context, boolean z) {
        da9 u = xp5.u(rn6Var);
        da9 da9Var = da9.e;
        da9 da9Var2 = sc3.w;
        return new sc3(sc3.k(context, R.raw.vertex_shader_transformation_es2, da9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), xp5.q(u), xp5.q(da9Var), z);
    }

    public static int c(int i) {
        int[] G = qm8.G(jq7.J1);
        if (i < 0 || i >= G.length) {
            return 0;
        }
        return G[i];
    }

    public static final boolean d(int i) {
        return i == 3 || i == 4;
    }

    public static int e(float f, int i) {
        return Math.round(Math.max(0.0f, Math.min(1.0f, f)) * i);
    }

    public static /* synthetic */ String f(int i) {
        switch (i) {
            case 1:
                return "Blues";
            case 2:
                return "Classic Rock";
            case 3:
                return "Country";
            case 4:
                return "Dance";
            case 5:
                return "Disco";
            case 6:
                return "Funk";
            case 7:
                return "Grunge";
            case 8:
                return "Hip-Hop";
            case 9:
                return "Jazz";
            case 10:
                return "Metal";
            case 11:
                return "New Age";
            case 12:
                return "Oldies";
            case 13:
                return "Other";
            case 14:
                return "Pop";
            case 15:
                return "R&B";
            case 16:
                return "Rap";
            case 17:
                return "Reggae";
            case 18:
                return "Rock";
            case 19:
                return "Techno";
            case 20:
                return "Industrial";
            case 21:
                return "Alternative";
            case 22:
                return "Ska";
            case 23:
                return "Death Metal";
            case 24:
                return "Pranks";
            case 25:
                return "Soundtrack";
            case 26:
                return "Euro-Techno";
            case 27:
                return "Ambient";
            case 28:
                return "Trip-Hop";
            case 29:
                return "Vocal";
            case jq7.S /* 30 */:
                return "Jazz+Funk";
            case 31:
                return "Fusion";
            case 32:
                return "Trance";
            case 33:
                return "Classical";
            case 34:
                return "Instrumental";
            case 35:
                return "Acid";
            case 36:
                return "House";
            case 37:
                return "Game";
            case 38:
                return "Sound Clip";
            case 39:
                return "Gospel";
            case 40:
                return "Noise";
            case 41:
                return "AlternRock";
            case 42:
                return "Bass";
            case 43:
                return "Soul";
            case 44:
                return "Punk";
            case 45:
                return "Space";
            case 46:
                return "Meditative";
            case 47:
                return "Instrumental Pop";
            case 48:
                return "Instrumental Rock";
            case 49:
                return "Ethnic";
            case 50:
                return "Gothic";
            case jq7.n0 /* 51 */:
                return "Darkwave";
            case jq7.o0 /* 52 */:
                return "Techno-Industrial";
            case jq7.p0 /* 53 */:
                return "Electronic";
            case jq7.q0 /* 54 */:
                return "Pop-Folk";
            case jq7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case jq7.t0 /* 57 */:
                return "Southern Rock";
            case jq7.u0 /* 58 */:
                return "Comedy";
            case jq7.v0 /* 59 */:
                return "Cult";
            case jq7.w0 /* 60 */:
                return "Gangsta";
            case jq7.x0 /* 61 */:
                return "Top 40";
            case jq7.y0 /* 62 */:
                return "Christian Rap";
            case jq7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case jq7.C0 /* 66 */:
                return "Cabaret";
            case jq7.D0 /* 67 */:
                return "New Wave";
            case jq7.E0 /* 68 */:
                return "Psychadelic";
            case jq7.F0 /* 69 */:
                return "Rave";
            case jq7.G0 /* 70 */:
                return "Showtunes";
            case jq7.H0 /* 71 */:
                return "Trailer";
            case jq7.I0 /* 72 */:
                return "Lo-Fi";
            case jq7.J0 /* 73 */:
                return "Tribal";
            case jq7.K0 /* 74 */:
                return "Acid Punk";
            case jq7.L0 /* 75 */:
                return "Acid Jazz";
            case jq7.M0 /* 76 */:
                return "Polka";
            case jq7.N0 /* 77 */:
                return "Retro";
            case jq7.O0 /* 78 */:
                return "Musical";
            case jq7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case jq7.R0 /* 81 */:
                return "Folk";
            case jq7.S0 /* 82 */:
                return "Folk-Rock";
            case jq7.T0 /* 83 */:
                return "National Folk";
            case jq7.U0 /* 84 */:
                return "Swing";
            case jq7.V0 /* 85 */:
                return "Fast Fusion";
            case jq7.W0 /* 86 */:
                return "Bebop";
            case jq7.X0 /* 87 */:
                return "Latin";
            case jq7.Y0 /* 88 */:
                return "Revival";
            case jq7.Z0 /* 89 */:
                return "Celtic";
            case jq7.a1 /* 90 */:
                return "Bluegrass";
            case jq7.b1 /* 91 */:
                return "Avantgarde";
            case jq7.c1 /* 92 */:
                return "Gothic Rock";
            case jq7.d1 /* 93 */:
                return "Progressive Rock";
            case jq7.e1 /* 94 */:
                return "Psychedelic Rock";
            case jq7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case jq7.h1 /* 97 */:
                return "Big Band";
            case jq7.i1 /* 98 */:
                return "Chorus";
            case jq7.j1 /* 99 */:
                return "Easy Listening";
            case jq7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case jq7.m1 /* 102 */:
                return "Speech";
            case jq7.n1 /* 103 */:
                return "Chanson";
            case jq7.o1 /* 104 */:
                return "Opera";
            case jq7.p1 /* 105 */:
                return "Chamber Music";
            case jq7.q1 /* 106 */:
                return "Sonata";
            case jq7.r1 /* 107 */:
                return "Symphony";
            case jq7.s1 /* 108 */:
                return "Booty Bass";
            case jq7.t1 /* 109 */:
                return "Primus";
            case jq7.u1 /* 110 */:
                return "Porn Groove";
            case jq7.v1 /* 111 */:
                return "Satire";
            case jq7.w1 /* 112 */:
                return "Slow Jam";
            case jq7.x1 /* 113 */:
                return "Club";
            case jq7.y1 /* 114 */:
                return "Tango";
            case jq7.z1 /* 115 */:
                return "Samba";
            case jq7.A1 /* 116 */:
                return "Folklore";
            case jq7.B1 /* 117 */:
                return "Ballad";
            case jq7.C1 /* 118 */:
                return "Power Ballad";
            case jq7.D1 /* 119 */:
                return "Rhythmic Soul";
            case jq7.E1 /* 120 */:
                return "Freestyle";
            case jq7.F1 /* 121 */:
                return "Duet";
            case jq7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case jq7.H1 /* 124 */:
                return "A capella";
            case jq7.I1 /* 125 */:
                return "Euro-House";
            case jq7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static /* synthetic */ int h(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int i(fl4 fl4Var, int i) {
        return fl4Var.c(fl4Var.getMeasuredWidth()) + i;
    }

    public static int j(Float f, float f2) {
        return pm.M(f.floatValue() * f2);
    }

    public static /* synthetic */ long k(long j, long j2) {
        long j3 = j + j2;
        if (((j2 ^ j) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException();
    }

    public static Bundle l(int i, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        bundle.putInt(str2, i);
        return bundle;
    }

    public static ImageView m(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        return imageView;
    }

    public static LinearLayout n(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static Object o(int i, ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - i);
    }

    public static String p(int i, int i2, String str) {
        return i + str + i2;
    }

    public static String q(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String r(String str, String str2) {
        return str + str2;
    }

    public static String s(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder t(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ void u() {
    }

    public static void v(float f, int i, int i2, TextView textView, String str) {
        textView.setText(md6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void w(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void x(TextView textView, int i, ave aveVar, int i2, float f) {
        fwe.X(textView, i, aveVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(pm.o());
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }
}
