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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vxb extends FrameLayout implements m28, ypd {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public ptb L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public go V;
    public go W;
    public final int a;
    public go a0;
    public final bqd b;
    public go b0;
    public txb c;
    public l24 c0;
    public brb d;
    public float d0;
    public sxb e;
    public Integer e0;
    public la2 f;
    public Integer f0;
    public float g0;
    public int h;
    public go h0;
    public go i0;
    public go j0;
    public int n;
    public rxb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public vxb(Context context, int i, du1 du1Var, bqd bqdVar) {
        super(context);
        this.h = 0;
        this.n = an.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = du1Var;
        this.b = bqdVar;
        postDelayed(new wy0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e13 getPreviewDelegate() {
        rxb rxbVar = this.r;
        if (rxbVar != null) {
            return rxbVar;
        }
        rxb rxbVar2 = new rxb(this);
        this.r = rxbVar2;
        return rxbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            brb brbVar = new brb((byte) 2, getContext(), this);
            this.d = brbVar;
            c93 c93Var = c93.h;
            this.V = new go(brbVar, 120L, 350L, c93Var);
            this.W = new go(this.d, 150L, 600L, c93Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new go(300L, this.d, c93Var);
            this.b0 = new go(300L, this.d, c93Var);
            this.h0 = new go(200L, this.d, c93Var);
            this.i0 = new go(350L, this.d, c93Var);
            this.j0 = new go(350L, this.d, c93Var);
            sxb sxbVar = new sxb(this, getContext());
            this.e = sxbVar;
            la2 la2Var = new la2(this, this, (byte) 15);
            this.f = la2Var;
            sxbVar.setAdapter(la2Var);
            getContext();
            vh6 vh6Var = new vh6();
            vh6Var.i1(0);
            this.e.setLayoutManager(vh6Var);
            kh3 kh3Var = new kh3();
            kh3Var.n(45L);
            kh3Var.o = c93Var;
            this.e.setItemAnimator(kh3Var);
            hrd.J(this.e, fqd.c6, this.b);
            sxb sxbVar2 = this.e;
            byte b = 20;
            if9 if9Var = new if9(this, b);
            sxbVar2.setOnItemClickListener(if9Var);
            this.e.setOnTouchListener(new h8(this, if9Var, (byte) 8));
            this.d.addView(this.e, hyg.c(52.0f, -1));
            addView(this.d, hyg.a(-1.0f, 66.66f, 80));
            txb txbVar = this.c;
            if (txbVar != null) {
                txbVar.c(new gs6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        txb txbVar = this.c;
        if (txbVar != null && txbVar.getEditField() != null) {
            l24 l24Var = this.c0;
            if (l24Var != null && l24Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                l24 l24Var2 = this.c0;
                this.g0 = x + l24Var2.n;
                this.d0 = l24Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + an.M(12.0f);
            }
        }
        boolean z = (!this.s || this.w || (arrayList = this.x) == null || arrayList.isEmpty() || this.y) ? false : true;
        float f2 = this.V.f(false, z ? 1.0f : 0.0f);
        float f3 = this.W.f(false, z ? 1.0f : 0.0f);
        float f4 = this.h0.f(false, this.g0);
        if (f2 <= 0.0f && f3 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.S.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        float x2 = dd9.x(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        go goVar = this.j0;
        float f5 = goVar.c;
        boolean z2 = f5 <= 0.0f;
        float f6 = x2 - left;
        if (f6 > 0.0f) {
            f5 = goVar.f(z2, f6);
        }
        float f7 = this.i0.f(z2, (left + x2) / 2.0f);
        txb txbVar2 = this.c;
        if (txbVar2 != null && txbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + an.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + an.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f8 = f5 / 4.0f;
        float f9 = f5 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f8, Math.min(f9, an.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((f4 - Math.max(f8, Math.min(f9, an.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f7 - f9) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : an.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + f7 + f9 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? an.M(6.66f) : 0);
        float min2 = Math.min(an.M(9.0f), f9) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = an.P;
            f = 6.66f;
            float f10 = translationY2 - min2;
            float f11 = translationX + min2;
            rectF.set(translationX, f10, f11, translationY2);
            this.S.arcTo(rectF, 90.0f, 90.0f);
            float f12 = translationY + min2;
            rectF.set(translationX, translationY, f11, f12);
            this.S.arcTo(rectF, -180.0f, 90.0f);
            float f13 = min - min2;
            rectF.set(f13, translationY, min, f12);
            this.S.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f13, f10, min, translationY2);
            this.S.arcTo(rectF, 0.0f, 90.0f);
            this.S.lineTo(an.M(8.66f) + f4, translationY2);
            this.S.lineTo(f4, an.M(6.66f) + translationY2);
            this.S.lineTo(f4 - an.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = an.P;
                float f14 = min - min2;
                float f15 = translationY + min2;
                rectF2.set(f14, translationY, min, f15);
                this.S.arcTo(rectF2, -90.0f, 90.0f);
                float f16 = translationY2 - min2;
                rectF2.set(f14, f16, min, translationY2);
                this.S.arcTo(rectF2, 0.0f, 90.0f);
                float f17 = min2 + translationX;
                rectF2.set(translationX, f16, f17, translationY2);
                this.S.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, translationY, f17, f15);
                this.S.arcTo(rectF2, -180.0f, 90.0f);
                this.S.lineTo(f4 - an.M(8.66f), translationY);
                this.S.lineTo(f4, translationY - an.M(6.66f));
                this.S.lineTo(an.M(8.66f) + f4, translationY);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(an.M(2.0f)));
            this.U.setShadowLayer(an.M(4.33f), 0.0f, an.M(0.33333334f), 855638016);
            this.U.setColor(fqd.u0(fqd.nf, this.b));
        }
        if (f2 < 1.0f) {
            this.T.rewind();
            float M = this.h == 0 ? an.M(f) + translationY2 : translationY - an.M(f);
            double d = f4 - translationX;
            double d2 = M - translationY;
            double d3 = f4 - min;
            double max2 = Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
            double d4 = M - translationY2;
            this.T.addCircle(f4, M, ((float) Math.sqrt(Math.max(max2, Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * f2, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.T);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * f2), 31);
        }
        canvas.drawPath(this.S, this.U);
        canvas.save();
        canvas.clipPath(this.S);
    }

    public int d() {
        return 2;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != q28.r4 || this.e == null) {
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
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = an.P;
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
        ptb ptbVar = this.L;
        if (ptbVar != null) {
            an.r(ptbVar);
        }
        ptb ptbVar2 = new ptb(this, (byte) 5);
        this.L = ptbVar2;
        an.i3(ptbVar2, 16L);
    }

    public final void f() {
        ptb ptbVar = this.L;
        if (ptbVar != null) {
            an.r(ptbVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        brb brbVar = this.d;
        if (brbVar != null) {
            brbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(if9 if9Var, MotionEvent motionEvent) {
        return g13.e().i(motionEvent, this.e, if9Var, getPreviewDelegate(), this.b);
    }

    public txb getDelegate() {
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
        q28.e().b(this, q28.r4);
        q28.f(this.a).b(this, q28.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
        q28.f(this.a).n(this, q28.M2);
    }

    public void setDelegate(txb txbVar) {
        this.c = txbVar;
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

    @Override // ypd
    public final void updateColors() {
        Paint paint = this.U;
        bqd bqdVar = this.b;
        if (paint != null) {
            paint.setColor(fqd.u0(fqd.nf, bqdVar));
        }
        int u0 = fqd.u0(fqd.nf, bqdVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = fqd.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                fqd.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = fqd.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                fqd.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        brb brbVar = this.d;
        if (brbVar != null) {
            brbVar.invalidate();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
