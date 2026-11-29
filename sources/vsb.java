// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vsb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsb(stb stbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = stbVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = stbVar;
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
                ytc ytcVar = (ytc) this.b;
                if (view != ytcVar.v0 || !ytcVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(ytcVar.J);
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
                k7 k7Var = ((stb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((dc) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((dc) this.c);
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
        kp7 kp7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = brb.i3.getIntrinsicHeight();
                brb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                brb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((stb) kp7Var).getThemedColor(brb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                stb stbVar = (stb) kp7Var;
                if (!hm.D) {
                    getLocationInWindow(iArr);
                    if (stbVar.u0.getTranslationY() != iArr[1]) {
                        stbVar.u0.setTranslationY(-r0);
                        stbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < stbVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                goc gocVar = ((hoc) kp7Var).b;
                canvas.scale(gocVar.getScaleX(), gocVar.getScaleY(), gocVar.getPivotX() + gocVar.getLeft(), gocVar.getPivotY() + gocVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(gocVar.getLeft() - hm.L(2.0f), gocVar.getTop() - hm.L(2.0f), hm.L(2.0f) + gocVar.getRight(), hm.L(2.0f) + gocVar.getBottom());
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
    public vsb(ytc ytcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ytcVar;
        this.c = new dc(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsb(hoc hocVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = hocVar;
        this.c = drawable;
    }
}
