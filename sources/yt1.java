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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yt1 extends dz0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte k1;
    public final /* synthetic */ e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(e eVar, Activity activity, e eVar2, byte b) {
        super(activity, true);
        this.k1 = b;
        this.l1 = eVar;
        byte b2 = 1;
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = rh4.m(activity, 1);
        this.Q = m;
        sa9 sa9Var = new sa9(activity);
        sa9Var.setAutoRepeat(true);
        sa9Var.f(R.raw.utyan_gigagroup, yv7.E1, yv7.E1, null);
        sa9Var.d();
        m.addView(sa9Var, nqh.t(yv7.p2, yv7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        vs8.w(textView, 1, 24.0f);
        vs8.y(textView, aje.d5, null, null, 2131749213);
        m.addView(textView, nqh.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, nqh.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b3 = 2;
            if (i2 >= 3) {
                int i3 = i;
                y45 y45Var = new y45(activity);
                View view = new View(activity);
                int i4 = aje.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(sie.f(i4, fArr));
                y45Var.addView(view, nqh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                y45Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                rh4.w(textView2, aje.Bi, null, 1, 14.0f);
                y45Var.addView(textView2, nqh.e(-2, -2, 17));
                y45Var.setBackground(null);
                y45Var.setText(ki6.M0(2131749214, null));
                view.setOnClickListener(new k35(this, activity, eVar2, b3));
                m.addView(y45Var, nqh.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                vs8.y(textView3, aje.h5, null, null, 2131749219);
                textView3.setGravity(17);
                m.addView(textView3, nqh.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new s35(this, b2));
                return;
            }
            LinearLayout m2 = rh4.m(activity, i);
            linearLayout.addView(m2, nqh.t(-2, -2, ki6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = aje.l5;
            cke.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            cke.X(textView4, i5, null);
            textView4.setGravity((ki6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(nm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(ki6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(ki6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(ki6.M0(2131749215, null));
            }
            if (ki6.a0) {
                m2.addView(textView4, nqh.o(-2, -2));
                m2.addView(imageView, nqh.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, nqh.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, nqh.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    private final void z0() {
    }
}
