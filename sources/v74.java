// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v74 extends LinearLayout {
    public final ImageView a;
    public final v86 b;
    public final v86 c;

    public v74(int i, trb trbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(hl.M(i == 1 ? 11.0f : 32.0f), 0, hl.M(i == 1 ? 11.0f : 32.0f), hl.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = xrb.G6;
        vsb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setTypeface(hl.o());
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, i2, trbVar);
        int i3 = xrb.Xc;
        vsb.G(v86Var, i3, trbVar);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 7, 0, 0, 0, 3));
        v86 v86Var2 = new v86(context, null);
        this.c = v86Var2;
        v86Var2.setTextSize(1, 14.0f);
        vsb.X(v86Var2, xrb.z6, trbVar);
        vsb.G(v86Var2, i3, trbVar);
        linearLayout.addView(v86Var2, rwe.r(-1, -2, 7));
        addView(linearLayout, rwe.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
