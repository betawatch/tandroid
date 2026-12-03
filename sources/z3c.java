// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class z3c extends View {
    public final a4c a;
    public pic b;
    public final rtb c;
    public int d;

    public z3c(int i, rtb rtbVar, Context context) {
        super(context);
        this.c = rtbVar;
        a4c a4cVar = new a4c(i, this, rtbVar, false);
        this.a = a4cVar;
        a4cVar.s = new cyb(this, (byte) 2);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rtb rtbVar = this.c;
        if (rtbVar != null) {
            rtbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            wtb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(s87 s87Var) {
        a4c a4cVar = this.a;
        a4cVar.e(s87Var);
        if (isAttachedToWindow()) {
            a4cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(pic picVar) {
        this.b = picVar;
    }
}
