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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class yj3 extends FrameLayout {
    public hua H;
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
    public final qeb S;
    public float T;
    public float U;
    public ua9 V;
    public qj3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public ex0 e;
    public final sn e0;
    public qzc f;
    public final /* synthetic */ ql3 f0;
    public tub h;
    public final sd0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final sd0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj3(ql3 ql3Var, Context context) {
        super(context);
        this.f0 = ql3Var;
        this.n = new sd0((wie) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new sd0((wie) null);
        this.x = true;
        qeb qebVar = new qeb(null, true);
        this.S = qebVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new sn(this, 0L, 350L, h63.h);
        qebVar.o = ql3Var.b == 1;
        qebVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, nqh.c(-2.0f, -1));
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
        hua huaVar = new hua(getContext());
        this.H = huaVar;
        huaVar.setTypeface(nm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        yv7.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, nqh.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(nm.M(48.0f) / 2);
        this.s.o0(nm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        ql3 ql3Var = this.f0;
        Paint paint = ql3Var.L;
        int i = ql3Var.b;
        Paint paint2 = ql3Var.K;
        deb debVar = ql3Var.s;
        Drawable drawable = ql3Var.c;
        if (this.J && !debVar.J(this.I) && Utilities.y(debVar.E(this.I))) {
            float M = f + nm.M(16.0f);
            float M2 = f2 + nm.M(16.0f);
            paint2.setColor(aje.q1(f3, ql3Var.f(aje.Ql)));
            if (i == 0) {
                paint.setColor(aje.q1(f3, ql3Var.f(aje.m8)));
            } else {
                paint.setColor(aje.q1(f3, ql3Var.f(aje.G8)));
            }
            canvas.drawCircle(M, M2, nm.M(11.0f), paint);
            canvas.drawCircle(M, M2, nm.M(9.0f), paint2);
            int f4 = ql3Var.f(i == 0 ? aje.m8 : aje.G8);
            if (f4 != ql3Var.e) {
                ql3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        ql3 ql3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            ql3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(ql3Var.R / ql3Var.F0, 1.0f, 0.0f);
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
        qeb qebVar;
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
        ua9 ua9Var;
        float M = nm.M(48.0f);
        float M2 = nm.M(26.33f);
        float M3 = nm.M(8.0f);
        ql3 ql3Var = this.f0;
        int i2 = ql3Var.b;
        deb debVar = ql3Var.s;
        Paint paint = ql3Var.L;
        float i3 = Utilities.i(ql3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((ql3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * nm.M(16.0f);
        }
        float V1 = nm.V1(M + i3, M2, this.N);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = nm.V1(measuredWidth, 0.0f, this.N);
        float V13 = nm.V1(nm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        qeb qebVar2 = this.S;
        qebVar2.a = true;
        RectF rectF = qebVar2.F;
        if (!qebVar2.p) {
            qebVar2.e = 1.0f - ql3Var.h0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        qebVar2.G = nm.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.o0((int) f7);
        float f9 = V12 + f7;
        this.P = f9;
        float f10 = V13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(ql3Var.f(aje.m8));
        } else {
            paint.setColor(ql3Var.f(aje.G8));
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
            this.V = ql3Var.n;
        }
        ArrayList arrayList = (ArrayList) debVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            qebVar = qebVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((ceb) arrayList.get(i5)).h;
            }
            size = (debVar.d + f14) / (arrayList.size() + r2);
            z = ((ceb) h50.g(1, arrayList)).K;
            ql3Var.q0 = z;
        } else {
            if (!this.d0 || (ua9Var = this.V) == null || ua9Var.f >= 0.98f) {
                float e = this.e0.e(this.K);
                if (this.x) {
                    if (this.d0) {
                        qebVar2.p = true;
                        qebVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ht1(this, (byte) 20));
                        ofFloat.addListener(new ch2((Object) this, (byte) 10));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * qebVar2.e;
                    qebVar2.b = !this.d0;
                    if (!this.c && ql3Var.r0 <= 0.0f) {
                        if (nm.Y1(h63.g.getInterpolation(this.N), getMeasuredWidth(), nm.M(16.0f)) < (nm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            qebVar2.f = f6;
                            qebVar2.l = this.c;
                            qebVar2.m = this.d;
                            qebVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                qebVar2.s = this.M;
                            } else {
                                qebVar2.s = 0L;
                            }
                            qebVar = qebVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                teb.i(j, canvas2, imageReceiver3, debVar.J(j), qebVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                teb.i(j, canvas2, imageReceiver3, debVar.I(), qebVar);
                            }
                            if (f15 > 0.0f) {
                                if (teb.d == null) {
                                    a95 a95Var = new a95();
                                    teb.d = a95Var;
                                    a95Var.a = true;
                                    a95Var.b = true;
                                    a95Var.c.setStrokeWidth(nm.O(2.0f));
                                    teb.d.c.setStyle(Paint.Style.STROKE);
                                    teb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = aje.v0(zArr, aje.gk, z4);
                                int v02 = aje.v0(zArr, aje.k7, z4);
                                teb.d.d(ro2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                teb.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = teb.d.c;
                                paint2.setStrokeWidth(nm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, qebVar.b() * (f7 + nm.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    qebVar2.f = f6;
                    qebVar2.l = this.c;
                    qebVar2.m = this.d;
                    qebVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    qebVar2.s = 0L;
                    qebVar = qebVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    qebVar = qebVar2;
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
                        Paint paint3 = ql3Var.K;
                        paint3.setColor(aje.q1(e, ql3Var.f(aje.k7)));
                        if (i2 == 0) {
                            paint.setColor(aje.q1(e, ql3Var.f(aje.m8)));
                        } else {
                            paint.setColor(aje.q1(e, ql3Var.f(aje.G8)));
                        }
                        float interpolation = h63.k.getInterpolation(e) * nm.M(9.0f);
                        canvas2.drawCircle(M4, M5, nm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(aje.q1(e, ql3Var.getTextColor()));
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
                        r15 = qebVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = ql3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            qebVar = qebVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            ua9 ua9Var2 = ql3Var.n;
            if (ua9Var2 != null) {
                this.V = ua9Var2;
            } else {
                ua9 ua9Var3 = new ua9(this);
                this.V = ua9Var3;
                ql3Var.n = ua9Var3;
                ua9Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(qebVar.b(), qebVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.i0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? teb.o(imageReceiver2) : teb.t(imageReceiver2, true);
        o.setAlpha(yv7.d4);
        ua9 ua9Var4 = this.V;
        ua9Var4.r = o;
        ua9Var4.f((int) (imageReceiver2.O0 - nm.M(3.0f)), (int) (imageReceiver2.P0 - nm.M(3.0f)), (int) (imageReceiver2.v() + nm.M(3.0f)), (int) (imageReceiver2.w() + nm.M(3.0f)));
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
            ql3 ql3Var = this.f0;
            sj3 sj3Var = ql3Var.r;
            if (parent == sj3Var) {
                sj3Var.invalidate();
            } else {
                ql3Var.invalidate();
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
        ex0 ex0Var = this.e;
        if (ex0Var != null) {
            ex0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? nm.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        tub tubVar;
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
                qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                this.f = b2;
                this.h = null;
                tubVar = b2;
            } else {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                this.h = O0;
                this.f = null;
                tubVar = O0;
            }
            if (tubVar != null) {
                sd0 sd0Var = this.w;
                sd0Var.q(tubVar);
                imageReceiver.S(tubVar, sd0Var, null);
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
        tub tubVar;
        ceb cebVar;
        ql3 ql3Var = this.f0;
        int i = ql3Var.f;
        deb debVar = ql3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            debVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == b6f.h(i).e();
        this.K = debVar.P(j);
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            this.f = b2;
            this.h = null;
            tubVar = b2;
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            this.h = O0;
            this.f = null;
            tubVar = O0;
        }
        ImageReceiver imageReceiver = this.r;
        if (tubVar == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        sd0 sd0Var = this.n;
        sd0Var.q(tubVar);
        imageReceiver.S(tubVar, sd0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (debVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(ki6.M0(2131750768, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.y(debVar.E(j))) {
            this.H.setTextSize(10);
            teb.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) debVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                cebVar = (ceb) values.iterator().next();
                if (cebVar == null) {
                    this.H.setTextSize(10);
                    teb.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        hua huaVar = this.H;
                        b();
                        ValueAnimator valueAnimator = ql3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ql3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ql3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new rl(this, huaVar, (byte) 13));
                        ql3Var.n0.addListener(new u5((Object) this, (Object) huaVar, (byte) 19));
                        ql3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(nm.M(5.0f));
                        ql3Var.o0 = new xj3(this, b);
                    }
                    nm.i3(ql3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(ki6.M0(2131747935, null), false);
                    return;
                }
                qzc qzcVar = this.f;
                hua huaVar2 = this.H;
                if (qzcVar == null) {
                    huaVar2.setTextSize(11);
                    this.H.l(h50.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                huaVar2.setTextSize(11);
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
                    Drawable mutate = ql3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = ql3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    qj3 qj3Var = new qj3(ql3Var, mutate, mutate2, mutate, mutate2);
                    qj3Var.x = true;
                    this.W = qj3Var;
                }
                this.H.l(h50.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        cebVar = null;
        if (cebVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        qeb qebVar = this.S;
        if (z && qebVar.H == null) {
            qebVar.H = new l61(this, 1.5f, 5.0f);
        }
        l61 l61Var = qebVar.H;
        if (l61Var != null) {
            l61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            ql3 ql3Var = this.f0;
            sj3 sj3Var = ql3Var.r;
            if (parent == sj3Var) {
                sj3Var.invalidate();
            }
            ql3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
