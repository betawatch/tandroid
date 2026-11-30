// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class z1c extends View {
    public final a2c a;
    public ngc b;
    public final trb c;
    public int d;

    public z1c(int i, trb trbVar, Context context) {
        super(context);
        this.c = trbVar;
        a2c a2cVar = new a2c(i, this, trbVar, false);
        this.a = a2cVar;
        a2cVar.s = new y1c(this, (byte) 0);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        trb trbVar = this.c;
        if (trbVar != null) {
            trbVar.b(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            xrb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
        }
        this.a.c(canvas, getWidth(), 0.0f, 0.0f, 0.75f, 1.0f, true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(a77 a77Var) {
        a2c a2cVar = this.a;
        a2cVar.e(a77Var);
        if (isAttachedToWindow()) {
            a2cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(ngc ngcVar) {
        this.b = ngcVar;
    }
}
