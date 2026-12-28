// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xa4 extends LinearLayout {
    public final ImageView a;
    public final kd6 b;
    public final kd6 c;

    public xa4(int i, wie wieVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(nm.M(i == 1 ? 11.0f : 32.0f), 0, nm.M(i == 1 ? 11.0f : 32.0f), nm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = aje.A6;
        cke.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setTypeface(nm.o());
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i2, wieVar);
        int i3 = aje.Rc;
        cke.G(kd6Var, i3, wieVar);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 7, 0, 0, 0, 3));
        kd6 kd6Var2 = new kd6(context, null);
        this.c = kd6Var2;
        kd6Var2.setTextSize(1, 14.0f);
        cke.X(kd6Var2, aje.t6, wieVar);
        cke.G(kd6Var2, i3, wieVar);
        linearLayout.addView(kd6Var2, nqh.r(-1, -2, 7));
        addView(linearLayout, nqh.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
