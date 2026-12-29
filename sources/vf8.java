// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vf8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf8(tg8 tg8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tg8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                if (tg8Var.j2.getVisibility() == 0 && tg8Var.j2.getLayoutParams().width != (x = (int) (((tg8Var.e2.getX() + tg8Var.e2.getMeasuredWidth()) - tg8Var.j2.getX()) + nm.M(10.0f)))) {
                    tg8Var.j2.getLayoutParams().width = x;
                    tg8Var.j2.invalidate();
                    tg8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (tg8Var.h1 && tg8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - tg8Var.v0.c()) - nm.M(6.0f), 0.0f);
                    float f = tg8Var.x0.f(false, tg8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, tg8Var.v0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar = tg8Var.v0;
                    uoVar.C = ex7.d4;
                    uoVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (tg8Var.h1 && tg8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - tg8Var.u0.c()) - nm.M(6.0f), 0.0f);
                    float f2 = tg8Var.w0.f(false, tg8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, tg8Var.u0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar2 = tg8Var.u0;
                    uoVar2.C = ex7.d4;
                    uoVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 1:
                return drawable == tg8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == tg8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
