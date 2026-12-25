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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xjc extends FrameLayout {
    public final yg0 a;
    public final Paint b;
    public final RectF c;
    public final io d;
    public wjc e;
    public String f;
    public rn h;
    public int n;
    public boolean r;
    public final /* synthetic */ zjc s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjc(zjc zjcVar, Context context) {
        super(context);
        this.s = zjcVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new io(this, 0L, 260L, k93.h);
        setWillNotDraw(false);
        slf.a(this);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, eff.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        wjc wjcVar = this.e;
        if (wjcVar != null) {
            long j = wjcVar.a;
            zjc zjcVar = this.s;
            if (j == 0 ? wjcVar.b.equals(zjcVar.c0) : j == zjcVar.b0) {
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
        zjc zjcVar = this.s;
        TextPaint textPaint = zjcVar.o0;
        z6c z6cVar = zjcVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = d7c.u0(d7c.lk, z6cVar);
        RectF rectF = this.c;
        rectF.set(cn.M(3.0f), (getHeight() - cn.M(28.0f)) / 2.0f, getWidth() - cn.M(3.0f), (cn.M(28.0f) + getHeight()) / 2.0f);
        int f2 = mr2.f(f, d7c.u0(d7c.I5, z6cVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
        int f3 = mr2.f(f, d7c.u0(d7c.A6, z6cVar), d7c.u0(d7c.ok, z6cVar));
        rn rnVar = this.h;
        if (rnVar != null && this.n != f3) {
            this.n = f3;
            rnVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, cn.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = cn.M(44.0f);
        } else {
            M = cn.M(15.0f) + cn.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
