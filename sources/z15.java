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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class z15 extends qy0 {
    public static final /* synthetic */ int h1 = 0;

    public z15(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = gu2.l(activity, 1);
        this.N = l;
        g99 g99Var = new g99(activity);
        g99Var.setAutoRepeat(true);
        g99Var.f(R.raw.utyan_gigagroup, yt7.E1, yt7.E1, null);
        g99Var.d();
        l.addView(g99Var, n0f.t(yt7.p2, yt7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        er8.v(textView, 1, 24.0f);
        er8.x(textView, svb.j5, null, null, 2131749318);
        l.addView(textView, n0f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, n0f.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                y15 y15Var = new y15(activity);
                View view = new View(activity);
                y15Var.a = view;
                int i4 = svb.Di;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(jvb.f(i4, fArr));
                y15Var.addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                y15Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                xg4.w(textView2, svb.Hi, null, 1, 14.0f);
                y15Var.addView(textView2, n0f.e(-2, -2, 17));
                y15Var.setBackground(null);
                y15Var.setText(fg6.M0(2131749319, null));
                view.setOnClickListener(new j05(this, activity, eVar, b));
                l.addView(y15Var, n0f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                er8.x(textView3, svb.n5, null, null, 2131749324);
                textView3.setGravity(17);
                l.addView(textView3, n0f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new qj3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = gu2.l(activity, i);
            linearLayout.addView(l2, n0f.t(-2, -2, fg6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = svb.r5;
            qwb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            qwb.X(textView4, i5, null);
            textView4.setGravity((fg6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(ul.M(260.0f));
            if (i2 == 0) {
                textView4.setText(fg6.M0(2131749322, null));
            } else if (i2 == 1) {
                textView4.setText(fg6.M0(2131749321, null));
            } else if (i2 == 2) {
                textView4.setText(fg6.M0(2131749320, null));
            }
            if (fg6.a0) {
                l2.addView(textView4, n0f.o(-2, -2));
                l2.addView(imageView, n0f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, n0f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, n0f.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
