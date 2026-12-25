// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w42 extends View {
    public final oa5 a;
    public final v42 b;

    public w42(Context context, y42 y42Var, v42 v42Var) {
        super(context);
        this.b = v42Var;
        oa5 a = zi0.a(y42Var.e, y42Var.L4, y42Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        y42Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + cn.M(5.33f)));
        oa5 oa5Var = this.a;
        Rect bounds = oa5Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            oa5Var.setBounds(0, 0, getWidth(), min);
        }
        oa5Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        oa5 oa5Var = this.a;
        if (oa5Var.c != i) {
            oa5Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
