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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class wkb extends FrameLayout implements as7, ptb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public ocb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public tm S;
    public tm T;
    public tm U;
    public tm V;
    public px3 W;
    public final int a;
    public float a0;
    public final stb b;
    public Integer b0;
    public ukb c;
    public Integer c0;
    public beb d;
    public float d0;
    public tkb e;
    public tm e0;
    public p30 f;
    public tm f0;
    public tm g0;
    public int h;
    public int n;
    public skb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public wkb(Context context, int i, ns1 ns1Var, stb stbVar) {
        super(context);
        this.h = 0;
        this.n = ol.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ns1Var;
        this.b = stbVar;
        postDelayed(new dx0(i, (byte) 14), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public my2 getPreviewDelegate() {
        skb skbVar = this.r;
        if (skbVar != null) {
            return skbVar;
        }
        skb skbVar2 = new skb(this);
        this.r = skbVar2;
        return skbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            beb bebVar = new beb((byte) 2, getContext(), this);
            this.d = bebVar;
            j63 j63Var = j63.h;
            this.S = new tm(bebVar, 120L, 350L, j63Var);
            this.T = new tm(this.d, 150L, 600L, j63Var);
            new OvershootInterpolator(0.4f);
            this.U = new tm(300L, this.d, j63Var);
            this.V = new tm(300L, this.d, j63Var);
            this.e0 = new tm(200L, this.d, j63Var);
            this.f0 = new tm(350L, this.d, j63Var);
            this.g0 = new tm(350L, this.d, j63Var);
            tkb tkbVar = new tkb(this, getContext());
            this.e = tkbVar;
            byte b = 16;
            p30 p30Var = new p30(this, this, b);
            this.f = p30Var;
            tkbVar.setAdapter(p30Var);
            getContext();
            v86 v86Var = new v86();
            v86Var.i1(0);
            this.e.setLayoutManager(v86Var);
            yd3 yd3Var = new yd3();
            yd3Var.n(45L);
            yd3Var.o = j63Var;
            this.e.setItemAnimator(yd3Var);
            vub.J(this.e, xtb.i6, this.b);
            tkb tkbVar2 = this.e;
            d99 d99Var = new d99(this, (byte) 18);
            tkbVar2.setOnItemClickListener(d99Var);
            this.e.setOnTouchListener(new f8(this, d99Var, (byte) 8));
            this.d.addView(this.e, tye.c(52.0f, -1));
            addView(this.d, tye.a(-1.0f, 66.66f, 80));
            ukb ukbVar = this.c;
            if (ukbVar != null) {
                ukbVar.d(new pl6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        ukb ukbVar = this.c;
        if (ukbVar != null && ukbVar.getEditField() != null) {
            px3 px3Var = this.W;
            if (px3Var != null && px3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                px3 px3Var2 = this.W;
                this.d0 = x + px3Var2.n;
                this.a0 = px3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + ol.M(12.0f);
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
        float y = dn9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        tm tmVar = this.g0;
        float f2 = tmVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = tmVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        ukb ukbVar2 = this.c;
        if (ukbVar2 != null && ukbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ol.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ol.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, ol.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, ol.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : ol.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? ol.M(6.66f) : 0);
        float min2 = Math.min(ol.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = ol.P;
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
            this.P.lineTo(ol.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, ol.M(6.66f) + translationY2);
            this.P.lineTo(e3 - ol.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = ol.P;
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
                this.P.lineTo(e3 - ol.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - ol.M(6.66f));
                this.P.lineTo(ol.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(ol.M(2.0f)));
            this.R.setShadowLayer(ol.M(4.33f), 0.0f, ol.M(0.33333334f), 855638016);
            this.R.setColor(xtb.v0(xtb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? ol.M(f) + translationY2 : translationY - ol.M(f);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != es7.l4 || this.e == null) {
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
        RectF rectF = ol.P;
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
        ocb ocbVar = this.I;
        if (ocbVar != null) {
            ol.r(ocbVar);
        }
        ocb ocbVar2 = new ocb(this, (byte) 13);
        this.I = ocbVar2;
        ol.e3(ocbVar2, 16L);
    }

    public final void f() {
        ocb ocbVar = this.I;
        if (ocbVar != null) {
            ol.r(ocbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        beb bebVar = this.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(d99 d99Var, MotionEvent motionEvent) {
        return oy2.e().i(motionEvent, this.e, d99Var, getPreviewDelegate(), this.b);
    }

    public ukb getDelegate() {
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
        es7.e().b(this, es7.l4);
        es7.f(this.a).b(this, es7.K2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
        es7.f(this.a).n(this, es7.K2);
    }

    public void setDelegate(ukb ukbVar) {
        this.c = ukbVar;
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

    @Override // ptb
    public final void updateColors() {
        Paint paint = this.R;
        stb stbVar = this.b;
        if (paint != null) {
            paint.setColor(xtb.v0(xtb.tf, stbVar));
        }
        int v0 = xtb.v0(xtb.tf, stbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = xtb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                xtb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = xtb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                xtb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        beb bebVar = this.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
