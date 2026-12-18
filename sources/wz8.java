// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class wz8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, v18.m1, v18.n1, v18.o1, v18.p1, v18.q1, v18.r1, v18.s1, v18.t1, v18.u1, v18.v1, v18.w1, v18.x1, v18.y1, v18.z1, v18.A1, v18.B1, v18.C1, v18.D1, v18.E1, v18.F1, v18.G1, 123, v18.H1, v18.I1, v18.J1, v18.K1, 128, v18.M1, v18.N1, v18.O1, v18.P1, v18.Q1, v18.R1, v18.S1, 136, 137, v18.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (cm.M(f) + i);
    }

    public static int D(bu5 bu5Var, float f, int i) {
        bu5Var.getClass();
        return cm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - cm.M(f)) / i2;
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

    public static int a(cx cxVar) {
        int boundLeft = cxVar.getBoundLeft();
        int boundRight = cxVar.getBoundRight();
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

    public static float e(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int f(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - cm.M(f), i2);
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int h(bu5 bu5Var, float f, int i) {
        bu5Var.getClass();
        return i - cm.M(f);
    }

    public static jz0 i(Activity activity, boolean z, int i, f6c f6cVar) {
        jz0 jz0Var = new jz0(i, f6cVar, activity, z);
        jz0Var.D();
        return jz0Var;
    }

    public static zv2 j(String str, int i, int i2, int i3, fw2 fw2Var) {
        yv2 b = xv2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(fw2Var);
    }

    public static zv2 k(String str, String str2, int i, fw2 fw2Var) {
        yv2 b = xv2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(fw2Var);
    }

    public static TextView l(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static TextView m(LinearLayout linearLayout, TextView textView, LinearLayout.LayoutParams layoutParams, Context context) {
        linearLayout.addView(textView, layoutParams);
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
        v0e.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        pj4.b(sb.toString());
    }

    public static void s(hn0 hn0Var, float f, float f2) {
        hn0Var.s(f);
        hn0Var.r(cm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, i83 i83Var, long j) {
        viewPropertyAnimator.setInterpolator(i83Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, f6c f6cVar, TLRPC.TL_error tL_error, boolean z) {
        new d51(frameLayout, f6cVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(cm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, f6c f6cVar, String str, int i2) {
        m7c.X(textView, i, f6cVar);
        textView.setText(on6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, wd wdVar) {
        alertDialog$Builder.g(on6.M0(i, str), wdVar);
        alertDialog$Builder.o();
    }
}
