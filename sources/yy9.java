// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class yy9 extends HorizontalScrollView {
    public static final /* synthetic */ int x0 = 0;
    public int H;
    public final un I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final wue S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public xy9 b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final nve e;
    public float e0;
    public wy9 f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final vy9 i0;
    public boolean j0;
    public boolean k0;
    public ValueAnimator l0;
    public float m0;
    public HashMap n;
    public final float n0;
    public final float o0;
    public float p0;
    public int q0;
    public final SparseArray r;
    public final Paint r0;
    public View s;
    public boolean s0;
    public final un t0;
    public boolean u0;
    public long v0;
    public float w;
    public final vy9 w0;
    public boolean x;
    public int y;

    public yy9(wue wueVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = xy9.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        t43 t43Var = t43.h;
        this.I = new un(350L, this, t43Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = pm.M(33.0f);
        this.Q = pm.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new vy9(this, (byte) 0);
        this.j0 = false;
        this.n0 = pm.M(64.0f);
        this.o0 = pm.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new un(350L, this, t43Var);
        this.w0 = new vy9(this, (byte) 1);
        this.S = wueVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        nve nveVar = new nve((byte) 16, context, this);
        this.e = nveVar;
        nveVar.setOrientation(0);
        nveVar.setPadding(pm.M(9.5f), 0, pm.M(9.5f), 0);
        addView(nveVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(pm.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabSize() {
        return pm.M(this.k0 ? 64.0f : 33.0f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String k = loa.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(k);
        if (frameLayout != null) {
            g(k, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, g2i.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new ty9(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i2));
        frameLayout.setSelected(i2 == this.H);
        this.h.put(k, frameLayout);
        return frameLayout;
    }

    public final o6b c(int i, Drawable drawable) {
        String k = loa.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        o6b o6bVar = (o6b) this.n.get(k);
        if (o6bVar != null) {
            g(k, o6bVar, i2);
        } else {
            o6bVar = new o6b(getContext(), 1);
            o6bVar.f.setImageDrawable(drawable);
            o6bVar.setFocusable(true);
            o6bVar.setOnClickListener(new ty9(this, (byte) 1));
            o6bVar.setExpanded(this.j0);
            o6bVar.a(this.m0);
            this.e.addView(o6bVar, i2);
        }
        o6bVar.d = false;
        o6bVar.setTag(R.id.index_tag, Integer.valueOf(i2));
        o6bVar.setSelected(i2 == this.H);
        this.h.put(k, o6bVar);
        return o6bVar;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        pm.r(this.i0);
    }

    public final void d(boolean z) {
        this.n = this.h;
        this.h = new HashMap();
        this.r.clear();
        this.y = 0;
        if (z) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(250L);
            autoTransition.setOrdering(0);
            autoTransition.addTransition(new sh8(this, (byte) 1));
            TransitionManager.beginDelayedTransition(this.e, autoTransition);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        nve nveVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.o0 - this.n0;
        float f4 = (1.0f - this.m0) * this.p0;
        int i = 0;
        while (true) {
            nveVar = this.e;
            if (i >= nveVar.getChildCount()) {
                break;
            }
            if (nveVar.getChildAt(i) instanceof o6b) {
                o6b o6bVar = (o6b) nveVar.getChildAt(i);
                float left = o6bVar.getLeft();
                float f5 = o6bVar.H;
                if (left != f5 && o6bVar.I) {
                    o6bVar.b = f5 - o6bVar.getLeft();
                    ValueAnimator valueAnimator = o6bVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        o6bVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(o6bVar.b, 0.0f);
                    o6bVar.y = ofFloat;
                    ofFloat.addUpdateListener(new ji2(o6bVar, this, (byte) 1));
                    o6bVar.y.addListener(new j68((Object) o6bVar, (Object) this, (byte) 20));
                    o6bVar.y.start();
                }
                o6bVar.I = false;
                if (this.k0) {
                    o6bVar.setTranslationX(of4.A(1.0f, this.m0, i * f3, f4) + o6bVar.b);
                } else {
                    o6bVar.setTranslationX(o6bVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.k0) {
            height = dd8.u(1.0f, this.m0, pm.M(50.0f), getHeight());
        }
        float f6 = height;
        float f7 = this.t0.f(false, this.s0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.N < 0) {
            canvas2 = canvas;
        } else {
            float f8 = this.H;
            un unVar = this.I;
            float f9 = unVar.f(false, f8);
            Interpolator interpolator = unVar.h;
            double d = f9;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= nveVar.getChildCount()) ? null : nveVar.getChildAt(floor);
            if (ceil >= 0 && ceil < nveVar.getChildCount()) {
                view = nveVar.getChildAt(ceil);
            }
            float f10 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f11 = f9 - floor;
                    f2 = pm.V1((pm.Y1(this.m0, pm.M(33.0f), pm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (pm.Y1(this.m0, pm.M(33.0f), pm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f11);
                    textWidth = pm.V1(childAt instanceof o6b ? ((o6b) childAt).getTextWidth() : 0.0f, view instanceof o6b ? ((o6b) view).getTextWidth() : 0.0f, f11);
                } else {
                    f = 2.0f;
                    f2 = (pm.Y1(this.m0, pm.M(33.0f), pm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof o6b) {
                        textWidth = ((o6b) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = pm.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = t43.i.getInterpolation(this.m0);
                float Y1 = f10 + pm.Y1(interpolation, 0, pm.M(26.0f));
                float V1 = pm.V1(abs, textWidth + pm.M(10.0f), interpolation) / f;
                float V12 = (pm.V1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f12 = Y1 + V12;
                RectF rectF = this.J;
                rectF.set(f2 - V1, Y1 - V12, f2 + V1, f12);
                z = this.T;
                wue wueVar = this.S;
                Paint paint = this.r0;
                if (z) {
                    paint.setColor(en2.p(ave.u0(ave.Fl, wueVar), 12));
                } else {
                    paint.setColor(en2.p(ave.u0(ave.yf, wueVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * f7));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (pm.Y1(this.m0, pm.M(33.0f), pm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof o6b) {
                        textWidth = ((o6b) view).getTextWidth();
                        float M2 = pm.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = t43.i.getInterpolation(this.m0);
                        float Y12 = f10 + pm.Y1(interpolation2, 0, pm.M(26.0f));
                        float V13 = pm.V1(abs3, textWidth + pm.M(10.0f), interpolation2) / f;
                        float V122 = (pm.V1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f122 = Y12 + V122;
                        RectF rectF2 = this.J;
                        rectF2.set(f2 - V13, Y12 - V122, f2 + V13, f122);
                        z = this.T;
                        wue wueVar2 = this.S;
                        Paint paint2 = this.r0;
                        if (z) {
                        }
                        canvas2 = canvas;
                        canvas2.drawRoundRect(rectF2, rectF2.height() / f, rectF2.height() / f, paint2);
                    }
                } else {
                    f2 = 0.0f;
                }
                textWidth = 0.0f;
                float M22 = pm.M(30.0f);
                float abs32 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.25f) * f)) * M22;
                float abs222 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(unVar.b()) : unVar.b())) * 0.1f * f) + 0.9f) * M22;
                float interpolation22 = t43.i.getInterpolation(this.m0);
                float Y122 = f10 + pm.Y1(interpolation22, 0, pm.M(26.0f));
                float V132 = pm.V1(abs32, textWidth + pm.M(10.0f), interpolation22) / f;
                float V1222 = (pm.V1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1222 = Y122 + V1222;
                RectF rectF22 = this.J;
                rectF22.set(f2 - V132, Y122 - V1222, f2 + V132, f1222);
                z = this.T;
                wue wueVar22 = this.S;
                Paint paint22 = this.r0;
                if (z) {
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF22, rectF22.height() / f, rectF22.height() / f, paint22);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode() || this.y == 0 || this.Q <= 0) {
            return;
        }
        int i2 = this.M;
        Paint paint3 = this.L;
        paint3.setColor(i2);
        canvas2.drawRect(0.0f, f6 - this.Q, nveVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.W || i < 0) {
            return false;
        }
        nve nveVar = this.e;
        if (i >= nveVar.getChildCount()) {
            return false;
        }
        View childAt = nveVar.getChildAt(i);
        if (!(childAt instanceof o6b)) {
            return false;
        }
        o6b o6bVar = (o6b) childAt;
        return o6bVar.a == 0 && !o6bVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        vy9 vy9Var = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            pm.i3(vy9Var, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                pm.r(vy9Var);
            }
        }
        int action2 = motionEvent.getAction();
        vy9 vy9Var2 = this.w0;
        nve nveVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.v0 = -1L;
            pm.r(vy9Var2);
            pm.r(vy9Var);
            if (this.s != null) {
                int i = this.a0;
                int i2 = this.b0;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < nveVar.getChildCount(); i3++) {
                        nveVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new gv8(this, (byte) 23));
                ofFloat.addListener(new bt8((Object) this, (byte) 14));
                ofFloat.start();
            }
            this.f0 = false;
            j();
            return false;
        }
        int ceil = ((int) Math.ceil((motionEvent.getX() + getScrollX()) / getTabSize())) - 1;
        int i4 = this.b0;
        if (ceil != i4) {
            if (ceil < i4) {
                while (!e(ceil) && ceil != this.b0) {
                    ceil++;
                }
            } else {
                while (!e(ceil) && ceil != this.b0) {
                    ceil--;
                }
            }
        }
        if (this.b0 != ceil && e(ceil)) {
            for (int i5 = 0; i5 < nveVar.getChildCount(); i5++) {
                if (i5 != this.b0) {
                    o6b o6bVar = (o6b) nveVar.getChildAt(i5);
                    o6bVar.H = o6bVar.getLeft();
                    o6bVar.I = true;
                    o6bVar.invalidate();
                }
            }
            this.c0 += (ceil - this.b0) * getTabSize();
            this.b0 = ceil;
            nveVar.removeView(this.s);
            nveVar.addView(this.s, this.b0);
            invalidate();
        }
        this.h0 = this.d0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.u0 = false;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            pm.i3(vy9Var2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.u0 = true;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            pm.i3(vy9Var2, 16L);
        } else {
            this.v0 = -1L;
            pm.r(vy9Var2);
        }
        nveVar.invalidate();
        j();
        return true;
    }

    public final void g(String str, FrameLayout frameLayout, int i) {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        this.r.put(i, frameLayout);
    }

    public int getCurrentPosition() {
        return this.H;
    }

    public float getExpandedOffset() {
        if (this.k0) {
            return pm.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public xy9 getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        nve nveVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                nveVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (nveVar.indexOfChild(view) != keyAt) {
                nveVar.removeView(view);
                nveVar.addView(view, keyAt);
            }
        }
        sparseArray.clear();
    }

    public final void i(final boolean z, final float f) {
        if (this.j0 != z) {
            this.j0 = z;
            if (!z) {
                fling(0);
            }
            ValueAnimator valueAnimator = this.l0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.l0.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m0, z ? 1.0f : 0.0f);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    yy9 yy9Var = yy9.this;
                    nve nveVar = yy9Var.e;
                    if (!z) {
                        float childCount = yy9Var.o0 * nveVar.getChildCount();
                        float scrollX = yy9Var.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (yy9Var.n0 * nveVar.getChildCount());
                        float measuredWidth = (childCount - yy9Var.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        yy9Var.p0 = (yy9Var.getScrollX() + f2) - f3;
                    }
                    yy9Var.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < nveVar.getChildCount(); i++) {
                        nveVar.getChildAt(i).invalidate();
                    }
                    nveVar.invalidate();
                    yy9Var.p();
                }
            });
            this.l0.addListener(new p47(this, z, f, (byte) 1));
            this.l0.start();
            nve nveVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < nveVar.getChildCount(); i++) {
                    View childAt = nveVar.getChildAt(i);
                    if (childAt instanceof o6b) {
                        ((o6b) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = pm.M(64.0f);
                }
                nveVar.requestLayout();
                getLayoutParams().height = pm.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * nveVar.getChildCount() * ((getScrollX() + f) / (this.o0 * nveVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            nve nveVar = this.e;
            View childAt = nveVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= nveVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= nveVar.getChildCount()) {
                    break;
                }
                View childAt2 = nveVar.getChildAt(i4);
                if (i4 != i) {
                    z = false;
                }
                childAt2.setSelected(z);
                i4++;
            }
            if (this.l0 == null) {
                if (i2 != i || i <= 1) {
                    l(i);
                } else {
                    l(i - 1);
                }
            }
            invalidate();
        }
    }

    public final void l(int i) {
        if (this.y != 0) {
            nve nveVar = this.e;
            if (nveVar.getChildAt(i) != null) {
                int left = nveVar.getChildAt(i).getLeft();
                int i2 = this.P;
                if (i > 0) {
                    left -= i2;
                }
                int scrollX = getScrollX();
                if (left != this.R) {
                    if (left < scrollX) {
                        this.R = left;
                        smoothScrollTo(left, 0);
                    } else if (left + i2 > (getWidth() + scrollX) - (i2 << 1)) {
                        int width = (i2 * 3) + (left - getWidth());
                        this.R = width;
                        smoothScrollTo(width, 0);
                    }
                }
            }
        }
    }

    public final void m(int i) {
        if (i < 0 || i >= this.y) {
            return;
        }
        this.e.getChildAt(i).performClick();
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01f8, code lost:
    
        if (r1.equalsIgnoreCase("a") != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01fa, code lost:
    
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0221, code lost:
    
        if (r5 == null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0223, code lost:
    
        r12.q(r13, r14, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0227, code lost:
    
        r12.j(r13, r14, r13, null, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0209, code lost:
    
        if (r13.p != r2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x020b, code lost:
    
        r17 = r18;
        r12.o(r13, r14, "tgs", r5, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0214, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0217, code lost:
    
        r17 = r18;
        r12.o(r13, r14, "webp", r5, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0205, code lost:
    
        if (z77.W2(r9, true) == false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        SparseArray sparseArray;
        int i;
        int i2;
        nve nveVar;
        byte b;
        int i3;
        String str;
        tq5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = pm.M(33.0f);
        float M2 = pm.M(31.0f);
        float f = this.m0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.k0 ? (1.0f - f) * this.p0 : 0.0f);
        nve nveVar2 = this.e;
        int paddingLeft = (int) ((scrollX - nveVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(nveVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.k0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > nveVar2.getChildCount()) {
                min = nveVar2.getChildCount();
            }
        }
        SparseArray sparseArray2 = this.V;
        sparseArray2.clear();
        int i4 = 0;
        while (true) {
            sparseArray = this.U;
            if (i4 >= sparseArray.size()) {
                break;
            }
            sparseArray2.put(((o6b) sparseArray.valueAt(i4)).s, (o6b) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = nveVar2.getChildAt(paddingLeft);
            if (childAt instanceof o6b) {
                o6b o6bVar = (o6b) childAt;
                int i5 = o6bVar.s;
                wf0 wf0Var = o6bVar.e;
                if (o6bVar.a == 2) {
                    Object tag = o6bVar.getTag(R.id.parent_tag);
                    Object tag2 = o6bVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        wf0Var.n(tq5.c((TLRPC.Document) tag2), !a3i.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        wf0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    nveVar = nveVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!o6bVar.c) {
                            o6bVar.w = lr3.f((TLRPC.Document) tag3, ave.W6, 0.2f, null);
                        }
                        k = tq5.c(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof dpd) {
                            rzc rzcVar = ((dpd) tag4).set;
                            i3 = rzcVar.thumb_version;
                            if (o6bVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = rzcVar.thumbs;
                                int i6 = ave.W6;
                                i = paddingLeft;
                                int size = arrayList.size();
                                i2 = min;
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size) {
                                        z = false;
                                        break;
                                    }
                                    int i8 = size;
                                    if ("v".equalsIgnoreCase(arrayList.get(i7).type)) {
                                        z = true;
                                        break;
                                    } else {
                                        i7++;
                                        size = i8;
                                    }
                                }
                                o6bVar.w = lr3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = tq5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        nveVar = nveVar2;
                        b = 1;
                    }
                    if (!o6bVar.c && o6bVar.w == null && document != null) {
                        o6bVar.w = lr3.f(document, ave.W6, 0.2f, null);
                    }
                    if (k != null) {
                        o6bVar.c = true;
                        ijb ijbVar = o6bVar.w;
                        boolean e = a3i.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && z77.b5(document)) {
                            nveVar = nveVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    wf0Var.q(tq5.d(le4.y(document.thumbs, 90, false, null, false), document), "40_40", ijbVar, tag4);
                                } else if (ijbVar != null) {
                                    wf0Var.q(tq5.c(document), str2, ijbVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    wf0Var.j(tq5.c(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    o6bVar.h.setText(obj2 instanceof dpd ? ((dpd) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                o6bVar.h.setText(obj2 instanceof dpd ? ((dpd) obj2).set.title : null);
                            }
                        } else {
                            nveVar = nveVar2;
                        }
                        tq5 tq5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (ijbVar != null) {
                            wf0Var.q(tq5Var, str2, ijbVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            wf0Var.j(tq5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        o6bVar.h.setText(obj2 instanceof dpd ? ((dpd) obj2).set.title : null);
                    }
                    nveVar = nveVar2;
                    b = 1;
                }
                sparseArray.put(i5, o6bVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                nveVar = nveVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            nveVar2 = nveVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((o6b) sparseArray2.valueAt(i9)) != this.s) {
                ((o6b) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return f(motionEvent) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n();
        int i5 = this.q0;
        if (i5 >= 0) {
            scrollTo(i5, 0);
            this.q0 = -1;
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        n();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return f(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public final void q() {
        for (int i = 0; i < this.y; i++) {
            View childAt = this.e.getChildAt(i);
            if (this.x) {
                childAt.setLayoutParams(this.d);
            } else {
                childAt.setLayoutParams(this.c);
            }
        }
    }

    public void setCurrentPosition(int i) {
        this.H = i;
    }

    public void setDelegate(wy9 wy9Var) {
        this.f = wy9Var;
    }

    public void setDragEnabled(boolean z) {
        this.W = z;
    }

    public void setImageReceiversLayerNum(int i) {
        this.a = i;
    }

    public void setIndicatorColor(int i) {
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.N = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        requestLayout();
    }

    public void setType(xy9 xy9Var) {
        if (xy9Var == null || this.b == xy9Var) {
            return;
        }
        this.b = xy9Var;
        int ordinal = xy9Var.ordinal();
        GradientDrawable gradientDrawable = this.O;
        if (ordinal == 0) {
            gradientDrawable.setCornerRadius(0.0f);
        } else if (ordinal == 1) {
            float O = pm.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, 0.0f, 0.0f, 0.0f, 0.0f});
        }
    }

    public void setUnderlineColor(int i) {
        this.M = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.M = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        if (this.Q != i) {
            this.Q = i;
            invalidate();
        }
    }

    public void j() {
    }

    public void p() {
    }

    public void o(int i, int i2) {
    }
}
