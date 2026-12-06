// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yd2 extends View implements kvb {
    public final bic a;
    public final nvb b;
    public int c;
    public int d;
    public kd2 e;
    public float f;
    public int h;

    public yd2(Context context, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        bic bicVar = new bic();
        this.a = bicVar;
        bicVar.setCallback(this);
        bicVar.n = fg6.M0(2131743424, null);
        bicVar.o = fg6.M0(2131743425, null);
        bicVar.p = fg6.M0(2131743423, null);
        bicVar.j = new hp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        nvb nvbVar = this.b;
        if (nvbVar != null) {
            nvbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            svb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = ul.M(18.0f);
        float M2 = ul.M(6.0f);
        float M3 = ul.M(18.0f) + this.c;
        float M4 = ul.M(6.0f) + this.d;
        float M5 = ul.M(18.0f);
        float M6 = ul.M(18.0f);
        Paint e = nvbVar != null ? nvbVar.e("paintChatActionBackground") : null;
        if (e == null) {
            e = svb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, e);
        if (nvbVar != null ? nvbVar.h() : svb.d1()) {
            canvas.drawRoundRect(ul.M(18.0f), ul.M(6.0f), ul.M(18.0f) + this.c, ul.M(6.0f) + this.d, ul.M(18.0f), ul.M(18.0f), svb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = ul.M(18.0f);
        int M2 = ul.M(6.0f);
        int M3 = ul.M(18.0f) + this.c;
        int M4 = ul.M(6.0f) + this.d;
        bic bicVar = this.a;
        bicVar.setBounds(M, M2, M3, M4);
        bicVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - ul.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, ul.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(kd2 kd2Var) {
        this.e = kd2Var;
    }

    @Override // kvb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
