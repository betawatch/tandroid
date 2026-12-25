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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y09 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ a19 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y09(a19 a19Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = a19Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a19 a19Var = this.d;
        a19Var.t0.setBounds(0, bs1.h(2.0f, a19Var.F1 + a19Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        a19Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        p40 p40Var = a19Var.G1;
        if (p40Var == null || p40Var.getVisibility() != 0 || a19Var.G1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = a19Var.G1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = a19Var.G1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (a19Var.G1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            a19 a19Var = this.d;
            if (y < cn.M(2.0f) + (a19Var.F1 - a19Var.u0)) {
                a19Var.dismiss();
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
        RectF rectF = cn.P;
        rectF.set(getPaddingLeft(), cn.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), Path.Direction.CW);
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
        a19 a19Var = this.d;
        a19Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        a19Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + a19Var.u0;
        super.onMeasure(i, i2);
        a19Var.z0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
