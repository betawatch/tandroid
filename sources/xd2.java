// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xd2 extends View implements rle {
    public final c9f a;
    public final xia b;
    public int c;
    public int d;
    public id2 e;
    public float f;
    public int h;

    public xd2(Context context, ule uleVar) {
        super(context);
        this.b = new xia(uleVar);
        c9f c9fVar = new c9f();
        this.a = c9fVar;
        c9fVar.setCallback(this);
        c9fVar.n = fj6.M0(2131743242, null);
        c9fVar.o = fj6.M0(2131743243, null);
        c9fVar.p = fj6.M0(2131743241, null);
        c9fVar.j = new wa2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        xia xiaVar = this.b;
        xiaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = nm.P;
        rectF.set(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), xiaVar.b(1.0f, 1));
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
        c9f c9fVar = this.a;
        c9fVar.setBounds(M, M2, M3, M4);
        c9fVar.draw(canvas);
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

    public void setDelegate(id2 id2Var) {
        this.e = id2Var;
    }

    @Override // rle
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
