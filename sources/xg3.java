// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class xg3 extends mm2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ xi3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg3(xi3 xi3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = xi3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // mm2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        xi3 xi3Var = this.K;
        int i = xi3Var.b;
        int f = xi3Var.f(i == 0 ? eve.m8 : eve.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = im2.f(0.1f, xi3Var.f(i == 0 ? eve.u8 : eve.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
