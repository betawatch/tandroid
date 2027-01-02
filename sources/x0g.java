// default package

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x0g extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public eoa N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public eoa S;
    public float T;
    public float U;
    public long V;
    public boolean W;
    public final int a;
    public float a0;
    public final short b;
    public float b0;
    public View c;
    public long c0;
    public w0g d;
    public boolean d0;
    public v0g e;
    public final t0g e0;
    public rt4 f;
    public float f0;
    public Runnable g0;
    public p39 h;
    public float h0;
    public double i0;
    public long j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public final t0g n0;
    public int o0;
    public final u0g p0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [t0g] */
    /* JADX WARN: Type inference failed for: r0v3, types: [t0g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0g(int i, Context context, boolean z) {
        super(context);
        rt4 rt4Var;
        this.H = -1;
        final byte b = 0;
        this.e0 = new Choreographer.FrameCallback(this) { // from class: t0g
            public final /* synthetic */ x0g b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                x0g x0gVar = this.b;
                switch (b2) {
                    case 0:
                        if (x0gVar.n) {
                            float min = x0gVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            x0gVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = x0gVar.a0;
                            float f2 = x0gVar.b0;
                            x0gVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            x0gVar.b0 = f2 * exp;
                            x0gVar.k();
                            if (Math.abs(x0gVar.b0) <= 0.5f) {
                                x0gVar.b0 = 0.0f;
                                x0gVar.d0 = false;
                                x0gVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(x0gVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (x0gVar.r && x0gVar.y && x0gVar.f != null) {
                            float min2 = x0gVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            x0gVar.j0 = j;
                            if (x0gVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = x0gVar.K;
                                float f4 = x0gVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = x0gVar.h0;
                                x0gVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                x0gVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + x0gVar.i0) % 6.283185307179586d;
                                x0gVar.i0 = d;
                                x0gVar.L = ((float) Math.sin(d)) * 9.0f;
                                x0gVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(x0gVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = 1.0f;
        final byte b2 = 1;
        this.n0 = new Choreographer.FrameCallback(this) { // from class: t0g
            public final /* synthetic */ x0g b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                x0g x0gVar = this.b;
                switch (b22) {
                    case 0:
                        if (x0gVar.n) {
                            float min = x0gVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            x0gVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = x0gVar.a0;
                            float f2 = x0gVar.b0;
                            x0gVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            x0gVar.b0 = f2 * exp;
                            x0gVar.k();
                            if (Math.abs(x0gVar.b0) <= 0.5f) {
                                x0gVar.b0 = 0.0f;
                                x0gVar.d0 = false;
                                x0gVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(x0gVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (x0gVar.r && x0gVar.y && x0gVar.f != null) {
                            float min2 = x0gVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            x0gVar.j0 = j;
                            if (x0gVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = x0gVar.K;
                                float f4 = x0gVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = x0gVar.h0;
                                x0gVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                x0gVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + x0gVar.i0) % 6.283185307179586d;
                                x0gVar.i0 = d;
                                x0gVar.L = ((float) Math.sin(d)) * 9.0f;
                                x0gVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(x0gVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.p0 = new u0g(this, (byte) 0);
        int M = pm.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && yda.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    v0g v0gVar = new v0g(this, context);
                    this.e = v0gVar;
                    rt4 rt4Var2 = v0gVar.b;
                    this.f = rt4Var2;
                    rt4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    w0g w0gVar = new w0g(this, context);
                    this.d = w0gVar;
                    this.f = w0gVar.a;
                    this.c = w0gVar;
                }
                rt4Var = this.f;
                if (rt4Var != null) {
                    rt4Var.z = eve.Ok;
                    rt4Var.A = eve.Pk;
                    rt4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        rt4Var = this.f;
        if (rt4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        w0g w0gVar = this.d;
        if (w0gVar != null) {
            w0gVar.setIdleAnimationEnabled(z);
        }
        v0g v0gVar = this.e;
        if (v0gVar != null) {
            v0gVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        w0g w0gVar = this.d;
        if (w0gVar != null) {
            w0gVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        w0g w0gVar = this.d;
        if (w0gVar != null) {
            w0gVar.setPaused(z);
        }
        v0g v0gVar = this.e;
        if (v0gVar != null) {
            v0gVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.N == null) {
            eoa eoaVar = new eoa(new jl4(this.c.getScaleX()));
            this.N = eoaVar;
            foa foaVar = new foa(f);
            foaVar.a(0.55f);
            foaVar.b(280.0f);
            eoaVar.m = foaVar;
            this.N.f(0.001f);
            this.N.b(new s0g(this, (byte) 0));
            this.N.a(new jx0(this, (byte) 14));
        }
        this.N.c(f);
    }

    public final void b() {
        rt4 rt4Var = this.f;
        if (rt4Var == null) {
            return;
        }
        float f = this.K;
        float f2 = this.k0;
        float f3 = this.m0;
        rt4Var.d = vd4.A(1.0f, f3, f2, f);
        rt4Var.i = vd4.A(1.0f, f3, this.l0, this.L);
    }

    public final void c(x0g x0gVar) {
        rt4 rt4Var;
        if (x0gVar == null || (rt4Var = x0gVar.f) == null || this.f == null) {
            return;
        }
        this.K = rt4Var.d;
        this.L = rt4Var.i;
        b();
    }

    public final void d() {
        p39 p39Var = new p39(getContext());
        this.h = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        p39 p39Var2 = this.h;
        short s = this.b;
        p39Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new t4f(this, (byte) 7));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.H != -1) {
            this.H = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (this.f != null) {
                if (z) {
                    this.k0 = (float) Math.IEEEremainder(r0.d - this.K, 360.0d);
                    this.l0 = (float) Math.IEEEremainder(this.f.i - this.L, 360.0d);
                    this.m0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(350L);
                    this.M.setInterpolator(q33.h);
                    this.M.addUpdateListener(new w5b(this, (byte) 29));
                    this.M.addListener(new hsf(this, (byte) 12));
                    this.M.start();
                } else {
                    this.m0 = 1.0f;
                    this.l0 = 0.0f;
                    this.k0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.M) != null) {
            valueAnimator.removeAllListeners();
            this.M.cancel();
            this.M = null;
            this.m0 = 1.0f;
            this.l0 = 0.0f;
            this.k0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            eoa eoaVar = this.N;
            if (eoaVar != null) {
                eoaVar.d();
                this.N = null;
            }
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            if (this.f != null) {
                setRenderScale(1.0f);
            }
        }
    }

    public final /* synthetic */ void f(boolean z, float f) {
        if (z || f > 1.001f || this.f == null) {
            return;
        }
        setRenderScale(1.0f);
    }

    public final void g() {
        this.y = true;
        setClipChildren(false);
        setClipToPadding(false);
        removeCallbacks(this.p0);
        setClickable(false);
        if (this.f != null) {
            w0g w0gVar = this.d;
            if (w0gVar != null) {
                w0gVar.N = 3.5f;
                w0gVar.a.h = w0gVar.M / 3.5f;
                w0gVar.f();
            }
            setIdleAnimationEnabled(false);
            rt4 rt4Var = this.f;
            this.K = rt4Var.d;
            this.L = rt4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                t0g t0gVar = this.n0;
                choreographer.removeFrameCallback(t0gVar);
                this.j0 = 0L;
                Choreographer.getInstance().postFrameCallback(t0gVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.O;
    }

    public float getFlightPitch() {
        if (this.f == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(r2.i + r2.j);
    }

    public float getFlightYaw() {
        if (this.f == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(r2.d + r2.f);
    }

    public final void h() {
        if (this.f != null) {
            e(false);
            this.o0++;
            removeCallbacks(this.p0);
            Choreographer.getInstance().removeFrameCallback(this.n0);
            this.j0 = 0L;
            this.h0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            w0g w0gVar = this.d;
            if (w0gVar != null) {
                w0gVar.setPaused(true);
                w0gVar.onPause();
            }
            v0g v0gVar = this.e;
            if (v0gVar != null) {
                v0gVar.o();
            }
            removeView(this.c);
            this.d = null;
            this.e = null;
            this.f = null;
            d();
            View view = this.c;
            int i = this.a;
            addView(view, new FrameLayout.LayoutParams(i, i, 17));
            this.r = false;
            if (this.f0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.g0;
            this.g0 = null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i() {
        if (this.f == null || !this.r || this.y) {
            return;
        }
        setIdleAnimationEnabled(true);
    }

    public final void j() {
        boolean z = !this.s && this.n && isShown() && getWindowVisibility() == 0 && hasWindowFocus();
        if (this.r != z) {
            this.r = z;
            if (!z) {
                e(false);
            }
            int i = this.o0 + 1;
            this.o0 = i;
            if (this.f == null) {
                p39 p39Var = this.h;
                if (p39Var != null) {
                    if (!z) {
                        this.x = p39Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            p39Var.d();
                        }
                        this.w = true;
                        return;
                    }
                }
                return;
            }
            removeCallbacks(this.p0);
            setIdleAnimationEnabled(false);
            if (this.y) {
                t0g t0gVar = this.n0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(t0gVar);
                    this.j0 = 0L;
                    Choreographer.getInstance().postFrameCallback(t0gVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(t0gVar);
                    this.j0 = 0L;
                    this.h0 = 0.0f;
                }
            } else if (z) {
                rt4 rt4Var = this.f;
                rt4Var.d = 0.0f;
                rt4Var.i = 0.0f;
                m(new aaf(this, i, (byte) 8));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        rt4 rt4Var = this.f;
        if (rt4Var != null) {
            rt4Var.f = this.a0 + this.P;
            return;
        }
        p39 p39Var = this.h;
        if (p39Var != null) {
            p39Var.setRotationY(this.a0 + this.P);
        }
    }

    public final void l(Runnable runnable) {
        this.g0 = runnable;
        if (this.f != null) {
            m(new u0g(this, (byte) 1));
        } else if (runnable != null) {
            post(new u0g(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        w0g w0gVar = this.d;
        if (w0gVar != null) {
            w0gVar.w = runnable;
            if (w0gVar.s && runnable != null) {
                w0gVar.w = null;
                runnable.run();
            }
        }
        v0g v0gVar = this.e;
        if (v0gVar != null) {
            v0gVar.e0 = runnable;
            if (!v0gVar.d0 || runnable == null) {
                return;
            }
            v0gVar.e0 = null;
            runnable.run();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.n = false;
        Choreographer.getInstance().removeFrameCallback(this.e0);
        eoa eoaVar = this.S;
        if (eoaVar != null) {
            eoaVar.d();
            this.S = null;
            setTranslationX(0.0f);
        }
        this.T = 0.0f;
        this.U = 0.0f;
        this.V = 0L;
        this.d0 = false;
        this.W = false;
        this.c0 = 0L;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
        k();
        j();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (isEnabled() && this.y && this.f != null && this.r) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft();
        int i3 = this.a;
        int resolveSize = View.resolveSize(getPaddingRight() + paddingLeft + i3, i);
        int resolveSize2 = View.resolveSize(getPaddingBottom() + getPaddingTop() + i3, i2);
        setMeasuredDimension(resolveSize, resolveSize2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.min((resolveSize - getPaddingLeft()) - getPaddingRight(), (resolveSize2 - getPaddingTop()) - getPaddingBottom())), TLObject.FLAG_30);
        this.c.measure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !this.y || this.f == null || !this.r) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.M.cancel();
                this.M = null;
            }
            this.h0 = 0.0f;
            this.H = motionEvent.getPointerId(0);
            this.I = motionEvent.getX();
            this.J = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a(3.0f);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.H);
                if (findPointerIndex < 0) {
                    e(true);
                    return true;
                }
                float f = 0.8f / pm.p;
                rt4 rt4Var = this.f;
                rt4Var.d = vd4.A(motionEvent.getX(findPointerIndex), this.I, f, rt4Var.d);
                rt4 rt4Var2 = this.f;
                rt4Var2.i = vd4.A(motionEvent.getY(findPointerIndex), this.J, f, rt4Var2.i);
                this.I = motionEvent.getX(findPointerIndex);
                this.J = motionEvent.getY(findPointerIndex);
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    if (this.H == -1) {
                        return false;
                    }
                } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.H) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.H = motionEvent.getPointerId(i);
                    this.I = motionEvent.getX(i);
                    this.J = motionEvent.getY(i);
                }
                return true;
            }
        }
        e(true);
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        j();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        j();
    }

    public void setContinuousRotation(float f) {
        this.f0 = f;
        g();
        setEnabled(false);
        p39 p39Var = this.h;
        if (p39Var != null) {
            p39Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.O = f;
        rt4 rt4Var = this.f;
        if (rt4Var != null) {
            rt4Var.g = f + this.Q;
            return;
        }
        p39 p39Var = this.h;
        if (p39Var != null) {
            p39Var.setRotation(f + this.Q);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        e(false);
    }

    public void setHeaderTilt(float f) {
        rt4 rt4Var = this.f;
        if (rt4Var != null) {
            rt4Var.j = f;
        }
    }

    public void setIntroProgress(float f) {
        float f2 = 1.0f - f;
        float f3 = (2.0f * f2) + 1.0f;
        this.c.setScaleX(f3);
        this.c.setScaleY(f3);
        if (this.f != null) {
            setRenderScale(f3 > 1.0f ? 3.5f : 1.0f);
        }
        this.P = f2 * (-720.0f);
        this.Q = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        rt4 rt4Var = this.f;
        if (rt4Var != null) {
            rt4Var.g = this.O + this.Q;
            return;
        }
        p39 p39Var = this.h;
        if (p39Var != null) {
            p39Var.setRotation(this.O + this.Q);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(ita itaVar) {
        w0g w0gVar = this.d;
        if (w0gVar != null) {
            w0gVar.setStarParticlesView(itaVar);
        }
        v0g v0gVar = this.e;
        if (v0gVar != null) {
            v0gVar.setStarParticlesView(itaVar);
        }
    }
}
