// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class v5c extends View {
    public final w5c a;
    public mkc b;
    public final nvb c;
    public int d;

    public v5c(int i, nvb nvbVar, Context context) {
        super(context);
        this.c = nvbVar;
        w5c w5cVar = new w5c(i, this, nvbVar, false);
        this.a = w5cVar;
        w5cVar.s = new wub(this, (byte) 8);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nvb nvbVar = this.c;
        if (nvbVar != null) {
            nvbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            svb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(k97 k97Var) {
        w5c w5cVar = this.a;
        w5cVar.e(k97Var);
        if (isAttachedToWindow()) {
            w5cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(mkc mkcVar) {
        this.b = mkcVar;
    }
}
