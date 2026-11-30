// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zw4 extends jpa {
    public final /* synthetic */ ex4 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(ex4 ex4Var, Context context) {
        super(context, null);
        this.g0 = ex4Var;
    }

    @Override // jpa
    public final boolean O() {
        return false;
    }

    @Override // jpa
    public final boolean P() {
        return false;
    }

    @Override // jpa
    public final void T(Drawable drawable) {
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        ex4 ex4Var = this.g0;
        ex4Var.n1.a = ex4Var.m1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        ex4 ex4Var = this.g0;
        j05 j05Var = ex4Var.n1.a;
        if (j05Var instanceof k05) {
            ((k05) j05Var).b(getWidth(), getHeight());
        }
        ex4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // jpa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.g0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.E0();
    }
}
