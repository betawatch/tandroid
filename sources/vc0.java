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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class vc0 extends FrameLayout {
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
    public rc0 O;
    public final /* synthetic */ wc0 P;
    public long a;
    public TLRPC.Document b;
    public final uc0 c;
    public final r65 d;
    public final r65 e;
    public float f;
    public rc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final fn s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc0(wc0 wc0Var, Activity activity) {
        super(activity);
        this.P = wc0Var;
        this.d = new r65();
        this.e = new r65();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new fn(200L, this, r63.g);
        this.x = -1.0f;
        this.I = Float.NaN;
        uc0 uc0Var = new uc0((byte) 0, activity, this);
        this.c = uc0Var;
        uc0Var.getImageReceiver().N(1);
        uc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(uc0Var, b1f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = am.U1(f3, 0.0f, f5);
        RectF rectF = am.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(rc0 rc0Var, boolean z) {
        rc0 rc0Var2 = this.h;
        if (rc0Var2 != null) {
            this.e.d(rc0Var2.c, rc0Var2.d, rc0Var2.e, rc0Var2.f);
            this.f = 0.0f;
            this.P.n = true;
        }
        this.h = rc0Var;
        this.n = z;
        ru7.e().k(ru7.w4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vc0 vc0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        wc0 wc0Var = this.P;
        float measuredWidth = wc0Var.T ? getMeasuredWidth() * 0.3f : am.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        fn fnVar = this.s;
        fnVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            fnVar.e(true, f2);
        }
        float U1 = am.U1(measuredWidth, getMeasuredWidth() / 2.0f, fnVar.c);
        this.y = U1;
        this.y = am.U1(U1, am.M(21.0f), wc0Var.N);
        this.E = am.U1(this.E, (getMeasuredWidth() - am.M(12.0f)) - am.M(21.0f), wc0Var.N);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((wc0Var.d - wc0Var.c) / 2.0f) * wc0Var.F) + getMeasuredHeight());
        rc0 rc0Var = this.h;
        if (rc0Var != null) {
            int i = rc0Var.c;
            int i2 = rc0Var.d;
            int i3 = rc0Var.e;
            int i4 = rc0Var.f;
            r65 r65Var = this.d;
            r65Var.d(i, i2, i3, i4);
            Paint paint = r65Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            r65Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                r65 r65Var2 = this.e;
                r65Var2.b(f8, f10, f11, f12);
                Paint paint2 = r65Var2.c;
                paint2.setAlpha(ru7.d4);
                vc0Var = this;
                vc0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (vc0Var.f * 255.0f));
                vc0Var.a(canvas, vc0Var.E, vc0Var.F, measuredWidth, vc0Var.y, paint);
                float f13 = vc0Var.f + 0.064f;
                vc0Var.f = f13;
                if (f13 > 1.0f) {
                    vc0Var.f = 1.0f;
                }
                vc0Var.invalidate();
                canvas2 = canvas;
            } else {
                vc0Var = this;
                paint.setAlpha(ru7.d4);
                canvas2 = canvas;
                vc0Var.a(canvas2, vc0Var.E, vc0Var.F, measuredWidth, vc0Var.y, paint);
            }
        } else {
            vc0Var = this;
            canvas2 = canvas;
        }
        float U12 = am.U1(am.X1(fnVar.c, wc0Var.T ? (int) ((measuredWidth * 2.0f) * 0.7f) : am.M(70.0f), (int) (vc0Var.getMeasuredWidth() * 0.7f)), (int) (am.M(42.0f) * 0.7f), wc0Var.N) / 2.0f;
        uc0 uc0Var = vc0Var.c;
        pm pmVar = uc0Var.e;
        if (pmVar == null) {
            ImageReceiver imageReceiver = uc0Var.a;
            float f14 = vc0Var.E - U12;
            float f15 = vc0Var.F - U12;
            float f16 = U12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            uc0Var.a.q0((int) (f16 * 0.13f));
            uc0Var.a.h(canvas2, null);
            return;
        }
        gm gmVar = pmVar.k;
        if (gmVar != null) {
            gmVar.q0((int) (2.0f * U12 * 0.13f));
        }
        pm pmVar2 = uc0Var.e;
        float f17 = vc0Var.E;
        float f18 = vc0Var.F;
        pmVar2.setBounds((int) (f17 - U12), (int) (f18 - U12), (int) (f17 + U12), (int) (f18 + U12));
        uc0Var.e.setColorFilter(vc0Var.r);
        uc0Var.e.draw(canvas2);
    }

    public long getDuration() {
        uc0 uc0Var = this.c;
        ImageReceiver imageReceiver = uc0Var.getImageReceiver();
        pm pmVar = uc0Var.e;
        if (pmVar != null) {
            imageReceiver = pmVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().n();
    }

    public ImageReceiver getImageReceiver() {
        uc0 uc0Var = this.c;
        ImageReceiver imageReceiver = uc0Var.getImageReceiver();
        pm pmVar = uc0Var.e;
        if (pmVar == null) {
            return imageReceiver;
        }
        gm gmVar = pmVar.k;
        pmVar.setColorFilter(this.r);
        return gmVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        gm gmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            uc0 uc0Var = this.c;
            pm pmVar = uc0Var.e;
            if (pmVar != null && (gmVar = pmVar.k) != null) {
                gmVar.w0(false);
            }
            uc0Var.a.w0(false);
        }
        ru7.e().k(ru7.w4, new Object[0]);
        invalidate();
    }
}
