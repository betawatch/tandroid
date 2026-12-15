// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w15 extends nwa {
    public final /* synthetic */ b25 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w15(b25 b25Var, Context context) {
        super(context, null);
        this.U = b25Var;
    }

    @Override // nwa
    public final boolean H() {
        return false;
    }

    @Override // nwa
    public final boolean I() {
        return false;
    }

    @Override // nwa
    public final void N(Drawable drawable) {
        b25 b25Var = this.U;
        b25Var.j1.a = b25Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        b25 b25Var = this.U;
        e55 e55Var = b25Var.j1.a;
        if (e55Var instanceof i55) {
            i55 i55Var = (i55) e55Var;
            int width = getWidth();
            int height = getHeight();
            i55Var.h = width;
            i55Var.n = height;
        }
        b25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // nwa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
