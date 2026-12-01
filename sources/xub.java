// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xub extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xub(uvb uvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = uvbVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = uvbVar;
                this.c = new Paint();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 3:
                dwc dwcVar = (dwc) this.b;
                if (view != dwcVar.A0 || !dwcVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(dwcVar.J);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 1:
                super.invalidate();
                k7 k7Var = ((uvb) this.b).v0;
                if (k7Var != null) {
                    k7Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((rs1) this.c);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                getViewTreeObserver().removeOnPreDrawListener((rs1) this.c);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = etb.i3.getIntrinsicHeight();
                etb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                etb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((uvb) kr7Var).getThemedColor(etb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                uvb uvbVar = (uvb) kr7Var;
                if (!gl.D) {
                    getLocationInWindow(iArr);
                    if (uvbVar.u0.getTranslationY() != iArr[1]) {
                        uvbVar.u0.setTranslationY(-r0);
                        uvbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < uvbVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                lqc lqcVar = ((mqc) kr7Var).b;
                canvas.scale(lqcVar.getScaleX(), lqcVar.getScaleY(), lqcVar.getPivotX() + lqcVar.getLeft(), lqcVar.getPivotY() + lqcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(lqcVar.getLeft() - gl.M(2.0f), lqcVar.getTop() - gl.M(2.0f), gl.M(2.0f) + lqcVar.getRight(), gl.M(2.0f) + lqcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xub(dwc dwcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = dwcVar;
        this.c = new rs1(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xub(mqc mqcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = mqcVar;
        this.c = drawable;
    }
}
