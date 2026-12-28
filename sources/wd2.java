// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wd2 extends View implements tie {
    public final l5f a;
    public final dha b;
    public int c;
    public int d;
    public hd2 e;
    public float f;
    public int h;

    public wd2(Context context, wie wieVar) {
        super(context);
        this.b = new dha(wieVar);
        l5f l5fVar = new l5f();
        this.a = l5fVar;
        l5fVar.setCallback(this);
        l5fVar.n = ki6.M0(2131743276, null);
        l5fVar.o = ki6.M0(2131743277, null);
        l5fVar.p = ki6.M0(2131743275, null);
        l5fVar.j = new va2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        dha dhaVar = this.b;
        dhaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = nm.P;
        rectF.set(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), dhaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = nm.M(18.0f);
        int M2 = nm.M(6.0f);
        int M3 = nm.M(18.0f) + this.c;
        int M4 = nm.M(6.0f) + this.d;
        l5f l5fVar = this.a;
        l5fVar.setBounds(M, M2, M3, M4);
        l5fVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, nm.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(hd2 hd2Var) {
        this.e = hd2Var;
    }

    @Override // tie
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
