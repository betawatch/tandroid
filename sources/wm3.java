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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wm3 extends FrameLayout {
    public i5b H;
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
    public final aqb S;
    public float T;
    public float U;
    public vj9 V;
    public om3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public ey0 e;
    public final go e0;
    public TLRPC.User f;
    public final /* synthetic */ oo3 f0;
    public TLRPC.Chat h;
    public final je0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final je0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm3(oo3 oo3Var, Context context) {
        super(context);
        this.f0 = oo3Var;
        this.n = new je0((krd) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new je0((krd) null);
        this.x = true;
        aqb aqbVar = new aqb(null, true);
        this.S = aqbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new go(this, 0L, 350L, d93.h);
        aqbVar.o = oo3Var.b == 1;
        aqbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, tzg.c(-2.0f, -1));
        imageReceiver.p0(an.M(48.0f) / 2);
        imageReceiver2.p0(an.M(48.0f) / 2);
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
        i5b i5bVar = new i5b(getContext());
        this.H = i5bVar;
        i5bVar.setTypeface(an.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        e38.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, tzg.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(an.M(48.0f) / 2);
        this.s.p0(an.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        oo3 oo3Var = this.f0;
        Paint paint = oo3Var.L;
        int i = oo3Var.b;
        Paint paint2 = oo3Var.K;
        npb npbVar = oo3Var.s;
        Drawable drawable = oo3Var.c;
        if (this.J && !npbVar.J(this.I) && Utilities.x(npbVar.E(this.I))) {
            float M = f + an.M(16.0f);
            float M2 = f2 + an.M(16.0f);
            paint2.setColor(ord.q1(f3, oo3Var.f(ord.Ql)));
            if (i == 0) {
                paint.setColor(ord.q1(f3, oo3Var.f(ord.m8)));
            } else {
                paint.setColor(ord.q1(f3, oo3Var.f(ord.G8)));
            }
            canvas.drawCircle(M, M2, an.M(11.0f), paint);
            canvas.drawCircle(M, M2, an.M(9.0f), paint2);
            int f4 = oo3Var.f(i == 0 ? ord.m8 : ord.G8);
            if (f4 != oo3Var.e) {
                oo3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        oo3 oo3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            oo3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(oo3Var.R / oo3Var.F0, 1.0f, 0.0f);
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
        aqb aqbVar;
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
        vj9 vj9Var;
        float M = an.M(48.0f);
        float M2 = an.M(26.33f);
        float M3 = an.M(8.0f);
        oo3 oo3Var = this.f0;
        int i2 = oo3Var.b;
        npb npbVar = oo3Var.s;
        Paint paint = oo3Var.L;
        float i3 = Utilities.i(oo3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((oo3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * an.M(16.0f);
        }
        float V1 = an.V1(M + i3, M2, this.N);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = an.V1(measuredWidth, 0.0f, this.N);
        float V13 = an.V1(an.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        aqb aqbVar2 = this.S;
        aqbVar2.a = true;
        RectF rectF = aqbVar2.F;
        if (!aqbVar2.p) {
            aqbVar2.e = 1.0f - oo3Var.h0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        aqbVar2.G = an.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.p0((int) f7);
        float f9 = V12 + f7;
        this.P = f9;
        float f10 = V13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(oo3Var.f(ord.m8));
        } else {
            paint.setColor(oo3Var.f(ord.G8));
        }
        if (this.N != 0.0f) {
            imageReceiver = imageReceiver4;
            f = V12;
            canvas.drawCircle(this.P, this.Q, an.O(1.5f) + f7, paint);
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
            this.V = oo3Var.n;
        }
        ArrayList arrayList = (ArrayList) npbVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            aqbVar = aqbVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((mpb) arrayList.get(i5)).h;
            }
            size = (npbVar.d + f14) / (arrayList.size() + r2);
            z = ((mpb) w50.g(1, arrayList)).K;
            oo3Var.q0 = z;
        } else {
            if (!this.d0 || (vj9Var = this.V) == null || vj9Var.f >= 0.98f) {
                float e = this.e0.e(this.K);
                if (this.x) {
                    if (this.d0) {
                        aqbVar2.p = true;
                        aqbVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new vu1(this, (byte) 20));
                        ofFloat.addListener(new qi2((Object) this, (byte) 11));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * aqbVar2.e;
                    aqbVar2.b = !this.d0;
                    if (!this.c && oo3Var.r0 <= 0.0f) {
                        if (an.Y1(d93.g.getInterpolation(this.N), getMeasuredWidth(), an.M(16.0f)) < (an.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            aqbVar2.f = f6;
                            aqbVar2.l = this.c;
                            aqbVar2.m = this.d;
                            aqbVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                aqbVar2.s = this.M;
                            } else {
                                aqbVar2.s = 0L;
                            }
                            aqbVar = aqbVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                dqb.i(j, canvas2, imageReceiver3, npbVar.J(j), aqbVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                dqb.i(j, canvas2, imageReceiver3, npbVar.I(), aqbVar);
                            }
                            if (f15 > 0.0f) {
                                if (dqb.d == null) {
                                    dd5 dd5Var = new dd5();
                                    dqb.d = dd5Var;
                                    dd5Var.a = true;
                                    dd5Var.b = true;
                                    dd5Var.c.setStrokeWidth(an.O(2.0f));
                                    dqb.d.c.setStyle(Paint.Style.STROKE);
                                    dqb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = ord.v0(zArr, ord.gk, z4);
                                int v02 = ord.v0(zArr, ord.k7, z4);
                                dqb.d.d(gr2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                dqb.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = dqb.d.c;
                                paint2.setStrokeWidth(an.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, aqbVar.b() * (f7 + an.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    aqbVar2.f = f6;
                    aqbVar2.l = this.c;
                    aqbVar2.m = this.d;
                    aqbVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    aqbVar2.s = 0L;
                    aqbVar = aqbVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    aqbVar = aqbVar2;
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
                    canvas2.scale(f16, f16, this.P + an.M(16.0f), this.Q + an.M(16.0f));
                    c(canvas2, this.P, this.Q, 1.0f);
                    float f17 = this.P;
                    float f18 = this.Q;
                    if (e > 0.0f) {
                        float M4 = f17 + an.M(17.0f);
                        float M5 = f18 + an.M(17.0f);
                        Paint paint3 = oo3Var.K;
                        paint3.setColor(ord.q1(e, oo3Var.f(ord.k7)));
                        if (i2 == 0) {
                            paint.setColor(ord.q1(e, oo3Var.f(ord.m8)));
                        } else {
                            paint.setColor(ord.q1(e, oo3Var.f(ord.G8)));
                        }
                        float interpolation = d93.k.getInterpolation(e) * an.M(9.0f);
                        canvas2.drawCircle(M4, M5, an.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(ord.q1(e, oo3Var.getTextColor()));
                        RectF rectF2 = an.P;
                        rectF2.set(M4 - an.M(1.0f), M5 - an.O(4.6f), an.M(1.0f) + M4, an.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, an.M(3.0f), an.M(3.0f), paint3);
                        rectF2.set(M4 - an.M(1.0f), an.O(2.6f) + M5, M4 + an.M(1.0f), an.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, an.M(3.0f), an.M(3.0f), paint3);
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
                    imageReceiver5.h0(f4, V13, V1, V1);
                    imageReceiver5.setAlpha(this.O);
                    imageReceiver5.g(canvas2);
                }
                float M6 = ((1.0f - this.N) * an.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.R) {
                    if (this.J) {
                        this.T = 1.0f;
                    } else {
                        r15 = aqbVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = oo3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            aqbVar = aqbVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            vj9 vj9Var2 = oo3Var.n;
            if (vj9Var2 != null) {
                this.V = vj9Var2;
            } else {
                vj9 vj9Var3 = new vj9(this);
                this.V = vj9Var3;
                oo3Var.n = vj9Var3;
                vj9Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(aqbVar.b(), aqbVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.j0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? dqb.o(imageReceiver2) : dqb.t(imageReceiver2, true);
        o.setAlpha(e38.d4);
        vj9 vj9Var4 = this.V;
        vj9Var4.r = o;
        vj9Var4.f((int) (imageReceiver2.O0 - an.M(3.0f)), (int) (imageReceiver2.P0 - an.M(3.0f)), (int) (imageReceiver2.v() + an.M(3.0f)), (int) (imageReceiver2.w() + an.M(3.0f)));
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
        float M62 = ((1.0f - this.N) * an.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.R) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = an.M(48.0f);
        float M2 = an.M(26.33f);
        return an.V1(an.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.f0.g0) + (an.V1(M, M2, this.N) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            oo3 oo3Var = this.f0;
            qm3 qm3Var = oo3Var.r;
            if (parent == qm3Var) {
                qm3Var.invalidate();
            } else {
                oo3Var.invalidate();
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
        ey0 ey0Var = this.e;
        if (ey0Var != null) {
            ey0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? an.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(81.0f), TLObject.FLAG_30));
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
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
                this.f = b2;
                this.h = null;
                chat = b2;
            } else {
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                this.h = O0;
                this.f = null;
                chat = O0;
            }
            if (chat != null) {
                je0 je0Var = this.w;
                je0Var.o(chat);
                imageReceiver.T(chat, je0Var, null);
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
        mpb mpbVar;
        oo3 oo3Var = this.f0;
        int i = oo3Var.f;
        npb npbVar = oo3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            npbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == mfe.h(i).e();
        this.K = npbVar.P(j);
        if (j > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            this.f = b2;
            this.h = null;
            chat = b2;
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            this.h = O0;
            this.f = null;
            chat = O0;
        }
        ImageReceiver imageReceiver = this.r;
        if (chat == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        je0 je0Var = this.n;
        je0Var.o(chat);
        imageReceiver.T(chat, je0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (npbVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(qo6.M0(2131750768, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.x(npbVar.E(j))) {
            this.H.setTextSize(10);
            dqb.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) npbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                mpbVar = (mpb) values.iterator().next();
                if (mpbVar == null) {
                    this.H.setTextSize(10);
                    dqb.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        i5b i5bVar = this.H;
                        b();
                        ValueAnimator valueAnimator = oo3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            oo3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oo3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new em(this, i5bVar, (byte) 13));
                        oo3Var.n0.addListener(new v5((Object) this, (Object) i5bVar, (byte) 19));
                        oo3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(an.M(5.0f));
                        oo3Var.o0 = new vm3(this, b);
                    }
                    an.i3(oo3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(qo6.M0(2131747935, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                i5b i5bVar2 = this.H;
                if (user == null) {
                    i5bVar2.setTextSize(11);
                    this.H.l(w50.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                i5bVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.H.l(w50.f(this.H, str2, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                if (this.W == null) {
                    Drawable mutate = oo3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = oo3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    om3 om3Var = new om3(oo3Var, mutate, mutate2, mutate, mutate2);
                    om3Var.x = true;
                    this.W = om3Var;
                }
                this.H.l(w50.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        mpbVar = null;
        if (mpbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        aqb aqbVar = this.S;
        if (z && aqbVar.H == null) {
            aqbVar.H = new p71(this, 1.5f, 5.0f);
        }
        p71 p71Var = aqbVar.H;
        if (p71Var != null) {
            p71Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            oo3 oo3Var = this.f0;
            qm3 qm3Var = oo3Var.r;
            if (parent == qm3Var) {
                qm3Var.invalidate();
            }
            oo3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
