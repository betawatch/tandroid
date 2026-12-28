// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class va1 extends FrameLayout {
    public final int a;
    public final ie0 b;
    public final ImageView c;
    public final t39 d;
    public final ji2 e;
    public Drawable f;
    public Drawable h;

    public va1(Context context, int i) {
        super(context);
        this.a = i;
        t39 t39Var = new t39(context, null);
        this.d = t39Var;
        t39Var.Q0 = true;
        t39Var.I0 = true;
        t39Var.setPadding(ki6.a0 ? nm.M(32.0f) : 0, 0, ki6.a0 ? 0 : nm.M(32.0f), 0);
        int M = nm.M(ki6.a0 ? 2.0f : -2.0f);
        int i2 = -nm.M(7.0f);
        t39Var.e0 = M;
        t39Var.f0 = i2;
        addView(t39Var, nqh.c(-1.0f, -1));
        ie0 ie0Var = new ie0(context, false);
        this.b = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(18.0f));
        ie0Var.setStepFactor(0.4f);
        ie0Var.setSize(nm.M(29.0f));
        ie0Var.setCentered(true);
        ie0Var.setVisibility(8);
        addView(ie0Var, nqh.d(72, -1.0f, ki6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        cke.s(imageView, aje.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M2 = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131752577, null));
        addView(imageView, nqh.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ji2 ji2Var = new ji2(21, null, context);
        this.e = ji2Var;
        CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
        int v0 = aje.v0(null, aje.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        addView(ji2Var, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
