// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wy4 extends View {
    public final vy4 a;

    public wy4(Context context) {
        super(context);
        vy4 vy4Var = new vy4();
        this.a = vy4Var;
        vy4Var.r = this;
        vy4Var.d.n0(this);
    }

    public vy4 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vy4 vy4Var = this.a;
        vy4Var.d.J();
        pn.release((View) null, vy4Var.q);
        vy4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        vy4 vy4Var = this.a;
        vy4Var.setBounds(paddingLeft, paddingTop, width, height);
        vy4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        vy4 vy4Var = this.a;
        vy4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + vy4Var.t, getPaddingBottom() + getPaddingTop() + vy4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        vy4 vy4Var = this.a;
        vy4Var.m = charSequence;
        vy4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
