// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class vu8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, xw7.m1, xw7.n1, xw7.o1, xw7.p1, xw7.q1, xw7.r1, xw7.s1, xw7.t1, xw7.u1, xw7.v1, xw7.w1, xw7.x1, xw7.y1, xw7.z1, xw7.A1, xw7.B1, xw7.C1, xw7.D1, xw7.E1, xw7.F1, xw7.G1, 123, xw7.H1, xw7.I1, xw7.J1, xw7.K1, 128, xw7.M1, xw7.N1, xw7.O1, xw7.P1, xw7.Q1, xw7.R1, xw7.S1, 136, 137, xw7.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (bm.M(f) + i);
    }

    public static int D(up5 up5Var, float f, int i) {
        up5Var.getClass();
        return bm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - bm.M(f)) / i2;
    }

    public static /* synthetic */ int F(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] G(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static int a(ax axVar) {
        int boundLeft = axVar.getBoundLeft();
        int boundRight = axVar.getBoundRight();
        if (boundLeft < 0 || boundRight < 0 || boundRight < boundLeft) {
            return -1;
        }
        return boundRight - boundLeft;
    }

    public static /* synthetic */ Integer b(int i) {
        if (i == 0) {
            return null;
        }
        return Integer.valueOf(i - 1);
    }

    public static /* synthetic */ boolean c(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static double d(double d, double d2, double d3) {
        return (Math.cos(d) * d2) + d3;
    }

    public static float e(TextView textView, TextPaint textPaint) {
        return textPaint.measureText(textView.getText().toString());
    }

    public static float f(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int g(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - bm.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(up5 up5Var, float f, int i) {
        up5Var.getClass();
        return i - bm.M(f);
    }

    public static ry0 j(Activity activity, boolean z, int i, k0c k0cVar) {
        ry0 ry0Var = new ry0(i, k0cVar, activity, z);
        ry0Var.F();
        return ry0Var;
    }

    public static qu2 k(String str, int i, int i2, int i3, wu2 wu2Var) {
        pu2 e = xr1.e();
        e.b = str;
        e.w(i);
        e.x(i2, i3);
        return e.v(wu2Var);
    }

    public static qu2 l(String str, String str2, int i, wu2 wu2Var) {
        pu2 e = xr1.e();
        e.b = str;
        e.c = str2;
        e.w(i);
        return e.v(wu2Var);
    }

    public static TextView m(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static String n(long j, String str, String str2) {
        return str + j + str2;
    }

    public static StringBuilder o(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void q(int i, String str, String str2) {
        rtd.f(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        zf4.b(sb.toString());
    }

    public static void s(qm0 qm0Var, float f, float f2) {
        qm0Var.s(f);
        qm0Var.r(bm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, a73 a73Var, long j) {
        viewPropertyAnimator.setInterpolator(a73Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, k0c k0cVar, TLRPC.TL_error tL_error, boolean z) {
        new j41(frameLayout, k0cVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(bm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, k0c k0cVar, String str, int i2) {
        r1c.X(textView, i, k0cVar);
        textView.setText(wi6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, vd vdVar) {
        alertDialog$Builder.g(wi6.M0(i, str), vdVar);
        alertDialog$Builder.o();
    }
}
