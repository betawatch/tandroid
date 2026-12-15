// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z22 extends View {
    public final r45 a;
    public final y22 b;

    public z22(Context context, b32 b32Var, y22 y22Var) {
        super(context);
        this.b = y22Var;
        r45 a = oh0.a(b32Var.e, b32Var.I4, b32Var.J4, this);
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
        r45 r45Var = this.a;
        Rect bounds = r45Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            r45Var.setBounds(0, 0, getWidth(), min);
        }
        r45Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        r45 r45Var = this.a;
        if (r45Var.c != i) {
            r45Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
