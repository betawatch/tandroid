// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class za8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za8(xb8 xb8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xb8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                if (xb8Var.j2.getVisibility() == 0 && xb8Var.j2.getLayoutParams().width != (x = (int) (((xb8Var.e2.getX() + xb8Var.e2.getMeasuredWidth()) - xb8Var.j2.getX()) + pm.M(10.0f)))) {
                    xb8Var.j2.getLayoutParams().width = x;
                    xb8Var.j2.invalidate();
                    xb8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (xb8Var.h1 && xb8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xb8Var.v0.c()) - pm.M(6.0f), 0.0f);
                    float f = xb8Var.x0.f(false, xb8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, xb8Var.v0.c() / 2.0f, pm.M(20.0f));
                    wo woVar = xb8Var.v0;
                    woVar.C = ws7.d4;
                    woVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (xb8Var.h1 && xb8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xb8Var.u0.c()) - pm.M(6.0f), 0.0f);
                    float f2 = xb8Var.w0.f(false, xb8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, xb8Var.u0.c() / 2.0f, pm.M(20.0f));
                    wo woVar2 = xb8Var.u0;
                    woVar2.C = ws7.d4;
                    woVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 1:
                return drawable == xb8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == xb8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
