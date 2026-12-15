// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y15 extends pwa {
    public final /* synthetic */ d25 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y15(d25 d25Var, Context context) {
        super(context, null);
        this.U = d25Var;
    }

    @Override // pwa
    public final boolean H() {
        return false;
    }

    @Override // pwa
    public final boolean I() {
        return false;
    }

    @Override // pwa
    public final void N(Drawable drawable) {
        d25 d25Var = this.U;
        d25Var.j1.a = d25Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        d25 d25Var = this.U;
        g55 g55Var = d25Var.j1.a;
        if (g55Var instanceof k55) {
            k55 k55Var = (k55) g55Var;
            int width = getWidth();
            int height = getHeight();
            k55Var.h = width;
            k55Var.n = height;
        }
        d25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // pwa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
