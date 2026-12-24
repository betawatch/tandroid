// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class vm3 extends sr2 {
    public int H;
    public final /* synthetic */ Drawable I;
    public final /* synthetic */ Drawable J;
    public final /* synthetic */ vo3 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm3(vo3 vo3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = vo3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override // sr2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        vo3 vo3Var = this.K;
        int i = vo3Var.b;
        int f = vo3Var.f(i == 0 ? l8c.m8 : l8c.G8);
        if (this.H != f) {
            this.H = f;
            int f2 = or2.f(0.1f, vo3Var.f(i == 0 ? l8c.u8 : l8c.J8), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
