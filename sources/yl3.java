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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yl3 extends FrameLayout {
    public t3b H;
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
    public final job S;
    public float T;
    public float U;
    public gi9 V;
    public rl3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public kx0 e;
    public final hn e0;
    public TLRPC.User f;
    public final /* synthetic */ qn3 f0;
    public TLRPC.Chat h;
    public final ld0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final ld0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl3(qn3 qn3Var, Context context) {
        super(context);
        this.f0 = qn3Var;
        this.n = new ld0((f6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new ld0((f6c) null);
        this.x = true;
        job jobVar = new job(null, true);
        this.S = jobVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new hn(this, 0L, 350L, i83.h);
        jobVar.o = qn3Var.b == 1;
        jobVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, zdf.c(-2.0f, -1));
        imageReceiver.p0(cm.M(48.0f) / 2);
        imageReceiver2.p0(cm.M(48.0f) / 2);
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
        t3b t3bVar = new t3b(getContext());
        this.H = t3bVar;
        t3bVar.setTypeface(cm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        v18.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, zdf.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(cm.M(48.0f) / 2);
        this.s.p0(cm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        qn3 qn3Var = this.f0;
        Paint paint = qn3Var.L;
        int i = qn3Var.b;
        Paint paint2 = qn3Var.K;
        vnb vnbVar = qn3Var.s;
        Drawable drawable = qn3Var.c;
        if (this.J && !vnbVar.J(this.I) && Utilities.x(vnbVar.E(this.I))) {
            float M = f + cm.M(16.0f);
            float M2 = f2 + cm.M(16.0f);
            paint2.setColor(j6c.p1(f3, qn3Var.f(j6c.Ql)));
            if (i == 0) {
                paint.setColor(j6c.p1(f3, qn3Var.f(j6c.m8)));
            } else {
                paint.setColor(j6c.p1(f3, qn3Var.f(j6c.G8)));
            }
            canvas.drawCircle(M, M2, cm.M(11.0f), paint);
            canvas.drawCircle(M, M2, cm.M(9.0f), paint2);
            int f4 = qn3Var.f(i == 0 ? j6c.m8 : j6c.G8);
            if (f4 != qn3Var.e) {
                qn3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        qn3 qn3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            qn3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(qn3Var.R / qn3Var.F0, 1.0f, 0.0f);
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
        job jobVar;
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
        gi9 gi9Var;
        float M = cm.M(48.0f);
        float M2 = cm.M(26.33f);
        float M3 = cm.M(8.0f);
        qn3 qn3Var = this.f0;
        int i2 = qn3Var.b;
        vnb vnbVar = qn3Var.s;
        Paint paint = qn3Var.L;
        float i3 = Utilities.i(qn3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((qn3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * cm.M(16.0f);
        }
        float U1 = cm.U1(M + i3, M2, this.N);
        float f7 = U1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float U12 = cm.U1(measuredWidth, 0.0f, this.N);
        float U13 = cm.U1(cm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        job jobVar2 = this.S;
        jobVar2.a = true;
        RectF rectF = jobVar2.F;
        if (!jobVar2.p) {
            jobVar2.e = 1.0f - qn3Var.h0;
        }
        float f8 = U13 + U1;
        rectF.set(U12, U13, U12 + U1, f8);
        jobVar2.G = cm.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.p0((int) f7);
        float f9 = U12 + f7;
        this.P = f9;
        float f10 = U13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(qn3Var.f(j6c.m8));
        } else {
            paint.setColor(qn3Var.f(j6c.G8));
        }
        if (this.N != 0.0f) {
            imageReceiver = imageReceiver4;
            f = U12;
            canvas.drawCircle(this.P, this.Q, cm.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = U12;
        }
        canvas.save();
        float f11 = this.P;
        float f12 = this.Q;
        float f13 = this.a0;
        canvas.scale(f13, f13, f11, f12);
        if (this.V == null) {
            this.V = qn3Var.n;
        }
        ArrayList arrayList = (ArrayList) vnbVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            jobVar = jobVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((unb) arrayList.get(i5)).h;
            }
            size = (vnbVar.d + f14) / (arrayList.size() + r2);
            z = ((unb) y40.g(1, arrayList)).K;
            qn3Var.q0 = z;
        } else {
            if (!this.d0 || (gi9Var = this.V) == null || gi9Var.f >= 0.98f) {
                float d = this.e0.d(this.K);
                if (this.x) {
                    if (this.d0) {
                        jobVar2.p = true;
                        jobVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new h12(this, (byte) 19));
                        ofFloat.addListener(new bk2(this, (byte) 9));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * jobVar2.e;
                    jobVar2.b = !this.d0;
                    if (!this.c && qn3Var.r0 <= 0.0f) {
                        if (cm.X1(i83.g.getInterpolation(this.N), getMeasuredWidth(), cm.M(16.0f)) < (cm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            jobVar2.f = f6;
                            jobVar2.l = this.c;
                            jobVar2.m = this.d;
                            jobVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                jobVar2.s = this.M;
                            } else {
                                jobVar2.s = 0L;
                            }
                            jobVar = jobVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                mob.i(j, canvas2, imageReceiver3, vnbVar.J(j), jobVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                mob.i(j, canvas2, imageReceiver3, vnbVar.I(), jobVar);
                            }
                            if (f15 > 0.0f) {
                                if (mob.d == null) {
                                    ac5 ac5Var = new ac5();
                                    mob.d = ac5Var;
                                    ac5Var.a = true;
                                    ac5Var.b = true;
                                    ac5Var.c.setStrokeWidth(cm.O(2.0f));
                                    mob.d.c.setStyle(Paint.Style.STROKE);
                                    mob.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = j6c.v0(zArr, j6c.gk, z4);
                                int v02 = j6c.v0(zArr, j6c.k7, z4);
                                mob.d.d(lq2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                mob.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = mob.d.c;
                                paint2.setStrokeWidth(cm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, jobVar.b() * (f7 + cm.M(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    jobVar2.f = f6;
                    jobVar2.l = this.c;
                    jobVar2.m = this.d;
                    jobVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    jobVar2.s = 0L;
                    jobVar = jobVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    jobVar = jobVar2;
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
                    canvas2.scale(f16, f16, this.P + cm.M(16.0f), this.Q + cm.M(16.0f));
                    c(canvas2, this.P, this.Q, 1.0f);
                    float f17 = this.P;
                    float f18 = this.Q;
                    if (d > 0.0f) {
                        float M4 = f17 + cm.M(17.0f);
                        float M5 = f18 + cm.M(17.0f);
                        Paint paint3 = qn3Var.K;
                        paint3.setColor(j6c.p1(d, qn3Var.f(j6c.k7)));
                        if (i2 == 0) {
                            paint.setColor(j6c.p1(d, qn3Var.f(j6c.m8)));
                        } else {
                            paint.setColor(j6c.p1(d, qn3Var.f(j6c.G8)));
                        }
                        float interpolation = i83.k.getInterpolation(d) * cm.M(9.0f);
                        canvas2.drawCircle(M4, M5, cm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(j6c.p1(d, qn3Var.getTextColor()));
                        RectF rectF2 = cm.P;
                        rectF2.set(M4 - cm.M(1.0f), M5 - cm.O(4.6f), cm.M(1.0f) + M4, cm.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, cm.M(3.0f), cm.M(3.0f), paint3);
                        rectF2.set(M4 - cm.M(1.0f), cm.O(2.6f) + M5, M4 + cm.M(1.0f), cm.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, cm.M(3.0f), cm.M(3.0f), paint3);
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
                    imageReceiver5.h0(f4, U13, U1, U1);
                    imageReceiver5.setAlpha(this.O);
                    imageReceiver5.g(canvas2);
                }
                float M6 = ((1.0f - this.N) * cm.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.R) {
                    if (this.J) {
                        this.T = 1.0f;
                    } else {
                        r15 = jobVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = qn3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            jobVar = jobVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            gi9 gi9Var2 = qn3Var.n;
            if (gi9Var2 != null) {
                this.V = gi9Var2;
            } else {
                gi9 gi9Var3 = new gi9(this);
                this.V = gi9Var3;
                qn3Var.n = gi9Var3;
                gi9Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(jobVar.b(), jobVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.j0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? mob.o(imageReceiver2) : mob.t(imageReceiver2, true);
        o.setAlpha(v18.d4);
        gi9 gi9Var4 = this.V;
        gi9Var4.r = o;
        gi9Var4.f((int) (imageReceiver2.O0 - cm.M(3.0f)), (int) (imageReceiver2.P0 - cm.M(3.0f)), (int) (imageReceiver2.v() + cm.M(3.0f)), (int) (imageReceiver2.w() + cm.M(3.0f)));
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
        float M62 = ((1.0f - this.N) * cm.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.R) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = cm.M(48.0f);
        float M2 = cm.M(26.33f);
        return cm.U1(cm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.f0.g0) + (cm.U1(M, M2, this.N) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qn3 qn3Var = this.f0;
            tl3 tl3Var = qn3Var.r;
            if (parent == tl3Var) {
                tl3Var.invalidate();
            } else {
                qn3Var.invalidate();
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
        kx0 kx0Var = this.e;
        if (kx0Var != null) {
            kx0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? cm.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        TLRPC.Chat chat;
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
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
                this.f = X1;
                this.h = null;
                chat = X1;
            } else {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                ld0 ld0Var = this.w;
                ld0Var.o(chat);
                imageReceiver.T(chat, ld0Var, null);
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
        TLRPC.Chat chat;
        unb unbVar;
        qn3 qn3Var = this.f0;
        int i = qn3Var.f;
        vnb vnbVar = qn3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            vnbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == ztc.h(i).e();
        this.K = vnbVar.P(j);
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            this.f = X1;
            this.h = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            this.h = M0;
            this.f = null;
            chat = M0;
        }
        ImageReceiver imageReceiver = this.r;
        if (chat == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        ld0 ld0Var = this.n;
        ld0Var.o(chat);
        imageReceiver.T(chat, ld0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (vnbVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(on6.M0(2131750804, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.x(vnbVar.E(j))) {
            this.H.setTextSize(10);
            mob.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) vnbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                unbVar = (unb) values.iterator().next();
                if (unbVar == null) {
                    this.H.setTextSize(10);
                    mob.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        t3b t3bVar = this.H;
                        b();
                        ValueAnimator valueAnimator = qn3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            qn3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qn3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new gl(this, t3bVar, (byte) 13));
                        qn3Var.n0.addListener(new v5((Object) this, (Object) t3bVar, (byte) 19));
                        qn3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(cm.M(5.0f));
                        qn3Var.o0 = new xl3(this, b);
                    }
                    cm.g3(qn3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(on6.M0(2131747976, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                t3b t3bVar2 = this.H;
                if (user == null) {
                    t3bVar2.setTextSize(11);
                    this.H.l(y40.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                t3bVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.H.l(y40.f(this.H, str2, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                if (this.W == null) {
                    Drawable mutate = qn3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = qn3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    rl3 rl3Var = new rl3(qn3Var, mutate, mutate2, mutate, mutate2);
                    rl3Var.x = true;
                    this.W = rl3Var;
                }
                this.H.l(y40.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        unbVar = null;
        if (unbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        job jobVar = this.S;
        if (z && jobVar.H == null) {
            jobVar.H = new v61(this, 1.5f, 5.0f);
        }
        v61 v61Var = jobVar.H;
        if (v61Var != null) {
            v61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qn3 qn3Var = this.f0;
            tl3 tl3Var = qn3Var.r;
            if (parent == tl3Var) {
                tl3Var.invalidate();
            }
            qn3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
