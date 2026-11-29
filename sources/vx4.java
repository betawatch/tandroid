// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vx4 extends rpa {
    public final /* synthetic */ ay4 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx4(ay4 ay4Var, Context context) {
        super(context, null);
        this.m0 = ay4Var;
    }

    @Override // rpa
    public final boolean O() {
        return false;
    }

    @Override // rpa
    public final boolean P() {
        return false;
    }

    @Override // rpa
    public final void T(Drawable drawable) {
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        ay4 ay4Var = this.m0;
        ay4Var.n1.a = ay4Var.m1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        ay4 ay4Var = this.m0;
        f15 f15Var = ay4Var.n1.a;
        if (f15Var instanceof g15) {
            ((g15) f15Var).b(getWidth(), getHeight());
        }
        ay4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // rpa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.E0();
    }
}
