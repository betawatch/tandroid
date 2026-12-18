// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zk8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk8(xl8 xl8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xl8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                if (xl8Var.j2.getVisibility() == 0 && xl8Var.j2.getLayoutParams().width != (x = (int) (((xl8Var.e2.getX() + xl8Var.e2.getMeasuredWidth()) - xl8Var.j2.getX()) + cm.M(10.0f)))) {
                    xl8Var.j2.getLayoutParams().width = x;
                    xl8Var.j2.invalidate();
                    xl8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (xl8Var.h1 && xl8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xl8Var.v0.c()) - cm.M(6.0f), 0.0f);
                    float e = xl8Var.x0.e(false, xl8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, xl8Var.v0.c() / 2.0f, cm.M(20.0f));
                    jo joVar = xl8Var.v0;
                    joVar.C = v18.d4;
                    joVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (xl8Var.h1 && xl8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xl8Var.u0.c()) - cm.M(6.0f), 0.0f);
                    float e2 = xl8Var.w0.e(false, xl8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, xl8Var.u0.c() / 2.0f, cm.M(20.0f));
                    jo joVar2 = xl8Var.u0;
                    joVar2.C = v18.d4;
                    joVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 1:
                return drawable == xl8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == xl8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
