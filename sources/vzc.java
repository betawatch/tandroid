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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class vzc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public axa K;
    public float L;
    public float M;
    public float N;
    public float O;
    public axa P;
    public float Q;
    public float R;
    public long S;
    public boolean T;
    public float U;
    public float V;
    public long W;
    public final int a;
    public boolean a0;
    public final short b;
    public final rzc b0;
    public View c;
    public float c0;
    public uzc d;
    public Runnable d0;
    public tzc e;
    public float e0;
    public zv4 f;
    public double f0;
    public long g0;
    public x89 h;
    public float h0;
    public float i0;
    public float j0;
    public final rzc k0;
    public int l0;
    public final szc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [rzc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [rzc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vzc(int i, Context context, boolean z) {
        super(context);
        zv4 zv4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: rzc
            public final /* synthetic */ vzc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                vzc vzcVar = this.b;
                switch (b2) {
                    case 0:
                        if (vzcVar.n) {
                            float min = vzcVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            vzcVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = vzcVar.U;
                            float f2 = vzcVar.V;
                            vzcVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            vzcVar.V = f2 * exp;
                            vzcVar.k();
                            if (Math.abs(vzcVar.V) <= 0.5f) {
                                vzcVar.V = 0.0f;
                                vzcVar.a0 = false;
                                vzcVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(vzcVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (vzcVar.r && vzcVar.y && vzcVar.f != null) {
                            float min2 = vzcVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            vzcVar.g0 = j;
                            if (vzcVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = vzcVar.H;
                                float f4 = vzcVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = vzcVar.e0;
                                vzcVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                vzcVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + vzcVar.f0) % 6.283185307179586d;
                                vzcVar.f0 = d;
                                vzcVar.I = ((float) Math.sin(d)) * 9.0f;
                                vzcVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(vzcVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: rzc
            public final /* synthetic */ vzc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                vzc vzcVar = this.b;
                switch (b22) {
                    case 0:
                        if (vzcVar.n) {
                            float min = vzcVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            vzcVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = vzcVar.U;
                            float f2 = vzcVar.V;
                            vzcVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            vzcVar.V = f2 * exp;
                            vzcVar.k();
                            if (Math.abs(vzcVar.V) <= 0.5f) {
                                vzcVar.V = 0.0f;
                                vzcVar.a0 = false;
                                vzcVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(vzcVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (vzcVar.r && vzcVar.y && vzcVar.f != null) {
                            float min2 = vzcVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            vzcVar.g0 = j;
                            if (vzcVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = vzcVar.H;
                                float f4 = vzcVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = vzcVar.e0;
                                vzcVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                vzcVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + vzcVar.f0) % 6.283185307179586d;
                                vzcVar.f0 = d;
                                vzcVar.I = ((float) Math.sin(d)) * 9.0f;
                                vzcVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(vzcVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new szc(this, (byte) 0);
        int M = pl.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && tla.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    tzc tzcVar = new tzc(this, context);
                    this.e = tzcVar;
                    zv4 zv4Var2 = tzcVar.b;
                    this.f = zv4Var2;
                    zv4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    uzc uzcVar = new uzc(this, context);
                    this.d = uzcVar;
                    this.f = uzcVar.a;
                    this.c = uzcVar;
                }
                zv4Var = this.f;
                if (zv4Var != null) {
                    zv4Var.z = lvb.Wk;
                    zv4Var.A = lvb.Xk;
                    zv4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        zv4Var = this.f;
        if (zv4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        uzc uzcVar = this.d;
        if (uzcVar != null) {
            uzcVar.setIdleAnimationEnabled(z);
        }
        tzc tzcVar = this.e;
        if (tzcVar != null) {
            tzcVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        uzc uzcVar = this.d;
        if (uzcVar != null) {
            uzcVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        uzc uzcVar = this.d;
        if (uzcVar != null) {
            uzcVar.setPaused(z);
        }
        tzc tzcVar = this.e;
        if (tzcVar != null) {
            tzcVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            axa axaVar = new axa(new zn4(this.c.getScaleX()));
            this.K = axaVar;
            bxa bxaVar = new bxa(f);
            bxaVar.a(0.55f);
            bxaVar.b(280.0f);
            axaVar.m = bxaVar;
            this.K.f(0.001f);
            this.K.b(new qzc(this, (byte) 0));
            this.K.a(new gx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        zv4 zv4Var = this.f;
        if (zv4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        zv4Var.d = tg4.A(1.0f, f3, f2, f);
        zv4Var.i = tg4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(vzc vzcVar) {
        zv4 zv4Var;
        if (vzcVar == null || (zv4Var = vzcVar.f) == null || this.f == null) {
            return;
        }
        this.H = zv4Var.d;
        this.I = zv4Var.i;
        b();
    }

    public final void d() {
        x89 x89Var = new x89(getContext());
        this.h = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        x89 x89Var2 = this.h;
        short s = this.b;
        x89Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new dya(this, (byte) 27));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (this.f != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(r0.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(j63.h);
                    this.J.addUpdateListener(new wwb(this, (byte) 21));
                    this.J.addListener(new qwc(this, (byte) 4));
                    this.J.start();
                } else {
                    this.j0 = 1.0f;
                    this.i0 = 0.0f;
                    this.h0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.J) != null) {
            valueAnimator.removeAllListeners();
            this.J.cancel();
            this.J = null;
            this.j0 = 1.0f;
            this.i0 = 0.0f;
            this.h0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            axa axaVar = this.K;
            if (axaVar != null) {
                axaVar.d();
                this.K = null;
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
        removeCallbacks(this.m0);
        setClickable(false);
        if (this.f != null) {
            uzc uzcVar = this.d;
            if (uzcVar != null) {
                uzcVar.K = 3.5f;
                uzcVar.a.h = uzcVar.J / 3.5f;
                uzcVar.f();
            }
            setIdleAnimationEnabled(false);
            zv4 zv4Var = this.f;
            this.H = zv4Var.d;
            this.I = zv4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                rzc rzcVar = this.k0;
                choreographer.removeFrameCallback(rzcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(rzcVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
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
            this.l0++;
            removeCallbacks(this.m0);
            Choreographer.getInstance().removeFrameCallback(this.k0);
            this.g0 = 0L;
            this.e0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            uzc uzcVar = this.d;
            if (uzcVar != null) {
                uzcVar.setPaused(true);
                uzcVar.onPause();
            }
            tzc tzcVar = this.e;
            if (tzcVar != null) {
                tzcVar.o();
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
            if (this.c0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.d0;
            this.d0 = null;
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
            int i = this.l0 + 1;
            this.l0 = i;
            if (this.f == null) {
                x89 x89Var = this.h;
                if (x89Var != null) {
                    if (!z) {
                        this.x = x89Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            x89Var.d();
                        }
                        this.w = true;
                        return;
                    }
                }
                return;
            }
            removeCallbacks(this.m0);
            setIdleAnimationEnabled(false);
            if (this.y) {
                rzc rzcVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(rzcVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(rzcVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(rzcVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                zv4 zv4Var = this.f;
                zv4Var.d = 0.0f;
                zv4Var.i = 0.0f;
                m(new eqc(this, i, (byte) 4));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        zv4 zv4Var = this.f;
        if (zv4Var != null) {
            zv4Var.f = this.U + this.M;
            return;
        }
        x89 x89Var = this.h;
        if (x89Var != null) {
            x89Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new szc(this, (byte) 1));
        } else if (runnable != null) {
            post(new szc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        uzc uzcVar = this.d;
        if (uzcVar != null) {
            uzcVar.w = runnable;
            if (uzcVar.s && runnable != null) {
                uzcVar.w = null;
                runnable.run();
            }
        }
        tzc tzcVar = this.e;
        if (tzcVar != null) {
            tzcVar.b0 = runnable;
            if (!tzcVar.a0 || runnable == null) {
                return;
            }
            tzcVar.b0 = null;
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
        Choreographer.getInstance().removeFrameCallback(this.b0);
        axa axaVar = this.P;
        if (axaVar != null) {
            axaVar.d();
            this.P = null;
            setTranslationX(0.0f);
        }
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = 0L;
        this.a0 = false;
        this.T = false;
        this.W = 0L;
        this.V = 0.0f;
        this.U = 0.0f;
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
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
                this.J = null;
            }
            this.e0 = 0.0f;
            this.E = motionEvent.getPointerId(0);
            this.F = motionEvent.getX();
            this.G = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a(3.0f);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.E);
                if (findPointerIndex < 0) {
                    e(true);
                    return true;
                }
                float f = 0.8f / pl.p;
                zv4 zv4Var = this.f;
                zv4Var.d = tg4.A(motionEvent.getX(findPointerIndex), this.F, f, zv4Var.d);
                zv4 zv4Var2 = this.f;
                zv4Var2.i = tg4.A(motionEvent.getY(findPointerIndex), this.G, f, zv4Var2.i);
                this.F = motionEvent.getX(findPointerIndex);
                this.G = motionEvent.getY(findPointerIndex);
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    if (this.E == -1) {
                        return false;
                    }
                } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.E) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.E = motionEvent.getPointerId(i);
                    this.F = motionEvent.getX(i);
                    this.G = motionEvent.getY(i);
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
        this.c0 = f;
        g();
        setEnabled(false);
        x89 x89Var = this.h;
        if (x89Var != null) {
            x89Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        zv4 zv4Var = this.f;
        if (zv4Var != null) {
            zv4Var.g = f + this.N;
            return;
        }
        x89 x89Var = this.h;
        if (x89Var != null) {
            x89Var.setRotation(f + this.N);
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
        zv4 zv4Var = this.f;
        if (zv4Var != null) {
            zv4Var.j = f;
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
        this.M = f2 * (-720.0f);
        this.N = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        zv4 zv4Var = this.f;
        if (zv4Var != null) {
            zv4Var.g = this.L + this.N;
            return;
        }
        x89 x89Var = this.h;
        if (x89Var != null) {
            x89Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(k2b k2bVar) {
        uzc uzcVar = this.d;
        if (uzcVar != null) {
            uzcVar.setStarParticlesView(k2bVar);
        }
        tzc tzcVar = this.e;
        if (tzcVar != null) {
            tzcVar.setStarParticlesView(k2bVar);
        }
    }
}
