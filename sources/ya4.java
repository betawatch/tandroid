// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ya4 extends LinearLayout {
    public final ImageView a;
    public final od6 b;
    public final od6 c;

    public ya4(int i, ule uleVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(nm.M(i == 1 ? 11.0f : 32.0f), 0, nm.M(i == 1 ? 11.0f : 32.0f), nm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = yle.A6;
        ane.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setTypeface(nm.o());
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, i2, uleVar);
        int i3 = yle.Rc;
        ane.G(od6Var, i3, uleVar);
        linearLayout.addView(od6Var, euh.t(-1, -2, 7, 0, 0, 0, 3));
        od6 od6Var2 = new od6(context, null);
        this.c = od6Var2;
        od6Var2.setTextSize(1, 14.0f);
        ane.X(od6Var2, yle.t6, uleVar);
        ane.G(od6Var2, i3, uleVar);
        linearLayout.addView(od6Var2, euh.r(-1, -2, 7));
        addView(linearLayout, euh.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
