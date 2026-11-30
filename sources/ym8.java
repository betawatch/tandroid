// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ym8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ an8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym8(an8 an8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = an8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        an8 an8Var = this.d;
        an8Var.s0.setBounds(0, b00.A(2.0f, an8Var.G1 + an8Var.t0, 1), getMeasuredWidth(), getMeasuredHeight());
        an8Var.s0.draw(canvas);
        super.dispatchDraw(canvas);
        x10 x10Var = an8Var.H1;
        if (x10Var == null || x10Var.getVisibility() != 0 || an8Var.H1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = an8Var.H1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = an8Var.H1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (an8Var.H1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            an8 an8Var = this.d;
            if (y < gl.M(2.0f) + (an8Var.G1 - an8Var.t0)) {
                an8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(getPaddingLeft(), gl.M(18.0f) + this.d.G1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), Path.Direction.CW);
        canvas.clipPath(this.a);
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        an8 an8Var = this.d;
        an8Var.F1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        an8Var.F1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + an8Var.t0;
        super.onMeasure(i, i2);
        an8Var.E0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d0(f);
    }
}
