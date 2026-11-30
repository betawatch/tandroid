// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xdc extends View implements ap7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final hf0 F;
    public final w41 G;
    public final ic0 H;
    public final Drawable I;
    public int J;
    public gd7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final kqb b;
    public long c;
    public enb d;
    public enb e;
    public enb f;
    public final ArrayList h;
    public wdc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final w41 y;

    public xdc(int i, kqb kqbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new w41(this);
        this.E = new RectF();
        this.G = new w41(this);
        ic0 ic0Var = new ic0(this, false);
        this.H = ic0Var;
        this.J = -1;
        this.a = i;
        this.b = kqbVar;
        hf0 Y = pqb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        ic0Var.p = gl.M(50.0f);
        ic0Var.o = gl.M(13.0f);
        ic0Var.x = false;
        ic0Var.s = gl.M(13.0f);
        ic0Var.h(gl.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final wdc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += gl.M(7.0f);
        }
        wdc wdcVar = new wdc(charSequence, str, z);
        arrayList.add(wdcVar);
        this.L += gl.M(14.0f);
        this.s = Math.max(this.s, wdcVar.a.c);
        this.w = Math.max(this.w, wdcVar.b.c + (z ? gl.M(38.0f) : 0));
        return wdcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.c = j;
        this.M = 0.0f;
        this.L = 0.0f;
        this.s = 0.0f;
        this.w = 0.0f;
        this.h.clear();
        int i = (int) (gl.q.x * 0.95f);
        this.L += gl.M(14.0f);
        enb enbVar = new enb(fg3.k(pdc.t0, j), 14.0f, gl.o());
        this.d = enbVar;
        this.L = enbVar.h() + gl.M(3.0f) + this.L;
        int i2 = this.a;
        enb enbVar2 = new enb(sc6.M0(uv2.r(i2).x(j) ? 2131751758 : 2131751757, null), 14.0f, null);
        this.e = enbVar2;
        this.L = enbVar2.h() + gl.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = sc6.M0(2131751754, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = sc6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = sc6.i0(2131751753, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(12.0f));
            a(yv3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = sc6.M0(2131751752, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = sc6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = ce7.s1(i2).X1(Long.valueOf(j));
            Y1 = ce7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            ce7.s1(i2).o3(0, ce7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            gd7 P0 = ce7.s1(i2).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(sc6.G(max, "Groups", new Object[0]), sc6.M0(2131751759, null), true);
                int min = Math.min(3, this.K.e.size());
                ic0 ic0Var = this.H;
                ic0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    ic0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                ic0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + gl.M(7.66f) + this.w;
        if (X1 == null || X1.verified || cec.C(X1.id)) {
            this.f = null;
            this.L += gl.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            fn2 fn2Var = new fn2(R.drawable.filled_info, 0);
            fn2Var.I = 0.55f;
            fn2Var.J = -0.55f;
            float M = gl.M(1.0f);
            float M2 = gl.M(-1.0f);
            fn2Var.r = M;
            fn2Var.s = M2;
            spannableStringBuilder2.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131751755, null));
            this.f = new enb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + gl.M(12.0f) + gl.M(15.33f) + this.L;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.f = null;
            this.L += gl.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new enb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new gm(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(y57.h0(botVerification.description, false));
            enb enbVar3 = new enb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            enbVar3.a();
            enbVar3.l(5);
            Point point = gl.q;
            enbVar3.o(Math.min(point.x, point.y) * 0.5f);
            enbVar3.q(this);
            this.f = enbVar3;
            this.L = this.f.h() + gl.M(12.0f) + gl.M(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + gl.M(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, ce7.s1(i4).B1(this.c));
                return;
            }
            return;
        }
        if (i == ep7.R3 && ((Long) objArr[0]).longValue() == this.c) {
            gd7 P0 = ce7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            wdc wdcVar = this.n;
            if (wdcVar == null || i5 <= 0) {
                b(this.c, ce7.s1(i4).B1(this.c));
                requestLayout();
            } else {
                wdcVar.b = new enb(sc6.G(i5, "Groups", new Object[0]), 12.0f, gl.o());
                int min = Math.min(3, this.K.e.size());
                ic0 ic0Var = this.H;
                ic0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    ic0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                ic0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ep7.f(i).b(this, ep7.E0);
        ep7.f(i).b(this, ep7.R3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.E0);
        ep7.f(i).n(this, ep7.R3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        kqb kqbVar = this.b;
        int v0 = pqb.g1(kqbVar) ? pqb.v0(pqb.Fa, kqbVar) : -1;
        int i = this.J;
        Drawable drawable = this.I;
        if (i != v0) {
            this.J = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f2 = 2.0f;
        float width = getWidth() / 2.0f;
        float width2 = (getWidth() - this.M) / 2.0f;
        float height = (getHeight() - this.L) / 2.0f;
        float width3 = (getWidth() + this.M) / 2.0f;
        float height2 = (getHeight() + this.L) / 2.0f;
        RectF rectF = this.x;
        rectF.set(width2, height, width3, height2);
        float a = this.y.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i2 = this.O;
        float x = getX();
        float f3 = this.N;
        if (kqbVar != null) {
            kqbVar.b(x, f3, measuredWidth, i2);
        } else {
            pqb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), pqb.U0("paintChatActionBackground", kqbVar));
        if (kqbVar != null ? kqbVar.g() : pqb.b1()) {
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), pqb.U0("paintChatActionBackgroundDarken", kqbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z = dp1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, gl.M(14.0f));
        float M = z + gl.M(14.0f);
        enb enbVar = this.d;
        float f7 = 32.0f;
        enbVar.p = this.M - gl.M(32.0f);
        enbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, v0, canvas);
        canvas.translate(0.0f, this.d.h() + gl.M(3.0f));
        float h = M + this.d.h() + gl.M(3.0f);
        enb enbVar2 = this.e;
        enbVar2.p = this.M - gl.M(32.0f);
        enbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, v0, canvas);
        canvas.translate(0.0f, this.e.h() + gl.M(11.0f));
        float h2 = this.e.h() + gl.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, gl.M(7.0f));
                h2 += gl.M(7.0f);
            }
            canvas.save();
            wdc wdcVar = (wdc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.M / f2)) + gl.M(f4) + this.s;
            float f9 = h2;
            enb enbVar3 = wdcVar.a;
            float f10 = f4;
            boolean z2 = wdcVar.c;
            float f11 = f6;
            RectF rectF2 = wdcVar.d;
            float f12 = f7;
            float f13 = M2 - enbVar3.c;
            float M3 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f);
            enbVar3.p = (M3 - f13) - gl.M(7.66f);
            int i4 = i3;
            enbVar3.c(f13, enbVar3.h() / f8, 0.7f, v0, canvas);
            float M4 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f);
            float M5 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f) + wdcVar.b.c;
            ic0 ic0Var = this.H;
            rectF2.set(M4, f9, M5 + (z2 ? ic0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + gl.M(5.0f) : 0.0f), wdcVar.b.h() + f9);
            if (this.n == wdcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-gl.M(4.0f), -gl.M(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), wdcVar.b.h() / f8);
                hf0 hf0Var = this.F;
                if (hf0Var != null) {
                    hf0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    hf0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            enb enbVar4 = wdcVar.b;
            enbVar4.p = (((this.M / f8) + width) - gl.M(8.0f)) - M3;
            enbVar4.c(M3, wdcVar.b.h() / f8, 1.0f, v0, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f) + wdcVar.b.c + gl.M(f), gl.M(1.0f));
                ic0Var.g(canvas);
                canvas.translate(ic0Var.A + gl.M(1.0f), gl.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, gl.M(f11));
            h2 = gl.M(f11) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f4 = f10;
            f6 = f11;
            f7 = f12;
            f5 = 0.0f;
        }
        float f14 = f2;
        float f15 = f7;
        if (this.f != null) {
            canvas.translate(0.0f, gl.M(12.0f));
            enb enbVar5 = this.f;
            if (enbVar5.f > 1) {
                enbVar5.c(width - (enbVar5.j() / f14), 0.0f, 0.7f, v0, canvas);
            } else {
                enbVar5.p = this.M - gl.M(f15);
                enbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, v0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), uv6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sq1 sq1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        hf0 hf0Var = this.F;
        w41 w41Var = this.G;
        w41 w41Var2 = this.y;
        if (action == 0) {
            w41Var2.c(z2);
            w41Var.c(z);
            hf0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (w41Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof cv1) && (sq1Var = ((cv1) S).p1) != null) {
                    sq1Var.e(true, false);
                }
            } else if (w41Var.i) {
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.c;
                    if (j >= 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putBoolean("open_common", true);
                    S2.presentFragment(new ProfileActivity(bundle, null));
                }
                invalidate();
            }
            w41Var.c(false);
            w41Var2.c(false);
            hf0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            w41Var.c(false);
            w41Var2.c(false);
            hf0Var.setState(new int[0]);
        }
        return w41Var.i || w41Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
