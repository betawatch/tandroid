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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class vs8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, yv7.m1, yv7.n1, yv7.o1, yv7.p1, yv7.q1, yv7.r1, yv7.s1, yv7.t1, yv7.u1, yv7.v1, yv7.w1, yv7.x1, yv7.y1, yv7.z1, yv7.A1, yv7.B1, yv7.C1, yv7.D1, yv7.E1, yv7.F1, yv7.G1, 123, yv7.H1, yv7.I1, yv7.J1, yv7.K1, 128, yv7.M1, yv7.N1, yv7.O1, yv7.P1, yv7.Q1, yv7.R1, yv7.S1, 136, 137, yv7.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (nm.M(f) + i);
    }

    public static int D(kp5 kp5Var, float f, int i) {
        kp5Var.getClass();
        return nm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - nm.M(f)) / i2;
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

    public static int a(mx mxVar) {
        int boundLeft = mxVar.getBoundLeft();
        int boundRight = mxVar.getBoundRight();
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
        return View.MeasureSpec.makeMeasureSpec(i - nm.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(kp5 kp5Var, float f, int i) {
        kp5Var.getClass();
        return i - nm.M(f);
    }

    public static dz0 j(Activity activity, boolean z, int i, wie wieVar) {
        dz0 dz0Var = new dz0(i, wieVar, activity, z);
        dz0Var.D();
        return dz0Var;
    }

    public static fu2 k(int i, int i2, int i3, bl2 bl2Var, String str) {
        eu2 b = du2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(bl2Var);
    }

    public static fu2 l(String str, String str2, int i, bl2 bl2Var) {
        eu2 b = du2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(bl2Var);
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
        cdg.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        tg4.b(sb.toString());
    }

    public static void s(in0 in0Var, float f, float f2) {
        in0Var.s(f);
        in0Var.r(nm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, h63 h63Var, long j) {
        viewPropertyAnimator.setInterpolator(h63Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, wie wieVar, TLRPC.TL_error tL_error, boolean z) {
        new u41(frameLayout, wieVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(nm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, wie wieVar, String str, int i2) {
        cke.X(textView, i, wieVar);
        textView.setText(ki6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, re reVar) {
        alertDialog$Builder.g(ki6.M0(i, str), reVar);
        alertDialog$Builder.o();
    }
}
