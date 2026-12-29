// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wa1 extends FrameLayout {
    public final int a;
    public final ie0 b;
    public final ImageView c;
    public final l59 d;
    public final ki2 e;
    public Drawable f;
    public Drawable h;

    public wa1(Context context, int i) {
        super(context);
        this.a = i;
        l59 l59Var = new l59(context, null);
        this.d = l59Var;
        l59Var.Q0 = true;
        l59Var.I0 = true;
        l59Var.setPadding(fj6.a0 ? nm.M(32.0f) : 0, 0, fj6.a0 ? 0 : nm.M(32.0f), 0);
        int M = nm.M(fj6.a0 ? 2.0f : -2.0f);
        int i2 = -nm.M(7.0f);
        l59Var.e0 = M;
        l59Var.f0 = i2;
        addView(l59Var, euh.c(-1.0f, -1));
        ie0 ie0Var = new ie0(context, false);
        this.b = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(18.0f));
        ie0Var.setStepFactor(0.4f);
        ie0Var.setSize(nm.M(29.0f));
        ie0Var.setCentered(true);
        ie0Var.setVisibility(8);
        addView(ie0Var, euh.d(72, -1.0f, fj6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ane.s(imageView, yle.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M2 = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fj6.M0(2131752577, null));
        addView(imageView, euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ki2 ki2Var = new ki2(21, null, context);
        this.e = ki2Var;
        CheckBoxBase checkBoxBase = ki2Var.getCheckBoxBase();
        int v0 = yle.v0(null, yle.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
