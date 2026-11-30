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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class yy4 extends nx0 {
    public static final /* synthetic */ int l1 = 0;

    public yy4(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.w0 = false;
        this.v0 = false;
        LinearLayout m = ks2.m(activity, 1);
        this.O = m;
        m49 m49Var = new m49(activity);
        m49Var.setAutoRepeat(true);
        m49Var.f(R.raw.utyan_gigagroup, ep7.E1, ep7.E1, null);
        m49Var.d();
        m.addView(m49Var, que.t(ep7.p2, ep7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        km8.v(textView, 1, 24.0f);
        km8.x(textView, pqb.j5, null, null, 2131749317);
        m.addView(textView, que.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, que.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                xy4 xy4Var = new xy4(activity);
                View view = new View(activity);
                xy4Var.a = view;
                int i4 = pqb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(gqb.f(i4, fArr));
                xy4Var.addView(view, que.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                xy4Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                me4.w(textView2, pqb.Ji, null, 1, 14.0f);
                xy4Var.addView(textView2, que.e(-2, -2, 17));
                xy4Var.setBackground(null);
                xy4Var.setText(sc6.M0(2131749318, null));
                view.setOnClickListener(new ix4(this, activity, eVar, b));
                m.addView(xy4Var, que.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                km8.x(textView3, pqb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                m.addView(textView3, que.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new vh3(this, (byte) 26));
                return;
            }
            LinearLayout m2 = ks2.m(activity, i);
            linearLayout.addView(m2, que.t(-2, -2, sc6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = pqb.r5;
            nrb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            nrb.X(textView4, i5, null);
            textView4.setGravity((sc6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(gl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(sc6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(sc6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(sc6.M0(2131749319, null));
            }
            if (sc6.a0) {
                m2.addView(textView4, que.o(-2, -2));
                m2.addView(imageView, que.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, que.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, que.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void F0();

    public void E0() {
    }
}
