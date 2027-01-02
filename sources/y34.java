// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class y34 extends FrameLayout {
    public static final List u0 = Arrays.asList(-90, 0, 90, Integer.valueOf(jq7.J2));
    public boolean H;
    public boolean I;
    public boolean J;
    public w34 K;
    public PointF L;
    public x34 M;
    public final t34 N;
    public final UUID O;
    public boolean P;
    public int Q;
    public int R;
    public wz2 S;
    public float T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int W;
    public final u51 a;
    public int a0;
    public float b;
    public final t34 b0;
    public float c;
    public final t34 c0;
    public float d;
    public int d0;
    public float e;
    public int e0;
    public float f;
    public ValueAnimator f0;
    public ValueAnimator g0;
    public float h;
    public boolean h0;
    public boolean i0;
    public final float[] j0;
    public final float[] k0;
    public final float[] l0;
    public float m0;
    public boolean n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public boolean r;
    public FrameLayout r0;
    public boolean s;
    public float s0;
    public ValueAnimator t0;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v0, types: [t34] */
    /* JADX WARN: Type inference failed for: r0v2, types: [t34] */
    /* JADX WARN: Type inference failed for: r1v1, types: [t34] */
    public y34(Context context, PointF pointF) {
        super(context);
        this.a = new u51(this);
        final byte b = 0;
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.N = new Runnable(this) { // from class: t34
            public final /* synthetic */ y34 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                y34 y34Var = this.b;
                switch (b2) {
                    case 0:
                        y34Var.J = true;
                        if (y34Var.K != null) {
                            try {
                                y34Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            y34Var.K.A(y34Var);
                            break;
                        }
                        break;
                    case 1:
                        y34Var.n();
                        break;
                    default:
                        y34Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.P = true;
        this.Q = 0;
        this.R = -1;
        this.W = 0;
        this.a0 = 0;
        this.b0 = new Runnable(this) { // from class: t34
            public final /* synthetic */ y34 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                y34 y34Var = this.b;
                switch (b22) {
                    case 0:
                        y34Var.J = true;
                        if (y34Var.K != null) {
                            try {
                                y34Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            y34Var.K.A(y34Var);
                            break;
                        }
                        break;
                    case 1:
                        y34Var.n();
                        break;
                    default:
                        y34Var.o();
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.c0 = new Runnable(this) { // from class: t34
            public final /* synthetic */ y34 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                y34 y34Var = this.b;
                switch (b22) {
                    case 0:
                        y34Var.J = true;
                        if (y34Var.K != null) {
                            try {
                                y34Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            y34Var.K.A(y34Var);
                            break;
                        }
                        break;
                    case 1:
                        y34Var.n();
                        break;
                    default:
                        y34Var.o();
                        break;
                }
            }
        };
        this.j0 = new float[2];
        this.k0 = new float[2];
        this.l0 = new float[2];
        this.m0 = 1.0f;
        this.q0 = false;
        this.s0 = 1.0f;
        this.O = UUID.randomUUID();
        this.L = pointF;
    }

    public x34 a() {
        z49 z49Var = new z49(this, getContext(), (byte) 0);
        z49Var.r = new RectF();
        return z49Var;
    }

    public final float b() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()));
    }

    public final boolean c(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        w34 w34Var;
        w34 w34Var2;
        w34 w34Var3;
        w34 w34Var4;
        if (getParent() != null) {
            float scaleX = ((View) getParent()).getScaleX();
            if (z) {
                f5 = (f + f3) / 2.0f;
                f6 = (f2 + f4) / 2.0f;
            } else {
                f5 = f;
                f6 = f2;
            }
            float f7 = (f5 - this.f) / scaleX;
            float f8 = (f6 - this.h) / scaleX;
            if (((float) Math.hypot(f7, f8)) > (this.n ? 6.0f : 16.0f) || z) {
                pm.r(this.N);
                e(f7, f8);
                if (z) {
                    float a = o3i.a(f, f2, f3, f4);
                    float a2 = o3i.a(this.b, this.c, this.d, this.e);
                    if (a2 > 0.0f) {
                        j(a / a2);
                    }
                    f(this.n0 + ((float) Math.toDegrees(Math.atan2(f2 - f4, f - f3) - Math.atan2(this.c - this.e, this.b - this.d))));
                }
                this.b = f;
                this.c = f2;
                this.f = f5;
                this.h = f6;
                if (z) {
                    this.d = f3;
                    this.e = f4;
                }
                byte b = 1;
                this.n = true;
                if ((getParent() instanceof r34) && (this.W != 0 || this.a0 != 0)) {
                    ((r34) getParent()).invalidate();
                }
                if (!this.x && (w34Var4 = this.K) != null) {
                    this.x = true;
                    w34Var4.C();
                }
                if (!this.y && z && (w34Var3 = this.K) != null) {
                    this.y = true;
                    w34Var3.g();
                }
                if (this.y && !z && (w34Var2 = this.K) != null) {
                    this.y = false;
                    w34Var2.f();
                }
                if (!this.q0 && !this.H && (w34Var = this.K) != null) {
                    w34Var.i(this);
                    this.H = true;
                }
                w34 w34Var5 = this.K;
                if (w34Var5 != null) {
                    w34Var5.B(dja.w((float) getHeight(), 2.0f, scaleX, this.L.y) < ((float) pm.M(66.0f)));
                    this.K.d(b50.B((float) getHeight(), 2.0f, scaleX, this.L.y) > ((float) (((View) getParent()).getHeight() - pm.M(114.0f))));
                }
                w34 w34Var6 = this.K;
                boolean z2 = (w34Var6 == null || w34Var6.o()) && !z && o3i.a(f5, f6, ((float) ((View) getParent()).getWidth()) / 2.0f, (float) (((View) getParent()).getHeight() - pm.M(76.0f))) < ((float) pm.M(32.0f));
                if (this.I != z2) {
                    ValueAnimator valueAnimator = this.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.t0 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s0, z2 ? 0.5f : 1.0f);
                    this.t0 = ofFloat;
                    ofFloat.addUpdateListener(new u34(this, b));
                    this.t0.setInterpolator(q33.h);
                    this.t0.setDuration(280L);
                    this.t0.start();
                    this.I = z2;
                    w34 w34Var7 = this.K;
                    if (w34Var7 != null) {
                        w34Var7.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        w34 w34Var;
        w34 w34Var2;
        if (this.x) {
            this.K.e(this.I);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.J && !this.n && !this.w && !this.H && (w34Var2 = this.K) != null) {
            w34Var2.i(this);
        }
        if (this.n && (w34Var = this.K) != null) {
            w34Var.B(false);
            this.K.d(false);
        }
        pm.r(this.N);
        this.J = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.H = false;
        this.R = this.Q;
        wz2 wz2Var = this.S;
        if (wz2Var != null) {
            pm.r(wz2Var);
            this.S = null;
        }
        this.d0 = this.W;
        pm.r(this.b0);
        this.e0 = this.a0;
        pm.r(this.c0);
        if (getParent() instanceof r34) {
            ((r34) getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof np9) {
                float f = this.s0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - pm.M(76.0f)) - getY();
                float f2 = this.s0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x012e, code lost:
    
        if (java.lang.Math.abs(((getScaleY() * ((b() / 2.0f) - getStickyPaddingBottom())) + r9.L.y) - (r10.getMeasuredHeight() - pm.M(64.0f))) > pm.M(12.0f)) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2) {
        int i;
        PointF pointF = this.L;
        pointF.x += f;
        pointF.y += f2;
        if (((View) getParent()) != null) {
            int i2 = 3;
            if (!this.h0) {
                if (Math.abs(this.L.x - (r10.getMeasuredWidth() / 2.0f)) > pm.M(12.0f) || this.L.y >= r10.getMeasuredHeight() - pm.M(112.0f)) {
                    if (Math.abs((this.L.x - (getScaleX() * (getStickyPaddingLeft() + (p() / 2.0f)))) - pm.M(8.0f)) <= pm.M(12.0f)) {
                        i = 1;
                    } else {
                        if (Math.abs(((getScaleX() * ((p() / 2.0f) - getStickyPaddingRight())) + this.L.x) - (r10.getMeasuredWidth() - pm.M(8.0f))) <= pm.M(12.0f)) {
                            i = 3;
                        }
                    }
                } else {
                    i = 2;
                }
                if (this.d0 != i) {
                    this.d0 = i;
                    if (i == 0) {
                        n();
                    } else {
                        pm.i3(this.b0, 250L);
                    }
                }
                if (!this.h0) {
                    if (Math.abs(this.L.y - (r10.getMeasuredHeight() / 2.0f)) <= pm.M(12.0f)) {
                        i2 = 2;
                    } else {
                        if (Math.abs((this.L.y - (getScaleY() * (getStickyPaddingTop() + (b() / 2.0f)))) - pm.M(64.0f)) <= pm.M(12.0f)) {
                            i2 = 1;
                        }
                    }
                    if (this.e0 != i2) {
                        this.e0 = i2;
                        if (i2 == 0) {
                            o();
                        } else {
                            pm.i3(this.c0, 250L);
                        }
                    }
                }
                i2 = 0;
                if (this.e0 != i2) {
                }
            }
            i = 0;
            if (this.d0 != i) {
            }
            if (!this.h0) {
            }
            i2 = 0;
            if (this.e0 != i2) {
            }
        }
        k();
    }

    public final void f(float f) {
        byte b = 0;
        if (this.W != 0) {
            this.d0 = 0;
            n();
        }
        if (this.a0 != 0) {
            this.e0 = 0;
            o();
        }
        this.n0 = f;
        if (this.P) {
            if (Math.abs(this.Q - f) >= 12.0f || this.h0) {
                this.R = -1;
                wz2 wz2Var = this.S;
                if (wz2Var != null) {
                    pm.r(wz2Var);
                    this.S = null;
                }
                ValueAnimator valueAnimator = this.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                this.V = duration;
                duration.setInterpolator(q33.f);
                this.V.addUpdateListener(new u34(this, b));
                this.V.addListener(new v34(this, (byte) 3));
                this.V.start();
                this.P = false;
            } else {
                f = this.U != null ? this.T : this.Q;
            }
        } else if (!this.h0) {
            Iterator it = u0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int intValue = ((Integer) it.next()).intValue();
                if (Math.abs(intValue - f) < 4.0f) {
                    if (this.R != intValue) {
                        this.R = intValue;
                        wz2 wz2Var2 = this.S;
                        if (wz2Var2 != null) {
                            pm.r(wz2Var2);
                        }
                        wz2 wz2Var3 = new wz2((Object) this, intValue, (byte) 7);
                        this.S = wz2Var3;
                        pm.i3(wz2Var3, 250L);
                    }
                }
            }
        }
        ValueAnimator valueAnimator3 = this.V;
        if (valueAnimator3 != null) {
            f = pm.d2(0.0f, f, valueAnimator3.getAnimatedFraction());
        }
        g(f);
    }

    public final void g(float f) {
        setRotation(f);
        if (this.W != 0 || this.a0 != 0) {
            k();
        }
        m();
    }

    public float getBounceScale() {
        return 0.04f;
    }

    public float getMaxScale() {
        return 100.0f;
    }

    public float getMinScale() {
        return 0.0f;
    }

    public PointF getPosition() {
        return this.L;
    }

    public float getPositionX() {
        float f;
        float f2 = this.L.x;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.W;
            if (i == 1) {
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + pm.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - pm.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                return pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getPositionY() {
        float f;
        float f2 = this.L.y;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.a0;
            if (i == 1) {
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + pm.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - pm.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                return pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getScale() {
        return getScaleX();
    }

    public z69 getSelectionBounds() {
        return new z69(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public float getStickyPaddingBottom() {
        return 0.0f;
    }

    public float getStickyPaddingLeft() {
        return 0.0f;
    }

    public float getStickyPaddingRight() {
        return 0.0f;
    }

    public float getStickyPaddingTop() {
        return 0.0f;
    }

    public final int getStickyX() {
        return this.W;
    }

    public final int getStickyY() {
        return this.a0;
    }

    public UUID getUUID() {
        return this.O;
    }

    public final void h(float... fArr) {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.f0 = duration;
        duration.setInterpolator(q33.f);
        this.f0.addUpdateListener(new u34(this, (byte) 3));
        this.f0.addListener(new v34(this, (byte) 0));
        this.f0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.g0 = duration;
        duration.setInterpolator(q33.f);
        this.g0.addUpdateListener(new u34(this, (byte) 4));
        this.g0.addListener(new v34(this, (byte) 1));
        this.g0.start();
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.q0;
    }

    public final void j(float f) {
        float f2 = this.m0;
        float f3 = f * f2;
        this.m0 = f3;
        float i = Utilities.i(Math.max(f3, 0.1f), getMaxScale(), getMinScale());
        if (!(this instanceof a59)) {
            if ((i >= getMaxScale() || i <= getMinScale()) != (f2 >= getMaxScale() || f2 <= getMinScale())) {
                try {
                    performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
        setScaleX(i);
        setScaleY(i);
    }

    public void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
    }

    public final void l(FrameLayout frameLayout, boolean z) {
        if (this.q0 != z) {
            this.q0 = z;
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            if (this.M == null) {
                if (!z && frameLayout == null) {
                    return;
                }
                x34 a = a();
                this.M = a;
                a.f = !this.h0;
                a.invalidate();
                frameLayout.addView(this.M);
                this.o0 = 0.0f;
            }
            this.M.b();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o0, z ? 1.0f : 0.0f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new u34(this, (byte) 2));
            this.p0.addListener(new v34(this, (byte) 4));
            this.p0.setDuration(280L);
            this.p0.setInterpolator(q33.h);
            this.p0.start();
        }
    }

    public final void m() {
        x34 x34Var = this.M;
        if (x34Var != null) {
            x34Var.b();
        }
    }

    public final void n() {
        pm.r(this.b0);
        int i = this.W;
        int i2 = this.d0;
        if (i == i2) {
            return;
        }
        this.W = i2;
        if (getParent() instanceof r34) {
            ((r34) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.d0 == 0) {
            h(1.0f, 0.0f);
        } else {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            h(0.0f, 1.0f);
        }
    }

    public final void o() {
        pm.r(this.c0);
        int i = this.a0;
        int i2 = this.e0;
        if (i == i2) {
            return;
        }
        this.a0 = i2;
        if (getParent() instanceof r34) {
            ((r34) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e0 == 0) {
            i(1.0f, 0.0f);
        } else {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            i(0.0f, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.K.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked;
        y34 y34Var;
        boolean z2;
        if (this.K.p()) {
            w34 w34Var = this.K;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float[] fArr = this.j0;
            w34Var.u(rawX, rawY, fArr);
            boolean z3 = motionEvent.getPointerCount() > 1;
            float[] fArr2 = this.k0;
            if (z3) {
                if (Build.VERSION.SDK_INT < 29) {
                    z = false;
                    float[] fArr3 = this.l0;
                    if (z) {
                        fArr3[0] = fArr[0];
                        fArr3[1] = fArr[1];
                    } else {
                        fArr3[0] = (fArr[0] + fArr2[0]) / 2.0f;
                        fArr3[1] = (fArr[1] + fArr2[1]) / 2.0f;
                    }
                    if (this.h0 != z) {
                        this.b = fArr[0];
                        this.c = fArr[1];
                        this.d = fArr2[0];
                        this.e = fArr2[1];
                        this.f = fArr3[0];
                        this.h = fArr3[1];
                        x34 x34Var = this.M;
                        if (x34Var != null) {
                            x34Var.f = !z;
                            x34Var.invalidate();
                        }
                    }
                    this.h0 = z;
                    float f = fArr3[0];
                    float f2 = fArr3[1];
                    actionMasked = motionEvent.getActionMasked();
                    u51 u51Var = this.a;
                    if (actionMasked == 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                y34Var = this;
                                z2 = y34Var.c(fArr[0], fArr[1], fArr2[0], fArr2[1], z);
                            } else if (actionMasked != 3) {
                                y34Var = this;
                                z2 = false;
                            }
                            y34Var.i0 = z;
                            if (!super.onTouchEvent(motionEvent) || z2) {
                                return true;
                            }
                        }
                        y34Var = this;
                        y34Var.d(actionMasked == 3);
                        u51Var.c(false);
                        x34 x34Var2 = y34Var.M;
                        if (x34Var2 != null) {
                            x34Var2.f = true;
                            x34Var2.invalidate();
                        }
                    } else {
                        y34Var = this;
                        y34Var.i0 = false;
                        y34Var.b = fArr[0];
                        y34Var.c = fArr[1];
                        y34Var.f = f;
                        y34Var.h = f2;
                        y34Var.r = false;
                        y34Var.s = true;
                        if ((y34Var.getParent() instanceof r34) && (y34Var.W != 0 || y34Var.a0 != 0)) {
                            ((r34) y34Var.getParent()).invalidate();
                        }
                        u51Var.c(true);
                        t34 t34Var = y34Var.N;
                        pm.r(t34Var);
                        if (!z) {
                            pm.i3(t34Var, ViewConfiguration.getLongPressTimeout());
                        }
                    }
                    z2 = true;
                    y34Var.i0 = z;
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                    return true;
                }
                this.K.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr2);
            }
            z = z3;
            float[] fArr32 = this.l0;
            if (z) {
            }
            if (this.h0 != z) {
            }
            this.h0 = z;
            float f3 = fArr32[0];
            float f22 = fArr32[1];
            actionMasked = motionEvent.getActionMasked();
            u51 u51Var2 = this.a;
            if (actionMasked == 0) {
            }
            z2 = true;
            y34Var.i0 = z;
            if (!super.onTouchEvent(motionEvent)) {
            }
            return true;
        }
        return false;
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(w34 w34Var) {
        this.K = w34Var;
    }

    public void setPosition(PointF pointF) {
        this.L = pointF;
        k();
    }

    public void setScale(float f) {
        this.m0 = f;
        setScaleX(f);
        setScaleY(f);
    }

    public void setSelectionVisibility(boolean z) {
        x34 x34Var = this.M;
        if (x34Var == null) {
            return;
        }
        x34Var.setVisibility(z ? 0 : 8);
    }

    public void setStickyX(int i) {
        this.d0 = i;
        this.W = i;
    }

    public void setStickyY(int i) {
        this.e0 = i;
        this.a0 = i;
    }

    public void setIsVideo(boolean z) {
    }
}
