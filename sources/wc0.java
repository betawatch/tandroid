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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class wc0 extends FrameLayout {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public sc0 O;
    public final /* synthetic */ xc0 P;
    public long a;
    public TLRPC.Document b;
    public final vc0 c;
    public final h75 d;
    public final h75 e;
    public float f;
    public sc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final gn s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc0(xc0 xc0Var, Activity activity) {
        super(activity);
        this.P = xc0Var;
        this.d = new h75();
        this.e = new h75();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new gn(200L, this, f73.g);
        this.x = -1.0f;
        this.I = Float.NaN;
        vc0 vc0Var = new vc0((byte) 0, activity, this);
        this.c = vc0Var;
        vc0Var.getImageReceiver().N(1);
        vc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(vc0Var, x2f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = bm.U1(f3, 0.0f, f5);
        RectF rectF = bm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(sc0 sc0Var, boolean z) {
        sc0 sc0Var2 = this.h;
        if (sc0Var2 != null) {
            this.e.d(sc0Var2.c, sc0Var2.d, sc0Var2.e, sc0Var2.f);
            this.f = 0.0f;
            this.P.n = true;
        }
        this.h = sc0Var;
        this.n = z;
        ov7.e().k(ov7.w4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wc0 wc0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        xc0 xc0Var = this.P;
        float measuredWidth = xc0Var.T ? getMeasuredWidth() * 0.3f : bm.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        gn gnVar = this.s;
        gnVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            gnVar.e(true, f2);
        }
        float U1 = bm.U1(measuredWidth, getMeasuredWidth() / 2.0f, gnVar.c);
        this.y = U1;
        this.y = bm.U1(U1, bm.M(21.0f), xc0Var.N);
        this.E = bm.U1(this.E, (getMeasuredWidth() - bm.M(12.0f)) - bm.M(21.0f), xc0Var.N);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((xc0Var.d - xc0Var.c) / 2.0f) * xc0Var.F) + getMeasuredHeight());
        sc0 sc0Var = this.h;
        if (sc0Var != null) {
            int i = sc0Var.c;
            int i2 = sc0Var.d;
            int i3 = sc0Var.e;
            int i4 = sc0Var.f;
            h75 h75Var = this.d;
            h75Var.d(i, i2, i3, i4);
            Paint paint = h75Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            h75Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                h75 h75Var2 = this.e;
                h75Var2.b(f8, f10, f11, f12);
                Paint paint2 = h75Var2.c;
                paint2.setAlpha(ov7.d4);
                wc0Var = this;
                wc0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (wc0Var.f * 255.0f));
                wc0Var.a(canvas, wc0Var.E, wc0Var.F, measuredWidth, wc0Var.y, paint);
                float f13 = wc0Var.f + 0.064f;
                wc0Var.f = f13;
                if (f13 > 1.0f) {
                    wc0Var.f = 1.0f;
                }
                wc0Var.invalidate();
                canvas2 = canvas;
            } else {
                wc0Var = this;
                paint.setAlpha(ov7.d4);
                canvas2 = canvas;
                wc0Var.a(canvas2, wc0Var.E, wc0Var.F, measuredWidth, wc0Var.y, paint);
            }
        } else {
            wc0Var = this;
            canvas2 = canvas;
        }
        float U12 = bm.U1(bm.X1(gnVar.c, xc0Var.T ? (int) ((measuredWidth * 2.0f) * 0.7f) : bm.M(70.0f), (int) (wc0Var.getMeasuredWidth() * 0.7f)), (int) (bm.M(42.0f) * 0.7f), xc0Var.N) / 2.0f;
        vc0 vc0Var = wc0Var.c;
        qm qmVar = vc0Var.e;
        if (qmVar == null) {
            ImageReceiver imageReceiver = vc0Var.a;
            float f14 = wc0Var.E - U12;
            float f15 = wc0Var.F - U12;
            float f16 = U12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            vc0Var.a.q0((int) (f16 * 0.13f));
            vc0Var.a.h(canvas2, null);
            return;
        }
        hm hmVar = qmVar.k;
        if (hmVar != null) {
            hmVar.q0((int) (2.0f * U12 * 0.13f));
        }
        qm qmVar2 = vc0Var.e;
        float f17 = wc0Var.E;
        float f18 = wc0Var.F;
        qmVar2.setBounds((int) (f17 - U12), (int) (f18 - U12), (int) (f17 + U12), (int) (f18 + U12));
        vc0Var.e.setColorFilter(wc0Var.r);
        vc0Var.e.draw(canvas2);
    }

    public long getDuration() {
        vc0 vc0Var = this.c;
        ImageReceiver imageReceiver = vc0Var.getImageReceiver();
        qm qmVar = vc0Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().n();
    }

    public ImageReceiver getImageReceiver() {
        vc0 vc0Var = this.c;
        ImageReceiver imageReceiver = vc0Var.getImageReceiver();
        qm qmVar = vc0Var.e;
        if (qmVar == null) {
            return imageReceiver;
        }
        hm hmVar = qmVar.k;
        qmVar.setColorFilter(this.r);
        return hmVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.P.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.P.T) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        hm hmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            vc0 vc0Var = this.c;
            qm qmVar = vc0Var.e;
            if (qmVar != null && (hmVar = qmVar.k) != null) {
                hmVar.w0(false);
            }
            vc0Var.a.w0(false);
        }
        ov7.e().k(ov7.w4, new Object[0]);
        invalidate();
    }
}
