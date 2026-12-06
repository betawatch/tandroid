// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z28 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oib b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z28(oib oibVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = oibVar;
                super(context);
                break;
            default:
                this.b = oibVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.Q1) {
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
                oib oibVar = this.b;
                Paint paint = oibVar.R0;
                z18 z18Var = oibVar.L0;
                paint.setAlpha((int) ((1.0f - oibVar.T0) * z18Var.getAlpha() * 20.0f));
                RectF rectF = ul.P;
                z18Var.b(rectF);
                float translationY = z18Var.getTranslationY() + oibVar.t0.getTranslationY() + z18Var.getTop() + r3.getTop();
                float f = rectF.left;
                k28 k28Var = oibVar.M0;
                rectF.set(ul.T1(f, k28Var.getLeft(), oibVar.T0), ul.T1(rectF.top + translationY, k28Var.getTop() - k28Var.getTranslationY(), oibVar.T0), ul.T1(rectF.right, k28Var.getRight(), oibVar.T0), ul.T1(translationY + rectF.bottom, k28Var.getBottom() - k28Var.getTranslationY(), oibVar.T0));
                float M = ul.M(ul.W1(oibVar.T0, 32, 16));
                Paint paint2 = oibVar.S0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * oibVar.T0));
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
                    oib oibVar = this.b;
                    if (oibVar.U0) {
                        oibVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
