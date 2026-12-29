// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zj3 extends FrameLayout {
    public bwa H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final jgb S;
    public float T;
    public float U;
    public nc9 V;
    public rj3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public fx0 e;
    public final sn e0;
    public k2d f;
    public final /* synthetic */ rl3 f0;
    public bxb h;
    public final sd0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final sd0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(rl3 rl3Var, Context context) {
        super(context);
        this.f0 = rl3Var;
        this.n = new sd0((ule) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new sd0((ule) null);
        this.x = true;
        jgb jgbVar = new jgb(null, true);
        this.S = jgbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new sn(this, 0L, 350L, i63.h);
        jgbVar.o = rl3Var.b == 1;
        jgbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, euh.c(-2.0f, -1));
        imageReceiver.o0(nm.M(48.0f) / 2);
        imageReceiver2.o0(nm.M(48.0f) / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() == null || getParent().getParent() == null || getParent().getParent().getParent() == null) {
            return;
        }
        ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
    }

    public final void b() {
        bwa bwaVar = new bwa(getContext());
        this.H = bwaVar;
        bwaVar.setTypeface(nm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        ex7.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, euh.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(nm.M(48.0f) / 2);
        this.s.o0(nm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        rl3 rl3Var = this.f0;
        Paint paint = rl3Var.L;
        int i = rl3Var.b;
        Paint paint2 = rl3Var.K;
        xfb xfbVar = rl3Var.s;
        Drawable drawable = rl3Var.c;
        if (this.J && !xfbVar.J(this.I) && Utilities.y(xfbVar.E(this.I))) {
            float M = f + nm.M(16.0f);
            float M2 = f2 + nm.M(16.0f);
            paint2.setColor(yle.q1(f3, rl3Var.f(yle.Ql)));
            if (i == 0) {
                paint.setColor(yle.q1(f3, rl3Var.f(yle.m8)));
            } else {
                paint.setColor(yle.q1(f3, rl3Var.f(yle.G8)));
            }
            canvas.drawCircle(M, M2, nm.M(11.0f), paint);
            canvas.drawCircle(M, M2, nm.M(9.0f), paint2);
            int f4 = rl3Var.f(i == 0 ? yle.m8 : yle.G8);
            if (f4 != rl3Var.e) {
                rl3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        rl3 rl3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            rl3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(rl3Var.R / rl3Var.F0, 1.0f, 0.0f);
        this.U = i;
        float f5 = i * this.T;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f5);
        frameLayout.setVisibility(f5 > 0.0f ? 0 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0223  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        float f;
        Canvas canvas2;
        Drawable drawable;
        float f2;
        ImageReceiver imageReceiver2;
        float f3;
        ?? r11;
        jgb jgbVar;
        float size;
        boolean z;
        int i;
        float f4;
        float f5;
        boolean z2;
        float f6;
        boolean z3;
        boolean[] zArr;
        ImageReceiver imageReceiver3;
        boolean z4;
        nc9 nc9Var;
        float M = nm.M(48.0f);
        float M2 = nm.M(26.33f);
        float M3 = nm.M(8.0f);
        rl3 rl3Var = this.f0;
        int i2 = rl3Var.b;
        xfb xfbVar = rl3Var.s;
        Paint paint = rl3Var.L;
        float i3 = Utilities.i(rl3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((rl3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * nm.M(16.0f);
        }
        float V1 = nm.V1(M + i3, M2, this.N);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = nm.V1(measuredWidth, 0.0f, this.N);
        float V13 = nm.V1(nm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        jgb jgbVar2 = this.S;
        jgbVar2.a = true;
        RectF rectF = jgbVar2.F;
        if (!jgbVar2.p) {
            jgbVar2.e = 1.0f - rl3Var.h0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        jgbVar2.G = nm.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.o0((int) f7);
        float f9 = V12 + f7;
        this.P = f9;
        float f10 = V13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(rl3Var.f(yle.m8));
        } else {
            paint.setColor(rl3Var.f(yle.G8));
        }
        if (this.N != 0.0f) {
            imageReceiver = imageReceiver4;
            f = V12;
            canvas.drawCircle(this.P, this.Q, nm.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = V12;
        }
        canvas.save();
        float f11 = this.P;
        float f12 = this.Q;
        float f13 = this.a0;
        canvas.scale(f13, f13, f11, f12);
        if (this.V == null) {
            this.V = rl3Var.n;
        }
        ArrayList arrayList = (ArrayList) xfbVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            jgbVar = jgbVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((wfb) arrayList.get(i5)).h;
            }
            size = (xfbVar.d + f14) / (arrayList.size() + r2);
            z = ((wfb) h50.g(1, arrayList)).K;
            rl3Var.q0 = z;
        } else {
            if (!this.d0 || (nc9Var = this.V) == null || nc9Var.f >= 0.98f) {
                float e = this.e0.e(this.K);
                if (this.x) {
                    if (this.d0) {
                        jgbVar2.p = true;
                        jgbVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new jt1(this, (byte) 20));
                        ofFloat.addListener(new dh2((Object) this, (byte) 10));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * jgbVar2.e;
                    jgbVar2.b = !this.d0;
                    if (!this.c && rl3Var.r0 <= 0.0f) {
                        if (nm.Y1(i63.g.getInterpolation(this.N), getMeasuredWidth(), nm.M(16.0f)) < (nm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            jgbVar2.f = f6;
                            jgbVar2.l = this.c;
                            jgbVar2.m = this.d;
                            jgbVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                jgbVar2.s = this.M;
                            } else {
                                jgbVar2.s = 0L;
                            }
                            jgbVar = jgbVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                mgb.i(j, canvas2, imageReceiver3, xfbVar.J(j), jgbVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                mgb.i(j, canvas2, imageReceiver3, xfbVar.I(), jgbVar);
                            }
                            if (f15 > 0.0f) {
                                if (mgb.d == null) {
                                    b95 b95Var = new b95();
                                    mgb.d = b95Var;
                                    b95Var.a = true;
                                    b95Var.b = true;
                                    b95Var.c.setStrokeWidth(nm.O(2.0f));
                                    mgb.d.c.setStyle(Paint.Style.STROKE);
                                    mgb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = yle.v0(zArr, yle.gk, z4);
                                int v02 = yle.v0(zArr, yle.k7, z4);
                                mgb.d.d(so2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                mgb.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = mgb.d.c;
                                paint2.setStrokeWidth(nm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, jgbVar.b() * (f7 + nm.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    jgbVar2.f = f6;
                    jgbVar2.l = this.c;
                    jgbVar2.m = this.d;
                    jgbVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    jgbVar2.s = 0L;
                    jgbVar = jgbVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    jgbVar = jgbVar2;
                    f2 = f8;
                    f5 = i4;
                    f3 = f;
                    z2 = 0;
                }
                this.d0 = z2;
                i = z2;
                if (this.x) {
                    canvas2.save();
                    float f16 = 1.0f - f5;
                    canvas2.scale(f16, f16, this.P + nm.M(16.0f), this.Q + nm.M(16.0f));
                    c(canvas2, this.P, this.Q, 1.0f);
                    float f17 = this.P;
                    float f18 = this.Q;
                    if (e > 0.0f) {
                        float M4 = f17 + nm.M(17.0f);
                        float M5 = f18 + nm.M(17.0f);
                        Paint paint3 = rl3Var.K;
                        paint3.setColor(yle.q1(e, rl3Var.f(yle.k7)));
                        if (i2 == 0) {
                            paint.setColor(yle.q1(e, rl3Var.f(yle.m8)));
                        } else {
                            paint.setColor(yle.q1(e, rl3Var.f(yle.G8)));
                        }
                        float interpolation = i63.k.getInterpolation(e) * nm.M(9.0f);
                        canvas2.drawCircle(M4, M5, nm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(yle.q1(e, rl3Var.getTextColor()));
                        RectF rectF2 = nm.P;
                        rectF2.set(M4 - nm.M(1.0f), M5 - nm.O(4.6f), nm.M(1.0f) + M4, nm.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, nm.M(3.0f), nm.M(3.0f), paint3);
                        rectF2.set(M4 - nm.M(1.0f), nm.O(2.6f) + M5, M4 + nm.M(1.0f), nm.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, nm.M(3.0f), nm.M(3.0f), paint3);
                    }
                    canvas2.restore();
                    i = z2;
                }
                canvas2.restore();
                if (this.L || this.O <= 0.0f) {
                    f4 = f3;
                } else {
                    ImageReceiver imageReceiver5 = this.s;
                    f4 = f3;
                    imageReceiver5.g0(f4, V13, V1, V1);
                    imageReceiver5.setAlpha(this.O);
                    imageReceiver5.g(canvas2);
                }
                float M6 = ((1.0f - this.N) * nm.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.R) {
                    if (this.J) {
                        this.T = 1.0f;
                    } else {
                        r15 = jgbVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = rl3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            jgbVar = jgbVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            nc9 nc9Var2 = rl3Var.n;
            if (nc9Var2 != null) {
                this.V = nc9Var2;
            } else {
                nc9 nc9Var3 = new nc9(this);
                this.V = nc9Var3;
                rl3Var.n = nc9Var3;
                nc9Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(jgbVar.b(), jgbVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.i0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? mgb.o(imageReceiver2) : mgb.t(imageReceiver2, true);
        o.setAlpha(ex7.d4);
        nc9 nc9Var4 = this.V;
        nc9Var4.r = o;
        nc9Var4.f((int) (imageReceiver2.O0 - nm.M(3.0f)), (int) (imageReceiver2.P0 - nm.M(3.0f)), (int) (imageReceiver2.v() + nm.M(3.0f)), (int) (imageReceiver2.w() + nm.M(3.0f)));
        this.V.e(this.d0, Utilities.i(size, 1.0f, 0.0f));
        if (imageReceiver2.U0) {
            this.V.a(canvas2);
        }
        this.d0 = true;
        invalidate();
        i = r11;
        canvas2.restore();
        if (this.L) {
        }
        f4 = f3;
        float M62 = ((1.0f - this.N) * nm.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.R) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = nm.M(48.0f);
        float M2 = nm.M(26.33f);
        return nm.V1(nm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.f0.g0) + (nm.V1(M, M2, this.N) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            rl3 rl3Var = this.f0;
            tj3 tj3Var = rl3Var.r;
            if (parent == tj3Var) {
                tj3Var.invalidate();
            } else {
                rl3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.H();
        this.s.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.J();
        this.s.J();
        this.S.g();
        fx0 fx0Var = this.e;
        if (fx0Var != null) {
            fx0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? nm.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        bxb bxbVar;
        if (this.M != j) {
            this.M = j;
            boolean z = j != -1;
            this.L = z;
            ImageReceiver imageReceiver = this.s;
            if (!z) {
                imageReceiver.f();
                return;
            }
            int i = this.f0.f;
            if (j > 0) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                this.f = b2;
                this.h = null;
                bxbVar = b2;
            } else {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                this.h = O0;
                this.f = null;
                bxbVar = O0;
            }
            if (bxbVar != null) {
                sd0 sd0Var = this.w;
                sd0Var.q(bxbVar);
                imageReceiver.S(bxbVar, sd0Var, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDialogId(long j) {
        bxb bxbVar;
        wfb wfbVar;
        rl3 rl3Var = this.f0;
        int i = rl3Var.f;
        xfb xfbVar = rl3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            xfbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == t9f.h(i).e();
        this.K = xfbVar.P(j);
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            this.f = b2;
            this.h = null;
            bxbVar = b2;
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            this.h = O0;
            this.f = null;
            bxbVar = O0;
        }
        ImageReceiver imageReceiver = this.r;
        if (bxbVar == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        sd0 sd0Var = this.n;
        sd0Var.q(bxbVar);
        imageReceiver.S(bxbVar, sd0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (xfbVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(fj6.M0(2131750768, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.y(xfbVar.E(j))) {
            this.H.setTextSize(10);
            mgb.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) xfbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                wfbVar = (wfb) values.iterator().next();
                if (wfbVar == null) {
                    this.H.setTextSize(10);
                    mgb.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        bwa bwaVar = this.H;
                        b();
                        ValueAnimator valueAnimator = rl3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            rl3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        rl3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new rl(this, bwaVar, (byte) 13));
                        rl3Var.n0.addListener(new u5((Object) this, (Object) bwaVar, (byte) 19));
                        rl3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(nm.M(5.0f));
                        rl3Var.o0 = new yj3(this, b);
                    }
                    nm.i3(rl3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(fj6.M0(2131747902, null), false);
                    return;
                }
                k2d k2dVar = this.f;
                bwa bwaVar2 = this.H;
                if (k2dVar == null) {
                    bwaVar2.setTextSize(11);
                    this.H.l(h50.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                bwaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.H.l(h50.f(this.H, str2, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                if (this.W == null) {
                    Drawable mutate = rl3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = rl3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    rj3 rj3Var = new rj3(rl3Var, mutate, mutate2, mutate, mutate2);
                    rj3Var.x = true;
                    this.W = rj3Var;
                }
                this.H.l(h50.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        wfbVar = null;
        if (wfbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        jgb jgbVar = this.S;
        if (z && jgbVar.H == null) {
            jgbVar.H = new m61(this, 1.5f, 5.0f);
        }
        m61 m61Var = jgbVar.H;
        if (m61Var != null) {
            m61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            rl3 rl3Var = this.f0;
            tj3 tj3Var = rl3Var.r;
            if (parent == tj3Var) {
                tj3Var.invalidate();
            }
            rl3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
