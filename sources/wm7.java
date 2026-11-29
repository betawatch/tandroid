// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wm7 extends FrameLayout {
    public final mn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ ym7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm7(ym7 ym7Var, Context context) {
        super(context);
        this.e = ym7Var;
        this.a = new mn(250L, this, r53.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(brb.v0(brb.h5, ym7Var.J0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ym7 ym7Var = this.e;
        Integer num = ym7Var.p1;
        int intValue = num != null ? num.intValue() : brb.v0(brb.h5, ym7Var.J0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = ym7Var.l1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof xm7) {
                    xm7 xm7Var = (xm7) view;
                    f = Math.max(0.0f, xm7Var.getHeight() - xm7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) hm.m) ? 1.0f : 0.0f);
        float max = Math.max(hm.m, this.d) - (hm.m * e);
        this.d = max;
        RectF rectF = hm.P;
        rectF.set(ym7Var.u0, max, getWidth() - ym7Var.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (ym7Var.F != null) {
            ym7Var.F.setTranslationY(Math.max((ym7Var.b.getY() + this.d) + ym7Var.t0, ym7Var.F.getHeight() + (hm.L(56.0f) + hm.m)) - ym7Var.F.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ym7 ym7Var = this.e;
        FrameLayout frameLayout = ym7Var.o1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = ym7Var.o1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        ym7Var.l1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
