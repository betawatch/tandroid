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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vic extends View implements nt7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final fg0 F;
    public final u51 G;
    public final gd0 H;
    public final Drawable I;
    public int J;
    public og7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final hvb b;
    public long c;
    public asb d;
    public asb e;
    public asb f;
    public final ArrayList h;
    public uic n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final u51 y;

    public vic(int i, hvb hvbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new u51(this);
        this.E = new RectF();
        this.G = new u51(this);
        gd0 gd0Var = new gd0(this, false);
        this.H = gd0Var;
        this.J = -1;
        this.a = i;
        this.b = hvbVar;
        fg0 Y = lvb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        gd0Var.p = pl.M(50.0f);
        gd0Var.o = pl.M(13.0f);
        gd0Var.x = false;
        gd0Var.s = pl.M(13.0f);
        gd0Var.h(pl.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final uic a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += pl.M(7.0f);
        }
        uic uicVar = new uic(charSequence, str, z);
        arrayList.add(uicVar);
        this.L += pl.M(14.0f);
        this.s = Math.max(this.s, uicVar.a.c);
        this.w = Math.max(this.w, uicVar.b.c + (z ? pl.M(38.0f) : 0));
        return uicVar;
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
        int i = (int) (pl.q.x * 0.95f);
        this.L += pl.M(14.0f);
        asb asbVar = new asb(uh3.k(nic.t0, j), 14.0f, pl.o());
        this.d = asbVar;
        this.L = asbVar.h() + pl.M(3.0f) + this.L;
        int i2 = this.a;
        asb asbVar2 = new asb(ag6.M0(ix2.r(i2).x(j) ? 2131751758 : 2131751757, null), 14.0f, null);
        this.e = asbVar2;
        this.L = asbVar2.h() + pl.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = ag6.M0(2131751754, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = ag6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = ag6.i0(2131751753, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pl.M(12.0f));
            a(ux3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = ag6.M0(2131751752, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = ag6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = kh7.s1(i2).X1(Long.valueOf(j));
            Y1 = kh7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            kh7.s1(i2).o3(0, kh7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            og7 P0 = kh7.s1(i2).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(ag6.G(max, "Groups", new Object[0]), ag6.M0(2131751759, null), true);
                int min = Math.min(3, this.K.e.size());
                gd0 gd0Var = this.H;
                gd0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    gd0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                gd0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + pl.M(7.66f) + this.w;
        if (X1 == null || X1.verified || bjc.C(X1.id)) {
            this.f = null;
            this.L += pl.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            no2 no2Var = new no2(R.drawable.filled_info, 0);
            no2Var.I = 0.55f;
            no2Var.J = -0.55f;
            float M = pl.M(1.0f);
            float M2 = pl.M(-1.0f);
            no2Var.r = M;
            no2Var.s = M2;
            spannableStringBuilder2.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ag6.M0(2131751755, null));
            this.f = new asb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + pl.M(12.0f) + pl.M(15.33f) + this.L;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.f = null;
            this.L += pl.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new asb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new pm(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(e97.h0(botVerification.description, false));
            asb asbVar3 = new asb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            asbVar3.a();
            asbVar3.l(5);
            Point point = pl.q;
            asbVar3.o(Math.min(point.x, point.y) * 0.5f);
            asbVar3.q(this);
            this.f = asbVar3;
            this.L = this.f.h() + pl.M(12.0f) + pl.M(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + pl.M(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, kh7.s1(i4).B1(this.c));
                return;
            }
            return;
        }
        if (i == rt7.S3 && ((Long) objArr[0]).longValue() == this.c) {
            og7 P0 = kh7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            uic uicVar = this.n;
            if (uicVar == null || i5 <= 0) {
                b(this.c, kh7.s1(i4).B1(this.c));
                requestLayout();
            } else {
                uicVar.b = new asb(ag6.G(i5, "Groups", new Object[0]), 12.0f, pl.o());
                int min = Math.min(3, this.K.e.size());
                gd0 gd0Var = this.H;
                gd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    gd0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                gd0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        rt7.f(i).b(this, rt7.G0);
        rt7.f(i).b(this, rt7.S3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rt7.f(i).n(this, rt7.G0);
        rt7.f(i).n(this, rt7.S3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        hvb hvbVar = this.b;
        int v0 = lvb.g1(hvbVar) ? lvb.v0(lvb.Fa, hvbVar) : -1;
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
        if (hvbVar != null) {
            hvbVar.c(x, f3, measuredWidth, i2);
        } else {
            lvb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.U0("paintChatActionBackground", hvbVar));
        if (hvbVar != null ? hvbVar.h() : lvb.b1()) {
            canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.U0("paintChatActionBackgroundDarken", hvbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float y = cq1.y(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, pl.M(14.0f));
        float M = y + pl.M(14.0f);
        asb asbVar = this.d;
        float f7 = 32.0f;
        asbVar.p = this.M - pl.M(32.0f);
        asbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, v0, canvas);
        canvas.translate(0.0f, this.d.h() + pl.M(3.0f));
        float h = M + this.d.h() + pl.M(3.0f);
        asb asbVar2 = this.e;
        asbVar2.p = this.M - pl.M(32.0f);
        asbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, v0, canvas);
        canvas.translate(0.0f, this.e.h() + pl.M(11.0f));
        float h2 = this.e.h() + pl.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, pl.M(7.0f));
                h2 += pl.M(7.0f);
            }
            canvas.save();
            uic uicVar = (uic) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.M / f2)) + pl.M(f4) + this.s;
            float f9 = h2;
            asb asbVar3 = uicVar.a;
            float f10 = f4;
            boolean z = uicVar.c;
            float f11 = f6;
            RectF rectF2 = uicVar.d;
            float f12 = f7;
            float f13 = M2 - asbVar3.c;
            float M3 = (width - (this.M / f8)) + pl.M(f10) + this.s + pl.M(7.66f);
            asbVar3.p = (M3 - f13) - pl.M(7.66f);
            int i4 = i3;
            asbVar3.c(f13, asbVar3.h() / f8, 0.7f, v0, canvas);
            float M4 = (width - (this.M / f8)) + pl.M(f10) + this.s + pl.M(7.66f);
            float M5 = (width - (this.M / f8)) + pl.M(f10) + this.s + pl.M(7.66f) + uicVar.b.c;
            gd0 gd0Var = this.H;
            rectF2.set(M4, f9, M5 + (z ? gd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + pl.M(5.0f) : 0.0f), uicVar.b.h() + f9);
            if (this.n == uicVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-pl.M(4.0f), -pl.M(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), uicVar.b.h() / f8);
                fg0 fg0Var = this.F;
                if (fg0Var != null) {
                    fg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    fg0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            asb asbVar4 = uicVar.b;
            asbVar4.p = (((this.M / f8) + width) - pl.M(8.0f)) - M3;
            asbVar4.c(M3, uicVar.b.h() / f8, 1.0f, v0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + pl.M(f10) + this.s + pl.M(7.66f) + uicVar.b.c + pl.M(f), pl.M(1.0f));
                gd0Var.g(canvas);
                canvas.translate(gd0Var.A + pl.M(1.0f), pl.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, pl.M(f11));
            h2 = pl.M(f11) + f9;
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
            canvas.translate(0.0f, pl.M(12.0f));
            asb asbVar5 = this.f;
            if (asbVar5.f > 1) {
                asbVar5.c(width - (asbVar5.j() / f14), 0.0f, 0.7f, v0, canvas);
            } else {
                asbVar5.p = this.M - pl.M(f15);
                asbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, v0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), wx6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rr1 rr1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        fg0 fg0Var = this.F;
        u51 u51Var = this.G;
        u51 u51Var2 = this.y;
        if (action == 0) {
            u51Var2.c(z2);
            u51Var.c(z);
            fg0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (u51Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof bw1) && (rr1Var = ((bw1) S).p1) != null) {
                    rr1Var.e(true, false);
                }
            } else if (u51Var.i) {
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
            u51Var.c(false);
            u51Var2.c(false);
            fg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
            u51Var2.c(false);
            fg0Var.setState(new int[0]);
        }
        return u51Var.i || u51Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
