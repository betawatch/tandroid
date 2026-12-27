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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class y2e extends FrameLayout {
    public final vg0 a;
    public final Paint b;
    public final RectF c;
    public final go d;
    public x2e e;
    public String f;
    public pn h;
    public int n;
    public boolean r;
    public final /* synthetic */ a3e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2e(a3e a3eVar, Context context) {
        super(context);
        this.s = a3eVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new go(this, 0L, 260L, c93.h);
        setWillNotDraw(false);
        y4h.a(this);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, hyg.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        x2e x2eVar = this.e;
        if (x2eVar != null) {
            long j = x2eVar.a;
            a3e a3eVar = this.s;
            if (j == 0 ? x2eVar.b.equals(a3eVar.c0) : j == a3eVar.b0) {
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
        a3e a3eVar = this.s;
        TextPaint textPaint = a3eVar.o0;
        bqd bqdVar = a3eVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = fqd.u0(fqd.lk, bqdVar);
        RectF rectF = this.c;
        rectF.set(an.M(3.0f), (getHeight() - an.M(28.0f)) / 2.0f, getWidth() - an.M(3.0f), (an.M(28.0f) + getHeight()) / 2.0f);
        int f2 = fr2.f(f, fqd.u0(fqd.I5, bqdVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
        int f3 = fr2.f(f, fqd.u0(fqd.A6, bqdVar), fqd.u0(fqd.ok, bqdVar));
        pn pnVar = this.h;
        if (pnVar != null && this.n != f3) {
            this.n = f3;
            pnVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, an.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = an.M(44.0f);
        } else {
            M = an.M(15.0f) + an.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
