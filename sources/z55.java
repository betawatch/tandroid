// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z55 extends l4b {
    public final /* synthetic */ e65 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z55(e65 e65Var, Context context) {
        super(context, null);
        this.a0 = e65Var;
    }

    @Override // l4b
    public final boolean H() {
        return false;
    }

    @Override // l4b
    public final boolean I() {
        return false;
    }

    @Override // l4b
    public final void M(Drawable drawable) {
        e65 e65Var = this.a0;
        e65Var.m1.a = e65Var.l1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        e65 e65Var = this.a0;
        t95 t95Var = e65Var.m1.a;
        if (t95Var instanceof x95) {
            x95 x95Var = (x95) t95Var;
            int width = getWidth();
            int height = getHeight();
            x95Var.h = width;
            x95Var.n = height;
        }
        e65Var.m1.t(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // l4b
    public final Drawable getNewDrawable() {
        Drawable drawable = this.a0.w1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.x0();
    }
}
