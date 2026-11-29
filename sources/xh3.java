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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xh3 extends FrameLayout {
    public yoa E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final n9b P;
    public float Q;
    public float R;
    public v49 S;
    public qh3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final mn b0;
    public boolean c;
    public final /* synthetic */ pj3 c0;
    public boolean d;
    public ow0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final rc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final rc0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh3(pj3 pj3Var, Context context) {
        super(context);
        this.c0 = pj3Var;
        this.n = new rc0((wqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new rc0((wqb) null);
        this.x = true;
        n9b n9bVar = new n9b(null, true);
        this.P = n9bVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new mn(this, 0L, 350L, r53.h);
        n9bVar.o = pj3Var.b == 1;
        n9bVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, dve.c(-2.0f, -1));
        imageReceiver.q0(hm.L(48.0f) / 2);
        imageReceiver2.q0(hm.L(48.0f) / 2);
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
        yoa yoaVar = new yoa(getContext());
        this.E = yoaVar;
        yoaVar.setTypeface(hm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        op7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, dve.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(hm.L(48.0f) / 2);
        this.s.q0(hm.L(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        pj3 pj3Var = this.c0;
        Paint paint = pj3Var.I;
        int i = pj3Var.b;
        Paint paint2 = pj3Var.H;
        z8b z8bVar = pj3Var.s;
        Drawable drawable = pj3Var.c;
        if (this.G && !z8bVar.J(this.F) && Utilities.x(z8bVar.E(this.F))) {
            float L = f + hm.L(16.0f);
            float L2 = f2 + hm.L(16.0f);
            paint2.setColor(brb.p1(f3, pj3Var.f(brb.Yl)));
            if (i == 0) {
                paint.setColor(brb.p1(f3, pj3Var.f(brb.s8)));
            } else {
                paint.setColor(brb.p1(f3, pj3Var.f(brb.M8)));
            }
            canvas.drawCircle(L, L2, hm.L(11.0f), paint);
            canvas.drawCircle(L, L2, hm.L(9.0f), paint2);
            int f4 = pj3Var.f(i == 0 ? brb.s8 : brb.M8);
            if (f4 != pj3Var.e) {
                pj3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (L - (drawable.getIntrinsicWidth() / 2.0f)), (int) (L2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + L), (int) ((drawable.getIntrinsicHeight() / 2.0f) + L2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        pj3 pj3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            pj3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(pj3Var.O / pj3Var.C0, 1.0f, 0.0f);
        this.R = i;
        float f5 = i * this.Q;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f5);
        frameLayout.setVisibility(f5 > 0.0f ? 0 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0222  */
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
        n9b n9bVar;
        float f2;
        ImageReceiver imageReceiver2;
        float f3;
        ?? r11;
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
        v49 v49Var;
        float L = hm.L(48.0f);
        float L2 = hm.L(26.33f);
        float L3 = hm.L(8.0f);
        pj3 pj3Var = this.c0;
        int i2 = pj3Var.b;
        z8b z8bVar = pj3Var.s;
        Paint paint = pj3Var.I;
        float i3 = Utilities.i(pj3Var.o0 / 0.5f, 1.0f, 0.0f) * L3;
        if (this.W) {
            i3 += Utilities.i((pj3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * hm.L(16.0f);
        }
        float R1 = hm.R1(L + i3, L2, this.K);
        float f7 = R1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float R12 = hm.R1(measuredWidth, 0.0f, this.K);
        float R13 = hm.R1(hm.L(5.0f), (a.getCurrentActionBarHeight() - L2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        n9b n9bVar2 = this.P;
        n9bVar2.a = true;
        RectF rectF = n9bVar2.F;
        if (!n9bVar2.p) {
            n9bVar2.e = 1.0f - pj3Var.e0;
        }
        float f8 = R13 + R1;
        rectF.set(R12, R13, R12 + R1, f8);
        n9bVar2.G = hm.N(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.q0((int) f7);
        float f9 = R12 + f7;
        this.M = f9;
        float f10 = R13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(pj3Var.f(brb.s8));
        } else {
            paint.setColor(pj3Var.f(brb.M8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = R12;
            canvas.drawCircle(this.M, this.N, hm.N(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = R12;
        }
        canvas.save();
        float f11 = this.M;
        float f12 = this.N;
        float f13 = this.U;
        canvas.scale(f13, f13, f11, f12);
        if (this.S == null) {
            this.S = pj3Var.n;
        }
        ArrayList arrayList = (ArrayList) z8bVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            n9bVar = n9bVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((y8b) arrayList.get(i5)).h;
            }
            size = (z8bVar.d + f14) / (arrayList.size() + r2);
            z = ((y8b) b10.g(1, arrayList)).H;
            pj3Var.n0 = z;
        } else {
            if (!this.a0 || (v49Var = this.S) == null || v49Var.f >= 0.98f) {
                float d = this.b0.d(this.H);
                if (this.x) {
                    if (this.a0) {
                        n9bVar2.p = true;
                        n9bVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ft1(this, (byte) 17));
                        ofFloat.addListener(new wh2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * n9bVar2.e;
                    n9bVar2.b = !this.a0;
                    if (!this.c && pj3Var.o0 <= 0.0f) {
                        if (hm.U1(r53.g.getInterpolation(this.K), getMeasuredWidth(), hm.L(16.0f)) < (hm.N(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            n9bVar2.f = f6;
                            n9bVar2.l = this.c;
                            n9bVar2.m = this.d;
                            n9bVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                n9bVar2.s = this.J;
                            } else {
                                n9bVar2.s = 0L;
                            }
                            n9bVar = n9bVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                q9b.i(j, canvas2, imageReceiver3, z8bVar.J(j), n9bVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                q9b.i(j, canvas2, imageReceiver3, z8bVar.I(), n9bVar);
                            }
                            if (f15 > 0.0f) {
                                if (q9b.d == null) {
                                    g35 g35Var = new g35();
                                    q9b.d = g35Var;
                                    g35Var.a = true;
                                    g35Var.b = true;
                                    g35Var.c.setStrokeWidth(hm.N(2.0f));
                                    q9b.d.c.setStyle(Paint.Style.STROKE);
                                    q9b.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int w0 = brb.w0(zArr, brb.ok, z4);
                                int w02 = brb.w0(zArr, brb.q7, z4);
                                q9b.d.d(co2.f(0.25f, w0, w02), w02, z4 ? 1 : 0, z4 ? 1 : 0);
                                q9b.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), imageReceiver3.x());
                                Paint paint2 = q9b.d.c;
                                paint2.setStrokeWidth(hm.L(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, n9bVar.b() * (f7 + hm.L(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    n9bVar2.f = f6;
                    n9bVar2.l = this.c;
                    n9bVar2.m = this.d;
                    n9bVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    n9bVar2.s = 0L;
                    n9bVar = n9bVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    n9bVar = n9bVar2;
                    f2 = f8;
                    f5 = i4;
                    f3 = f;
                    z2 = 0;
                }
                this.a0 = z2;
                i = z2;
                if (this.x) {
                    canvas2.save();
                    float f16 = 1.0f - f5;
                    canvas2.scale(f16, f16, this.M + hm.L(16.0f), this.N + hm.L(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (d > 0.0f) {
                        float L4 = f17 + hm.L(17.0f);
                        float L5 = f18 + hm.L(17.0f);
                        Paint paint3 = pj3Var.H;
                        paint3.setColor(brb.p1(d, pj3Var.f(brb.q7)));
                        if (i2 == 0) {
                            paint.setColor(brb.p1(d, pj3Var.f(brb.s8)));
                        } else {
                            paint.setColor(brb.p1(d, pj3Var.f(brb.M8)));
                        }
                        float interpolation = r53.k.getInterpolation(d) * hm.L(9.0f);
                        canvas2.drawCircle(L4, L5, hm.L(2.0f) + interpolation, paint);
                        canvas2.drawCircle(L4, L5, interpolation, paint3);
                        paint3.setColor(brb.p1(d, pj3Var.getTextColor()));
                        RectF rectF2 = hm.P;
                        rectF2.set(L4 - hm.L(1.0f), L5 - hm.N(4.6f), hm.L(1.0f) + L4, hm.N(1.6f) + L5);
                        canvas2.drawRoundRect(rectF2, hm.L(3.0f), hm.L(3.0f), paint3);
                        rectF2.set(L4 - hm.L(1.0f), hm.N(2.6f) + L5, L4 + hm.L(1.0f), hm.N(4.6f) + L5);
                        canvas2.drawRoundRect(rectF2, hm.L(3.0f), hm.L(3.0f), paint3);
                    }
                    canvas2.restore();
                    i = z2;
                }
                canvas2.restore();
                if (this.I || this.L <= 0.0f) {
                    f4 = f3;
                } else {
                    ImageReceiver imageReceiver5 = this.s;
                    f4 = f3;
                    imageReceiver5.i0(f4, R13, R1, R1);
                    imageReceiver5.setAlpha(this.L);
                    imageReceiver5.h(canvas2, null);
                }
                float L6 = ((1.0f - this.K) * hm.L(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(L6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = n9bVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = pj3Var.n0;
            canvas2 = canvas;
            n9bVar = n9bVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            size = 1.0f;
            r11 = 0;
        }
        invalidate();
        if (this.S == null) {
            v49 v49Var2 = pj3Var.n;
            if (v49Var2 != null) {
                this.S = v49Var2;
            } else {
                v49 v49Var3 = new v49(this);
                this.S = v49Var3;
                pj3Var.n = v49Var3;
                v49Var3.d(null, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(n9bVar.b(), n9bVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.k0(rectF);
            imageReceiver2.h(canvas2, null);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? q9b.o(imageReceiver2) : q9b.t(imageReceiver2, true);
        o.setAlpha(op7.d4);
        v49 v49Var4 = this.S;
        v49Var4.r = o;
        v49Var4.f((int) (imageReceiver2.L0 - hm.L(3.0f)), (int) (imageReceiver2.M0 - hm.L(3.0f)), (int) (imageReceiver2.w() + hm.L(3.0f)), (int) (imageReceiver2.x() + hm.L(3.0f)));
        this.S.e(this.a0, Utilities.i(size, 1.0f, 0.0f));
        if (imageReceiver2.R0) {
            this.S.a(canvas2);
        }
        this.a0 = true;
        invalidate();
        i = r11;
        canvas2.restore();
        if (this.I) {
        }
        f4 = f3;
        float L62 = ((1.0f - this.K) * hm.L(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(L62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float L = hm.L(48.0f);
        float L2 = hm.L(26.33f);
        return hm.R1(hm.L(5.0f), (a.getCurrentActionBarHeight() - L2) / 2.0f, this.c0.d0) + (hm.R1(L, L2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pj3 pj3Var = this.c0;
            sh3 sh3Var = pj3Var.r;
            if (parent == sh3Var) {
                sh3Var.invalidate();
            } else {
                pj3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        this.s.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        this.s.K();
        this.P.g();
        ow0 ow0Var = this.e;
        if (ow0Var != null) {
            ow0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? hm.L(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        TLRPC.Chat chat;
        if (this.J != j) {
            this.J = j;
            boolean z = j != -1;
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (!z) {
                imageReceiver.f();
                return;
            }
            int i = this.c0.f;
            if (j > 0) {
                TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
                this.f = Y1;
                this.h = null;
                chat = Y1;
            } else {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                this.h = N0;
                this.f = null;
                chat = N0;
            }
            if (chat != null) {
                rc0 rc0Var = this.w;
                rc0Var.o(chat);
                imageReceiver.U(chat, rc0Var, null);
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
        y8b y8bVar;
        pj3 pj3Var = this.c0;
        int i = pj3Var.f;
        z8b z8bVar = pj3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            z8bVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == aec.h(i).e();
        this.H = z8bVar.P(j);
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            this.f = Y1;
            this.h = null;
            chat = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            this.h = N0;
            this.f = null;
            chat = N0;
        }
        ImageReceiver imageReceiver = this.r;
        if (chat == null) {
            this.E.l("", false);
            imageReceiver.f();
            return;
        }
        rc0 rc0Var = this.n;
        rc0Var.o(chat);
        imageReceiver.U(chat, rc0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (z8bVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(nd6.M0(2131750778, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(z8bVar.E(j))) {
            this.E.setTextSize(10);
            q9b.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) z8bVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                y8bVar = (y8b) values.iterator().next();
                if (y8bVar == null) {
                    this.E.setTextSize(10);
                    q9b.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        yoa yoaVar = this.E;
                        b();
                        ValueAnimator valueAnimator = pj3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            pj3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        pj3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new ll(this, yoaVar, (byte) 12));
                        pj3Var.k0.addListener(new v5(this, yoaVar, (byte) 17));
                        pj3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(hm.L(5.0f));
                        pj3Var.l0 = new wh3(this, b);
                    }
                    hm.d3(pj3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(nd6.M0(2131748023, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                yoa yoaVar2 = this.E;
                if (user == null) {
                    yoaVar2.setTextSize(11);
                    this.E.l(b10.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                yoaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(b10.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = pj3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = pj3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    qh3 qh3Var = new qh3(pj3Var, mutate, mutate2, mutate, mutate2);
                    qh3Var.x = true;
                    this.T = qh3Var;
                }
                this.E.l(b10.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        y8bVar = null;
        if (y8bVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        n9b n9bVar = this.P;
        if (z && n9bVar.H == null) {
            n9bVar.H = new v51(this, 1.5f, 5.0f);
        }
        v51 v51Var = n9bVar.H;
        if (v51Var != null) {
            v51Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pj3 pj3Var = this.c0;
            sh3 sh3Var = pj3Var.r;
            if (parent == sh3Var) {
                sh3Var.invalidate();
            }
            pj3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
