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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zd7 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ ae7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd7(ae7 ae7Var, Context context) {
        super(context);
        this.e = ae7Var;
        this.a = new GestureDetector(getContext(), new hs3(this, (byte) 1));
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
        ae7 ae7Var = this.e;
        int i5 = ae7Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ae7Var.f;
        int i6 = ae7Var.b;
        int c = (height - ae7Var.c()) / 2;
        int width = getWidth();
        q99 q99Var = ae7Var.h;
        int measuredWidth = (width - q99Var.getMeasuredWidth()) / 2;
        q99Var.layout(measuredWidth, c, q99Var.getMeasuredWidth() + measuredWidth, q99Var.getMeasuredHeight() + c);
        xd7 xd7Var = ae7Var.n;
        xd7Var.layout(q99Var.getLeft(), q99Var.getTop(), q99Var.getRight(), xd7Var.getMeasuredHeight() + q99Var.getTop());
        int v = hd9.v(12.0f, q99Var.getMeasuredHeight(), c);
        TextView textView = ae7Var.d;
        textView.layout(cn.M(16.0f) + q99Var.getLeft(), v, q99Var.getRight() - cn.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = ae7Var.e;
        if (textView2.getVisibility() != 8) {
            int M = cn.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = cn.M(12.0f) + measuredHeight;
        ae7Var.c.setBounds(q99Var.getLeft() - i6, q99Var.getTop() - i5, q99Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((q99Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, q99Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = cn.M(6.0f);
        float left = q99Var.getLeft();
        float top = q99Var.getTop();
        float right = q99Var.getRight();
        float top2 = q99Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, q99Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (cn.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        ae7 ae7Var = this.e;
        q99 q99Var = ae7Var.h;
        q99Var.measure(makeMeasureSpec, makeMeasureSpec);
        ae7Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (cn.M(16.0f) << 1), TLObject.FLAG_30);
        ae7Var.d.measure(makeMeasureSpec2, 0);
        ae7Var.e.measure(makeMeasureSpec2, 0);
        ae7Var.f.measure(View.MeasureSpec.makeMeasureSpec(q99Var.getMeasuredWidth() + (ae7Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = cn.q;
        int i5 = point.x;
        int i6 = point.y;
        ae7 ae7Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            ae7Var.f();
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
