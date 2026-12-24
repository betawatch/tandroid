// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y42 extends View {
    public final qa5 a;
    public final x42 b;

    public y42(Context context, a52 a52Var, x42 x42Var) {
        super(context);
        this.b = x42Var;
        qa5 a = zi0.a(a52Var.e, a52Var.L4, a52Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        a52Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + cn.M(5.33f)));
        qa5 qa5Var = this.a;
        Rect bounds = qa5Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            qa5Var.setBounds(0, 0, getWidth(), min);
        }
        qa5Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        qa5 qa5Var = this.a;
        if (qa5Var.c != i) {
            qa5Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
