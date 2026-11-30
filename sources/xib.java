// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class xib extends FrameLayout implements hq7, qrb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public qbb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public mm S;
    public mm T;
    public mm U;
    public mm V;
    public yv3 W;
    public final int a;
    public float a0;
    public final trb b;
    public Integer b0;
    public vib c;
    public Integer c0;
    public ecb d;
    public float d0;
    public uib e;
    public mm e0;
    public s20 f;
    public mm f0;
    public mm g0;
    public int h;
    public int n;
    public tib r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public xib(Context context, int i, pr1 pr1Var, trb trbVar) {
        super(context);
        this.h = 0;
        this.n = hl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = pr1Var;
        this.b = trbVar;
        postDelayed(new gw0(i, (byte) 14), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ax2 getPreviewDelegate() {
        tib tibVar = this.r;
        if (tibVar != null) {
            return tibVar;
        }
        tib tibVar2 = new tib(this);
        this.r = tibVar2;
        return tibVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            ecb ecbVar = new ecb((byte) 2, getContext(), this);
            this.d = ecbVar;
            v43 v43Var = v43.h;
            this.S = new mm(ecbVar, 120L, 350L, v43Var);
            this.T = new mm(this.d, 150L, 600L, v43Var);
            new OvershootInterpolator(0.4f);
            this.U = new mm(300L, this.d, v43Var);
            this.V = new mm(300L, this.d, v43Var);
            this.e0 = new mm(200L, this.d, v43Var);
            this.f0 = new mm(350L, this.d, v43Var);
            this.g0 = new mm(350L, this.d, v43Var);
            uib uibVar = new uib(this, getContext());
            this.e = uibVar;
            byte b = 16;
            s20 s20Var = new s20(this, this, b);
            this.f = s20Var;
            uibVar.setAdapter(s20Var);
            getContext();
            e76 e76Var = new e76();
            e76Var.i1(0);
            this.e.setLayoutManager(e76Var);
            lc3 lc3Var = new lc3();
            lc3Var.n(45L);
            lc3Var.o = v43Var;
            this.e.setItemAnimator(lc3Var);
            vsb.J(this.e, xrb.i6, this.b);
            uib uibVar2 = this.e;
            h79 h79Var = new h79(this, (byte) 18);
            uibVar2.setOnItemClickListener(h79Var);
            this.e.setOnTouchListener(new f8(this, h79Var, (byte) 8));
            this.d.addView(this.e, rwe.c(52.0f, -1));
            addView(this.d, rwe.a(-1.0f, 66.66f, 80));
            vib vibVar = this.c;
            if (vibVar != null) {
                vibVar.d(new xj6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        vib vibVar = this.c;
        if (vibVar != null && vibVar.getEditField() != null) {
            yv3 yv3Var = this.W;
            if (yv3Var != null && yv3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                yv3 yv3Var2 = this.W;
                this.d0 = x + yv3Var2.n;
                this.a0 = yv3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + hl.M(12.0f);
            }
        }
        boolean z = (!this.s || this.w || (arrayList = this.x) == null || arrayList.isEmpty() || this.y) ? false : true;
        float e = this.S.e(false, z ? 1.0f : 0.0f);
        float e2 = this.T.e(false, z ? 1.0f : 0.0f);
        float e3 = this.e0.e(false, this.d0);
        if (e <= 0.0f && e2 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.P.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        float y = jl9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        mm mmVar = this.g0;
        float f2 = mmVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = mmVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        vib vibVar2 = this.c;
        if (vibVar2 != null && vibVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, hl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, hl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : hl.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? hl.M(6.66f) : 0);
        float min2 = Math.min(hl.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = hl.P;
            f = 6.66f;
            float f6 = translationY2 - min2;
            float f7 = translationX + min2;
            rectF.set(translationX, f6, f7, translationY2);
            this.P.arcTo(rectF, 90.0f, 90.0f);
            float f8 = translationY + min2;
            rectF.set(translationX, translationY, f7, f8);
            this.P.arcTo(rectF, -180.0f, 90.0f);
            float f9 = min - min2;
            rectF.set(f9, translationY, min, f8);
            this.P.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f9, f6, min, translationY2);
            this.P.arcTo(rectF, 0.0f, 90.0f);
            this.P.lineTo(hl.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, hl.M(6.66f) + translationY2);
            this.P.lineTo(e3 - hl.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = hl.P;
                float f10 = min - min2;
                float f11 = translationY + min2;
                rectF2.set(f10, translationY, min, f11);
                this.P.arcTo(rectF2, -90.0f, 90.0f);
                float f12 = translationY2 - min2;
                rectF2.set(f10, f12, min, translationY2);
                this.P.arcTo(rectF2, 0.0f, 90.0f);
                float f13 = min2 + translationX;
                rectF2.set(translationX, f12, f13, translationY2);
                this.P.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, translationY, f13, f11);
                this.P.arcTo(rectF2, -180.0f, 90.0f);
                this.P.lineTo(e3 - hl.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - hl.M(6.66f));
                this.P.lineTo(hl.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(hl.M(2.0f)));
            this.R.setShadowLayer(hl.M(4.33f), 0.0f, hl.M(0.33333334f), 855638016);
            this.R.setColor(xrb.v0(xrb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? hl.M(f) + translationY2 : translationY - hl.M(f);
            double d = e3 - translationX;
            double d2 = M - translationY;
            double d3 = e3 - min;
            double max2 = Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
            double d4 = M - translationY2;
            this.Q.addCircle(e3, M, ((float) Math.sqrt(Math.max(max2, Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * e), 31);
        }
        canvas.drawPath(this.P, this.R);
        canvas.save();
        canvas.clipPath(this.P);
    }

    public int d() {
        return 2;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != lq7.l4 || this.e == null) {
            return;
        }
        for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
            this.e.getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.e == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = hl.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + r0.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
        rectF.offset(this.d.getX(), this.d.getY());
        if (this.s && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.setAction(3);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        qbb qbbVar = this.I;
        if (qbbVar != null) {
            hl.r(qbbVar);
        }
        qbb qbbVar2 = new qbb(this, (byte) 11);
        this.I = qbbVar2;
        hl.e3(qbbVar2, 16L);
    }

    public final void f() {
        qbb qbbVar = this.I;
        if (qbbVar != null) {
            hl.r(qbbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        ecb ecbVar = this.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(h79 h79Var, MotionEvent motionEvent) {
        return cx2.e().i(motionEvent, this.e, h79Var, getPreviewDelegate(), this.b);
    }

    public vib getDelegate() {
        return this.c;
    }

    public int getDirection() {
        return this.h;
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
        lq7.f(this.a).b(this, lq7.K2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
        lq7.f(this.a).n(this, lq7.K2);
    }

    public void setDelegate(vib vibVar) {
        this.c = vibVar;
    }

    public void setDirection(int i) {
        if (this.h != i) {
            this.h = i;
            requestLayout();
        }
    }

    public void setHorizontalPadding(int i) {
        this.n = i;
    }

    @Override // qrb
    public final void updateColors() {
        Paint paint = this.R;
        trb trbVar = this.b;
        if (paint != null) {
            paint.setColor(xrb.v0(xrb.tf, trbVar));
        }
        int v0 = xrb.v0(xrb.tf, trbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = xrb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                xrb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = xrb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                xrb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        ecb ecbVar = this.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
