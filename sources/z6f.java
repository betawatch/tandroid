// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class z6f extends FrameLayout {
    public final wf0 a;
    public final Paint b;
    public final RectF c;
    public final un d;
    public y6f e;
    public String f;
    public en h;
    public int n;
    public boolean r;
    public final /* synthetic */ b7f s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6f(b7f b7fVar, Context context) {
        super(context);
        this.s = b7fVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new un(this, 0L, 260L, t43.h);
        setWillNotDraw(false);
        u8i.a(this);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        y6f y6fVar = this.e;
        if (y6fVar != null) {
            long j = y6fVar.a;
            b7f b7fVar = this.s;
            if (j == 0 ? y6fVar.b.equals(b7fVar.c0) : j == b7fVar.b0) {
                z2 = true;
                this.r = z2;
                if (!z) {
                    this.d.f(true, z2 ? 1.0f : 0.0f);
                }
                invalidate();
            }
        }
        z2 = false;
        this.r = z2;
        if (!z) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b7f b7fVar = this.s;
        TextPaint textPaint = b7fVar.o0;
        wue wueVar = b7fVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = ave.u0(ave.lk, wueVar);
        RectF rectF = this.c;
        rectF.set(pm.M(3.0f), (getHeight() - pm.M(28.0f)) / 2.0f, getWidth() - pm.M(3.0f), (pm.M(28.0f) + getHeight()) / 2.0f);
        int f2 = en2.f(f, ave.u0(ave.I5, wueVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
        int f3 = en2.f(f, ave.u0(ave.A6, wueVar), ave.u0(ave.ok, wueVar));
        en enVar = this.h;
        if (enVar != null && this.n != f3) {
            this.n = f3;
            enVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, pm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pm.M(44.0f);
        } else {
            M = pm.M(15.0f) + pm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
