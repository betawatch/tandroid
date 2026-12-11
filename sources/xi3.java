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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xi3 extends FrameLayout {
    public kua E;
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
    public final zeb P;
    public float Q;
    public float R;
    public ea9 S;
    public qi3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final fn b0;
    public boolean c;
    public final /* synthetic */ pk3 c0;
    public boolean d;
    public ww0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final zc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final zc0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(pk3 pk3Var, Context context) {
        super(context);
        this.c0 = pk3Var;
        this.n = new zc0((ewb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new zc0((ewb) null);
        this.x = true;
        zeb zebVar = new zeb(null, true);
        this.P = zebVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new fn(this, 0L, 350L, r63.h);
        zebVar.o = pk3Var.b == 1;
        zebVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, b1f.c(-2.0f, -1));
        imageReceiver.q0(am.M(48.0f) / 2);
        imageReceiver2.q0(am.M(48.0f) / 2);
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
        kua kuaVar = new kua(getContext());
        this.E = kuaVar;
        kuaVar.setTypeface(am.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        ru7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, b1f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(am.M(48.0f) / 2);
        this.s.q0(am.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        pk3 pk3Var = this.c0;
        Paint paint = pk3Var.I;
        int i = pk3Var.b;
        Paint paint2 = pk3Var.H;
        meb mebVar = pk3Var.s;
        Drawable drawable = pk3Var.c;
        if (this.G && !mebVar.J(this.F) && Utilities.x(mebVar.E(this.F))) {
            float M = f + am.M(16.0f);
            float M2 = f2 + am.M(16.0f);
            paint2.setColor(jwb.r1(f3, pk3Var.f(jwb.Wl)));
            if (i == 0) {
                paint.setColor(jwb.r1(f3, pk3Var.f(jwb.s8)));
            } else {
                paint.setColor(jwb.r1(f3, pk3Var.f(jwb.M8)));
            }
            canvas.drawCircle(M, M2, am.M(11.0f), paint);
            canvas.drawCircle(M, M2, am.M(9.0f), paint2);
            int f4 = pk3Var.f(i == 0 ? jwb.s8 : jwb.M8);
            if (f4 != pk3Var.e) {
                pk3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        pk3 pk3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            pk3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(pk3Var.O / pk3Var.C0, 1.0f, 0.0f);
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
        zeb zebVar;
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
        ea9 ea9Var;
        float M = am.M(48.0f);
        float M2 = am.M(26.33f);
        float M3 = am.M(8.0f);
        pk3 pk3Var = this.c0;
        int i2 = pk3Var.b;
        meb mebVar = pk3Var.s;
        Paint paint = pk3Var.I;
        float i3 = Utilities.i(pk3Var.o0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.W) {
            i3 += Utilities.i((pk3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * am.M(16.0f);
        }
        float U1 = am.U1(M + i3, M2, this.K);
        float f7 = U1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float U12 = am.U1(measuredWidth, 0.0f, this.K);
        float U13 = am.U1(am.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        zeb zebVar2 = this.P;
        zebVar2.a = true;
        RectF rectF = zebVar2.F;
        if (!zebVar2.p) {
            zebVar2.e = 1.0f - pk3Var.e0;
        }
        float f8 = U13 + U1;
        rectF.set(U12, U13, U12 + U1, f8);
        zebVar2.G = am.O(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.q0((int) f7);
        float f9 = U12 + f7;
        this.M = f9;
        float f10 = U13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(pk3Var.f(jwb.s8));
        } else {
            paint.setColor(pk3Var.f(jwb.M8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = U12;
            canvas.drawCircle(this.M, this.N, am.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = U12;
        }
        canvas.save();
        float f11 = this.M;
        float f12 = this.N;
        float f13 = this.U;
        canvas.scale(f13, f13, f11, f12);
        if (this.S == null) {
            this.S = pk3Var.n;
        }
        ArrayList arrayList = (ArrayList) mebVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            zebVar = zebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((leb) arrayList.get(i5)).h;
            }
            size = (mebVar.d + f14) / (arrayList.size() + r2);
            z = ((leb) j10.g(1, arrayList)).H;
            pk3Var.n0 = z;
        } else {
            if (!this.a0 || (ea9Var = this.S) == null || ea9Var.f >= 0.98f) {
                float d = this.b0.d(this.H);
                if (this.x) {
                    if (this.a0) {
                        zebVar2.p = true;
                        zebVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new h02(this, (byte) 18));
                        ofFloat.addListener(new ni2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * zebVar2.e;
                    zebVar2.b = !this.a0;
                    if (!this.c && pk3Var.o0 <= 0.0f) {
                        if (am.X1(r63.g.getInterpolation(this.K), getMeasuredWidth(), am.M(16.0f)) < (am.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            zebVar2.f = f6;
                            zebVar2.l = this.c;
                            zebVar2.m = this.d;
                            zebVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                zebVar2.s = this.J;
                            } else {
                                zebVar2.s = 0L;
                            }
                            zebVar = zebVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                cfb.i(j, canvas2, imageReceiver3, mebVar.J(j), zebVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                cfb.i(j, canvas2, imageReceiver3, mebVar.I(), zebVar);
                            }
                            if (f15 > 0.0f) {
                                if (cfb.d == null) {
                                    r65 r65Var = new r65();
                                    cfb.d = r65Var;
                                    r65Var.a = true;
                                    r65Var.b = true;
                                    r65Var.c.setStrokeWidth(am.O(2.0f));
                                    cfb.d.c.setStyle(Paint.Style.STROKE);
                                    cfb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int x0 = jwb.x0(zArr, jwb.mk, z4);
                                int x02 = jwb.x0(zArr, jwb.q7, z4);
                                cfb.d.d(vo2.f(0.25f, x0, x02), x02, z4 ? 1 : 0, z4 ? 1 : 0);
                                cfb.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), imageReceiver3.x());
                                Paint paint2 = cfb.d.c;
                                paint2.setStrokeWidth(am.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, zebVar.b() * (f7 + am.M(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    zebVar2.f = f6;
                    zebVar2.l = this.c;
                    zebVar2.m = this.d;
                    zebVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    zebVar2.s = 0L;
                    zebVar = zebVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    zebVar = zebVar2;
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
                    canvas2.scale(f16, f16, this.M + am.M(16.0f), this.N + am.M(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (d > 0.0f) {
                        float M4 = f17 + am.M(17.0f);
                        float M5 = f18 + am.M(17.0f);
                        Paint paint3 = pk3Var.H;
                        paint3.setColor(jwb.r1(d, pk3Var.f(jwb.q7)));
                        if (i2 == 0) {
                            paint.setColor(jwb.r1(d, pk3Var.f(jwb.s8)));
                        } else {
                            paint.setColor(jwb.r1(d, pk3Var.f(jwb.M8)));
                        }
                        float interpolation = r63.k.getInterpolation(d) * am.M(9.0f);
                        canvas2.drawCircle(M4, M5, am.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(jwb.r1(d, pk3Var.getTextColor()));
                        RectF rectF2 = am.P;
                        rectF2.set(M4 - am.M(1.0f), M5 - am.O(4.6f), am.M(1.0f) + M4, am.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, am.M(3.0f), am.M(3.0f), paint3);
                        rectF2.set(M4 - am.M(1.0f), am.O(2.6f) + M5, M4 + am.M(1.0f), am.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, am.M(3.0f), am.M(3.0f), paint3);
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
                    imageReceiver5.i0(f4, U13, U1, U1);
                    imageReceiver5.setAlpha(this.L);
                    imageReceiver5.h(canvas2, null);
                }
                float M6 = ((1.0f - this.K) * am.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = zebVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = pk3Var.n0;
            canvas2 = canvas;
            zebVar = zebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            size = 1.0f;
            r11 = 0;
        }
        invalidate();
        if (this.S == null) {
            ea9 ea9Var2 = pk3Var.n;
            if (ea9Var2 != null) {
                this.S = ea9Var2;
            } else {
                ea9 ea9Var3 = new ea9(this);
                this.S = ea9Var3;
                pk3Var.n = ea9Var3;
                ea9Var3.d(null, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(zebVar.b(), zebVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.k0(rectF);
            imageReceiver2.h(canvas2, null);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? cfb.o(imageReceiver2) : cfb.t(imageReceiver2, true);
        o.setAlpha(ru7.d4);
        ea9 ea9Var4 = this.S;
        ea9Var4.r = o;
        ea9Var4.f((int) (imageReceiver2.L0 - am.M(3.0f)), (int) (imageReceiver2.M0 - am.M(3.0f)), (int) (imageReceiver2.w() + am.M(3.0f)), (int) (imageReceiver2.x() + am.M(3.0f)));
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
        float M62 = ((1.0f - this.K) * am.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = am.M(48.0f);
        float M2 = am.M(26.33f);
        return am.U1(am.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.c0.d0) + (am.U1(M, M2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pk3 pk3Var = this.c0;
            si3 si3Var = pk3Var.r;
            if (parent == si3Var) {
                si3Var.invalidate();
            } else {
                pk3Var.invalidate();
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
        ww0 ww0Var = this.e;
        if (ww0Var != null) {
            ww0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? am.M(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(81.0f), TLObject.FLAG_30));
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
                TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                this.f = X1;
                this.h = null;
                chat = X1;
            } else {
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                zc0 zc0Var = this.w;
                zc0Var.o(chat);
                imageReceiver.U(chat, zc0Var, null);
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
        leb lebVar;
        pk3 pk3Var = this.c0;
        int i = pk3Var.f;
        meb mebVar = pk3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            mebVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == djc.h(i).e();
        this.H = mebVar.P(j);
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            this.f = X1;
            this.h = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            this.h = M0;
            this.f = null;
            chat = M0;
        }
        ImageReceiver imageReceiver = this.r;
        if (chat == null) {
            this.E.l("", false);
            imageReceiver.f();
            return;
        }
        zc0 zc0Var = this.n;
        zc0Var.o(chat);
        imageReceiver.U(chat, zc0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (mebVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(jh6.M0(2131750804, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(mebVar.E(j))) {
            this.E.setTextSize(10);
            cfb.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) mebVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                lebVar = (leb) values.iterator().next();
                if (lebVar == null) {
                    this.E.setTextSize(10);
                    cfb.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        kua kuaVar = this.E;
                        b();
                        ValueAnimator valueAnimator = pk3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            pk3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        pk3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new el(this, kuaVar, (byte) 13));
                        pk3Var.k0.addListener(new v5(this, kuaVar, (byte) 18));
                        pk3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(am.M(5.0f));
                        pk3Var.l0 = new wi3(this, b);
                    }
                    am.g3(pk3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(jh6.M0(2131748028, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                kua kuaVar2 = this.E;
                if (user == null) {
                    kuaVar2.setTextSize(11);
                    this.E.l(j10.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                kuaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(j10.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = pk3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = pk3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    qi3 qi3Var = new qi3(pk3Var, mutate, mutate2, mutate, mutate2);
                    qi3Var.x = true;
                    this.T = qi3Var;
                }
                this.E.l(j10.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        lebVar = null;
        if (lebVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        zeb zebVar = this.P;
        if (z && zebVar.H == null) {
            zebVar.H = new e61(this, 1.5f, 5.0f);
        }
        e61 e61Var = zebVar.H;
        if (e61Var != null) {
            e61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            pk3 pk3Var = this.c0;
            si3 si3Var = pk3Var.r;
            if (parent == si3Var) {
                si3Var.invalidate();
            }
            pk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
