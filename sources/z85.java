// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class z85 extends d01 {
    public static final /* synthetic */ int k1 = 0;

    public z85(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = jl4.m(activity, 1);
        this.Q = m;
        ti9 ti9Var = new ti9(activity);
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.utyan_gigagroup, q28.E1, q28.E1, null);
        ti9Var.d();
        m.addView(ti9Var, hyg.t(q28.p2, q28.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        g09.w(textView, 1, 24.0f);
        g09.y(textView, fqd.d5, null, null, 2131749213);
        m.addView(textView, hyg.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, hyg.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                y85 y85Var = new y85(activity);
                View view = new View(activity);
                y85Var.a = view;
                int i4 = fqd.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(xpd.f(i4, fArr));
                y85Var.addView(view, hyg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                y85Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                jl4.w(textView2, fqd.Bi, null, 1, 14.0f);
                y85Var.addView(textView2, hyg.e(-2, -2, 17));
                y85Var.setBackground(null);
                y85Var.setText(oo6.M0(2131749214, null));
                view.setOnClickListener(new k75(this, activity, eVar, b));
                m.addView(y85Var, hyg.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                g09.y(textView3, fqd.h5, null, null, 2131749219);
                textView3.setGravity(17);
                m.addView(textView3, hyg.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new s75(this, (byte) 1));
                return;
            }
            LinearLayout m2 = jl4.m(activity, i);
            linearLayout.addView(m2, hyg.t(-2, -2, oo6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = fqd.l5;
            hrd.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            hrd.X(textView4, i5, null);
            textView4.setGravity((oo6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(an.M(260.0f));
            if (i2 == 0) {
                textView4.setText(oo6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(oo6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(oo6.M0(2131749215, null));
            }
            if (oo6.a0) {
                m2.addView(textView4, hyg.o(-2, -2));
                m2.addView(imageView, hyg.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, hyg.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, hyg.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
