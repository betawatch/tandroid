// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xf8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf8(vg8 vg8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vg8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                if (vg8Var.g2.getVisibility() == 0 && vg8Var.g2.getLayoutParams().width != (x = (int) (((vg8Var.b2.getX() + vg8Var.b2.getMeasuredWidth()) - vg8Var.g2.getX()) + bm.M(10.0f)))) {
                    vg8Var.g2.getLayoutParams().width = x;
                    vg8Var.g2.invalidate();
                    vg8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (vg8Var.e1 && vg8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - vg8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    float f = vg8Var.u0.f(false, vg8Var.w0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, vg8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = vg8Var.s0;
                    ioVar.C = xw7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (vg8Var.e1 && vg8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - vg8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float f2 = vg8Var.t0.f(false, vg8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, vg8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = vg8Var.r0;
                    ioVar2.C = xw7.d4;
                    ioVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 1:
                return drawable == vg8Var.s0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == vg8Var.r0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
