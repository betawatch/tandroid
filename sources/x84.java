// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x84 extends LinearLayout {
    public final ImageView a;
    public final aa6 b;
    public final aa6 c;

    public x84(int i, wue wueVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(pm.M(i == 1 ? 11.0f : 32.0f), 0, pm.M(i == 1 ? 11.0f : 32.0f), pm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = ave.A6;
        bwe.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setTypeface(pm.o());
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, i2, wueVar);
        int i3 = ave.Rc;
        bwe.G(aa6Var, i3, wueVar);
        linearLayout.addView(aa6Var, g2i.t(-1, -2, 7, 0, 0, 0, 3));
        aa6 aa6Var2 = new aa6(context, null);
        this.c = aa6Var2;
        aa6Var2.setTextSize(1, 14.0f);
        bwe.X(aa6Var2, ave.t6, wueVar);
        bwe.G(aa6Var2, i3, wueVar);
        linearLayout.addView(aa6Var2, g2i.r(-1, -2, 7));
        addView(linearLayout, g2i.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
