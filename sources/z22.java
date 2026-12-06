// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z22 extends View {
    public final z25 a;
    public final y22 b;

    public z22(Context context, b32 b32Var, y22 y22Var) {
        super(context);
        this.b = y22Var;
        z25 a = hh0.a(b32Var.e, b32Var.I4, b32Var.J4, this);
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
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + ul.M(5.33f)));
        z25 z25Var = this.a;
        Rect bounds = z25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            z25Var.setBounds(0, 0, getWidth(), min);
        }
        z25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        z25 z25Var = this.a;
        if (z25Var.c != i) {
            z25Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
