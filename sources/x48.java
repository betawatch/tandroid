// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x48 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rkb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x48(rkb rkbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rkbVar;
                super(context);
                break;
            default:
                this.b = rkbVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.R1) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                rkb rkbVar = this.b;
                Paint paint = rkbVar.S0;
                v38 v38Var = rkbVar.M0;
                paint.setAlpha((int) ((1.0f - rkbVar.U0) * v38Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                v38Var.b(rectF);
                float translationY = v38Var.getTranslationY() + rkbVar.u0.getTranslationY() + v38Var.getTop() + r3.getTop();
                float f = rectF.left;
                h48 h48Var = rkbVar.N0;
                rectF.set(bm.U1(f, h48Var.getLeft(), rkbVar.U0), bm.U1(rectF.top + translationY, h48Var.getTop() - h48Var.getTranslationY(), rkbVar.U0), bm.U1(rectF.right, h48Var.getRight(), rkbVar.U0), bm.U1(translationY + rectF.bottom, h48Var.getBottom() - h48Var.getTranslationY(), rkbVar.U0));
                float M = bm.M(bm.X1(rkbVar.U0, 32, 16));
                Paint paint2 = rkbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * rkbVar.U0));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    rkb rkbVar = this.b;
                    if (rkbVar.V0) {
                        rkbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
