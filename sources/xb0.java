// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class xb0 extends FrameLayout {
    public float E;
    public float F;
    public final /* synthetic */ yb0 G;
    public long a;
    public TLRPC.Document b;
    public final wb0 c;
    public final d45 d;
    public final d45 e;
    public float f;
    public tb0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final lm s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb0(yb0 yb0Var, Activity activity) {
        super(activity);
        this.G = yb0Var;
        this.d = new d45();
        this.e = new d45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new lm(200L, this, q53.g);
        this.x = -1.0f;
        wb0 wb0Var = new wb0((byte) 0, activity, this);
        this.c = wb0Var;
        wb0Var.getImageReceiver().N(1);
        wb0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(wb0Var, vxe.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float S1 = gl.S1(f3, 0.0f, f5);
        RectF rectF = gl.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, S1, S1, paint);
    }

    public final void b(tb0 tb0Var, boolean z) {
        tb0 tb0Var2 = this.h;
        if (tb0Var2 != null) {
            this.e.d(tb0Var2.c, tb0Var2.d, tb0Var2.e, tb0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = tb0Var;
        this.n = z;
        or7.e().k(or7.u4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xb0 xb0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        yb0 yb0Var = this.G;
        float measuredWidth = yb0Var.V ? getMeasuredWidth() * 0.3f : gl.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        lm lmVar = this.s;
        lmVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            lmVar.e(true, f2);
        }
        float S1 = gl.S1(measuredWidth, getMeasuredWidth() / 2.0f, lmVar.c);
        this.y = S1;
        this.y = gl.S1(S1, gl.M(21.0f), yb0Var.O);
        this.E = gl.S1(this.E, (getMeasuredWidth() - gl.M(12.0f)) - gl.M(21.0f), yb0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((yb0Var.d - yb0Var.c) / 2.0f) * yb0Var.F) + getMeasuredHeight());
        tb0 tb0Var = this.h;
        if (tb0Var != null) {
            int i = tb0Var.c;
            int i2 = tb0Var.d;
            int i3 = tb0Var.e;
            int i4 = tb0Var.f;
            d45 d45Var = this.d;
            d45Var.d(i, i2, i3, i4);
            Paint paint = d45Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            d45Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                d45 d45Var2 = this.e;
                d45Var2.b(f8, f10, f11, f12);
                Paint paint2 = d45Var2.c;
                paint2.setAlpha(or7.d4);
                xb0Var = this;
                xb0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (xb0Var.f * 255.0f));
                xb0Var.a(canvas, xb0Var.E, xb0Var.F, measuredWidth, xb0Var.y, paint);
                float f13 = xb0Var.f + 0.064f;
                xb0Var.f = f13;
                if (f13 > 1.0f) {
                    xb0Var.f = 1.0f;
                }
                xb0Var.invalidate();
                canvas2 = canvas;
            } else {
                xb0Var = this;
                paint.setAlpha(or7.d4);
                canvas2 = canvas;
                xb0Var.a(canvas2, xb0Var.E, xb0Var.F, measuredWidth, xb0Var.y, paint);
            }
        } else {
            xb0Var = this;
            canvas2 = canvas;
        }
        float S12 = gl.S1(gl.V1(lmVar.c, yb0Var.V ? (int) ((measuredWidth * 2.0f) * 0.7f) : gl.M(70.0f), (int) (xb0Var.getMeasuredWidth() * 0.7f)), (int) (gl.M(42.0f) * 0.7f), yb0Var.O) / 2.0f;
        wb0 wb0Var = xb0Var.c;
        vl vlVar = wb0Var.e;
        if (vlVar == null) {
            ImageReceiver imageReceiver = wb0Var.a;
            float f14 = xb0Var.E - S12;
            float f15 = xb0Var.F - S12;
            float f16 = S12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            wb0Var.a.q0((int) (f16 * 0.13f));
            wb0Var.a.h(canvas2, null);
            return;
        }
        ml mlVar = vlVar.k;
        if (mlVar != null) {
            mlVar.q0((int) (2.0f * S12 * 0.13f));
        }
        vl vlVar2 = wb0Var.e;
        float f17 = xb0Var.E;
        float f18 = xb0Var.F;
        vlVar2.setBounds((int) (f17 - S12), (int) (f18 - S12), (int) (f17 + S12), (int) (f18 + S12));
        wb0Var.e.setColorFilter(xb0Var.r);
        wb0Var.e.draw(canvas2);
    }

    public long getDuration() {
        wb0 wb0Var = this.c;
        ImageReceiver imageReceiver = wb0Var.getImageReceiver();
        vl vlVar = wb0Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().m();
    }

    public ImageReceiver getImageReceiver() {
        wb0 wb0Var = this.c;
        ImageReceiver imageReceiver = wb0Var.getImageReceiver();
        vl vlVar = wb0Var.e;
        if (vlVar == null) {
            return imageReceiver;
        }
        ml mlVar = vlVar.k;
        vlVar.setColorFilter(this.r);
        return mlVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.G.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.G.V) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        ml mlVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            wb0 wb0Var = this.c;
            vl vlVar = wb0Var.e;
            if (vlVar != null && (mlVar = vlVar.k) != null) {
                mlVar.w0(false);
            }
            wb0Var.a.w0(false);
        }
        or7.e().k(or7.u4, new Object[0]);
        invalidate();
    }
}
