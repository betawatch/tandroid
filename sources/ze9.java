// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ze9 extends d01 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final ti9 p1;
    public boolean q1;
    public int r1;

    public ze9(Context context, String str, String str2, String str3, boolean z) {
        super(1, (bqd) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        byte b = 5;
        w61 w61Var = new w61(context, b);
        w61Var.setScaleType(ImageView.ScaleType.FIT_XY);
        w61Var.setOutlineProvider(new sk((byte) 10));
        w61Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(ca4.a, mb4.c);
            hashMap.put(ca4.c, 0);
            imd imdVar = new imd((byte) 0);
            bitmap = imdVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = imdVar.e;
        } catch (Exception e) {
            lk4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        w61Var.setImageBitmap(bitmap);
        ti9 ti9Var = new ti9(context);
        this.p1 = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ti9Var.setBackgroundColor(-1);
        ye9 ye9Var = new ye9(this, context, w61Var);
        ye9Var.addView(w61Var, hyg.c(-1.0f, -1));
        ye9Var.addView(ti9Var, hyg.e(60, 60, 17));
        linearLayout.addView(ye9Var, hyg.t(q28.w3, q28.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, hyg.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(oo6.M0(2131745004, null));
        textView2.setOnClickListener(new o59(this, context, (byte) 4));
        linearLayout.addView(textView2, hyg.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(oo6.M0(2131745014, null));
            textView3.setOnClickListener(new o59(str2, context, b));
            linearLayout.addView(textView3, hyg.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.Q = scrollView;
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int i = fqd.Bi;
            int u0 = fqd.u0(i, this.K0) * 31;
            int i2 = fqd.xi;
            int u02 = (fqd.u0(i2, this.K0) * 17) + u0;
            int i3 = fqd.zi;
            int u03 = (fqd.u0(i3, this.K0) * 13) + u02;
            int i4 = fqd.c6;
            int u04 = (fqd.u0(i4, this.K0) * 7) + u03;
            int i5 = fqd.s6;
            int u05 = (fqd.u0(i5, this.K0) * 5) + u04;
            int i6 = fqd.A6;
            int u06 = (fqd.u0(i6, this.K0) * 3) + u05;
            int i7 = fqd.b5;
            int u07 = u06 + fqd.u0(i7, this.K0);
            if (this.q1 && u07 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u07;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(fqd.u0(i, this.K0));
                fqd.G1(textView.getBackground(), fqd.u0(i2, this.K0), false);
                fqd.G1(textView.getBackground(), fqd.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(fqd.u0(i2, this.K0));
                fqd.G1(textView2.getBackground(), fr2.p(fqd.u0(i2, this.K0), Math.min(q28.d4, Color.alpha(fqd.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(fqd.u0(i5, this.K0));
            }
            vz0 vz0Var = this.n0;
            if (vz0Var != null) {
                vz0Var.setTextColor(fqd.u0(i6, this.K0));
            }
            p0(fqd.u0(i7, this.K0));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = fqd.u0(fqd.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = an.M(24.0f);
        int i = fqd.xi;
        int u02 = fqd.u0(i, this.K0);
        int u03 = fqd.u0(fqd.zi, this.K0);
        textView.setBackground(fqd.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(fqd.u0(i, this.K0));
            textView2.setBackground(fqd.d0(fr2.p(fqd.u0(i, this.K0), Math.min(q28.d4, Color.alpha(fqd.u0(fqd.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = fqd.s6;
        int u04 = fqd.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(fqd.u0(i2, this.K0));
        vz0 vz0Var = this.n0;
        if (vz0Var != null) {
            vz0Var.setTextColor(fqd.u0(fqd.A6, this.K0));
        }
        p0(fqd.u0(fqd.b5, this.K0));
    }

    public final void z0() {
        ti9 ti9Var = this.p1;
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.qr_code_logo, 60, 60, null);
        ti9Var.d();
    }
}
