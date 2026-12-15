// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z22 extends View {
    public final u45 a;
    public final y22 b;

    public z22(Context context, b32 b32Var, y22 y22Var) {
        super(context);
        this.b = y22Var;
        u45 a = oh0.a(b32Var.e, b32Var.I4, b32Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        b32Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + bm.M(5.33f)));
        u45 u45Var = this.a;
        Rect bounds = u45Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            u45Var.setBounds(0, 0, getWidth(), min);
        }
        u45Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        u45 u45Var = this.a;
        if (u45Var.c != i) {
            u45Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
