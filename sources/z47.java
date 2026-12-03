// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z47 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ a57 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z47(a57 a57Var, Context context) {
        super(context);
        this.e = a57Var;
        this.a = new GestureDetector(getContext(), new vn3(this, (byte) 1));
        this.b = new Path();
        this.c = new RectF();
        this.d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.e.c.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int height = getHeight();
        a57 a57Var = this.e;
        int i5 = a57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a57Var.f;
        int i6 = a57Var.b;
        int c = (height - a57Var.c()) / 2;
        int width = getWidth();
        ny8 ny8Var = a57Var.h;
        int measuredWidth = (width - ny8Var.getMeasuredWidth()) / 2;
        ny8Var.layout(measuredWidth, c, ny8Var.getMeasuredWidth() + measuredWidth, ny8Var.getMeasuredHeight() + c);
        x47 x47Var = a57Var.n;
        x47Var.layout(ny8Var.getLeft(), ny8Var.getTop(), ny8Var.getRight(), x47Var.getMeasuredHeight() + ny8Var.getTop());
        int w = cn9.w(12.0f, ny8Var.getMeasuredHeight(), c);
        TextView textView = a57Var.d;
        textView.layout(ol.M(16.0f) + ny8Var.getLeft(), w, ny8Var.getRight() - ol.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = a57Var.e;
        if (textView2.getVisibility() != 8) {
            int M = ol.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = ol.M(12.0f) + measuredHeight;
        a57Var.c.setBounds(ny8Var.getLeft() - i6, ny8Var.getTop() - i5, ny8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((ny8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, ny8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = ol.M(6.0f);
        float left = ny8Var.getLeft();
        float top = ny8Var.getTop();
        float right = ny8Var.getRight();
        float top2 = ny8Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, ny8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (ol.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        a57 a57Var = this.e;
        ny8 ny8Var = a57Var.h;
        ny8Var.measure(makeMeasureSpec, makeMeasureSpec);
        a57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (ol.M(16.0f) << 1), TLObject.FLAG_30);
        a57Var.d.measure(makeMeasureSpec2, 0);
        a57Var.e.measure(makeMeasureSpec2, 0);
        a57Var.f.measure(View.MeasureSpec.makeMeasureSpec(ny8Var.getMeasuredWidth() + (a57Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = ol.q;
        int i5 = point.x;
        int i6 = point.y;
        a57 a57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            a57Var.f();
        }
        this.d = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e.c || super.verifyDrawable(drawable);
    }
}
