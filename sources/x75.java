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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class x75 extends jz0 {
    public static final /* synthetic */ int k1 = 0;

    public x75(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = nk4.m(activity, 1);
        this.Q = m;
        ei9 ei9Var = new ei9(activity);
        ei9Var.setAutoRepeat(true);
        ei9Var.f(R.raw.utyan_gigagroup, v18.E1, v18.E1, null);
        ei9Var.d();
        m.addView(ei9Var, zdf.t(v18.p2, v18.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        wz8.w(textView, 1, 24.0f);
        wz8.y(textView, j6c.d5, null, null, 2131749256);
        m.addView(textView, zdf.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, zdf.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                w75 w75Var = new w75(activity);
                View view = new View(activity);
                w75Var.a = view;
                int i4 = j6c.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(b6c.f(i4, fArr));
                w75Var.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                w75Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                nk4.w(textView2, j6c.Bi, null, 1, 14.0f);
                w75Var.addView(textView2, zdf.e(-2, -2, 17));
                w75Var.setBackground(null);
                w75Var.setText(on6.M0(2131749257, null));
                view.setOnClickListener(new i65(this, activity, eVar, b));
                m.addView(w75Var, zdf.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                wz8.y(textView3, j6c.h5, null, null, 2131749262);
                textView3.setGravity(17);
                m.addView(textView3, zdf.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new kk3(this, (byte) 29));
                return;
            }
            LinearLayout m2 = nk4.m(activity, i);
            linearLayout.addView(m2, zdf.t(-2, -2, on6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = j6c.l5;
            m7c.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            m7c.X(textView4, i5, null);
            textView4.setGravity((on6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(cm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(on6.M0(2131749260, null));
            } else if (i2 == 1) {
                textView4.setText(on6.M0(2131749259, null));
            } else if (i2 == 2) {
                textView4.setText(on6.M0(2131749258, null));
            }
            if (on6.a0) {
                m2.addView(textView4, zdf.o(-2, -2));
                m2.addView(imageView, zdf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, zdf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, zdf.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void y0();

    public void x0() {
    }
}
