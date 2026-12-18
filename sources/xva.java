// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class xva extends FrameLayout implements r18 {
    public final f6c H;
    public final hn I;
    public boolean J;
    public final hn K;
    public long L;
    public p09 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public y2c Q;
    public final xf0 a;
    public final ch9 b;
    public final t3b c;
    public final ck2 d;
    public final vva e;
    public wva f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public xva(int i, f6c f6cVar, Context context) {
        super(context);
        this.y = ztc.w0;
        i83 i83Var = i83.h;
        this.I = new hn(this, 0L, 350L, i83Var);
        this.K = new hn(this, 0L, 350L, i83Var);
        this.O = new Paint();
        this.H = f6cVar;
        byte b = 0;
        this.e = new vva(this, f6cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(28.0f));
        byte b2 = 2;
        if (i == 2) {
            addView(xf0Var, zdf.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(xf0Var, zdf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ch9 ch9Var = new ch9(context, b2);
        this.b = ch9Var;
        v18.i(ch9Var);
        m7c.X(ch9Var, this.J ? j6c.w6 : j6c.d5, f6cVar);
        ch9Var.setTextSize(1, 12.0f);
        ch9Var.setMaxLines(2);
        ch9Var.setGravity(49);
        ch9Var.setLines(2);
        ch9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(ch9Var, zdf.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setTextSize(12);
        t3bVar.setMaxLines(2);
        t3bVar.setGravity(49);
        t3bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(t3bVar, zdf.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.d = ck2Var;
        ck2Var.b(j6c.v5, j6c.b5, j6c.w5);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(4);
        ck2Var.setProgressDelegate(new uva(this, b));
        addView(ck2Var, zdf.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = j6c.c6;
        Drawable V = j6c.V(j6c.u0(i2, f6cVar), cm.M(2.0f), cm.M(2.0f));
        i7c M = m7c.M(i2);
        setBackground(V);
        m7c.j(this, V, null, M, f6cVar);
    }

    public String a() {
        return on6.M0(2131750415, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (z) {
            return;
        }
        d(null, false, true);
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        String str = charSequence;
        vva vvaVar = this.e;
        vvaVar.p = 1.0f;
        ch9 ch9Var = this.b;
        xf0 xf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            ch9Var.setText(a());
            wva wvaVar = this.f;
            if (wvaVar == null) {
                wva wvaVar2 = new wva(getContext(), xf0Var, true, R.drawable.large_repost_story, this.H);
                this.f = wvaVar2;
                wvaVar = wvaVar2;
            }
            xf0Var.m(null, null, wvaVar, null);
        } else {
            boolean D = gl3.D(j);
            hn hnVar = this.K;
            hn hnVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = ep7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ep7.s1(i).P2(j);
                this.J = P2 instanceof TL_account.requirementToContactPremium;
                this.L = gl3.j(P2);
                int i2 = this.J ? j6c.w6 : j6c.d5;
                f6c f6cVar = this.H;
                m7c.X(ch9Var, i2, f6cVar);
                hnVar2.a(this.J);
                hnVar.a(this.L > 0);
                invalidate();
                vvaVar.q(this.h);
                if (this.n != 2) {
                    if (muc.B(this.h)) {
                        ch9Var.setText(on6.M0(2131745870, null));
                        vvaVar.f(12);
                        xf0Var.m(null, null, vvaVar, this.h);
                    } else if (muc.D(this.h)) {
                        ch9Var.setText(on6.M0(2131745505, null));
                        vvaVar.f(1);
                        xf0Var.m(null, null, vvaVar, this.h);
                    }
                    xf0Var.setRoundRadius(cm.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? gz2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && ep7.s1(i).r2(j)) {
                    oaa oaaVar = new oaa(2);
                    oaaVar.b(j6c.u0(j6c.d9, f6cVar));
                    mq2 mq2Var = new mq2(2, oaaVar);
                    mq2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                ch9Var.setText(str);
                xf0Var.g(this.h, vvaVar);
                xf0Var.setRoundRadius(cm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                hnVar2.e(true, 0.0f);
                this.L = ep7.s1(i).M1(j);
                hnVar.getClass();
                hnVar.e(true, 0.0f);
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    ch9Var.setText(str);
                } else if (M0 == null) {
                    ch9Var.setText("");
                } else if (M0.monoforum) {
                    ch9Var.setText(lw4.i(i, M0, false));
                } else {
                    ch9Var.setText(M0.title);
                }
                if (dg2.p0(M0)) {
                    lw4.n(i, M0, vvaVar, xf0Var);
                } else {
                    vvaVar.p(M0);
                    xf0Var.g(M0, vvaVar);
                }
                xf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? cm.M(28.0f) : cm.M(16.0f));
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2) {
        boolean z3 = this.x;
        boolean z4 = tL_forumTopic != null;
        if (z3 == z4 && z2) {
            return;
        }
        t3b t3bVar = this.c;
        j7b j7bVar = (j7b) t3bVar.getTag(R.id.spring_tag);
        if (j7bVar != null) {
            j7bVar.d();
        }
        if (z4) {
            if (z) {
                t3bVar.l(ep7.s1(this.y).A1(gl3.n(tL_forumTopic.from_id), false), false);
            } else {
                t3bVar.l(lw4.j(tL_forumTopic, t3bVar.getTextPaint(), null), false);
            }
            t3bVar.requestLayout();
        }
        if (z2) {
            j7b j7bVar2 = new j7b(new ns4(z4 ? 0.0f : 1000.0f));
            k7b k7bVar = new k7b(z4 ? 1000.0f : 0.0f);
            k7bVar.b(1500.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            j7bVar2.b(new z20(this, (byte) 16));
            j7bVar2.a(new ey0(this, (byte) 13));
            t3bVar.setTag(R.id.spring_tag, j7bVar2);
            j7bVar2.h();
        } else {
            ch9 ch9Var = this.b;
            if (z4) {
                t3bVar.setAlpha(1.0f);
                ch9Var.setAlpha(0.0f);
                t3bVar.setTranslationX(0.0f);
                ch9Var.setTranslationX(cm.M(10.0f));
            } else {
                t3bVar.setAlpha(0.0f);
                ch9Var.setAlpha(1.0f);
                t3bVar.setTranslationX(-cm.M(10.0f));
                ch9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? ep7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? ep7.s1(i3).M1(this.w) : gl3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.J == z && this.L == M1) {
                return;
            }
            this.J = z;
            this.L = M1;
            m7c.X(this.b, z ? j6c.w6 : j6c.d5, this.H);
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TLRPC.User user;
        f6c f6cVar;
        float f;
        float f2;
        float f3;
        boolean z;
        p09 p09Var;
        float f4;
        y2c y2cVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        xf0 xf0Var = this.a;
        if (view == xf0Var && this.n != 2 && (user = this.h) != null && !ep7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.K.d(this.L > 0);
            f6c f6cVar2 = this.H;
            if (d > 0.0f) {
                float measuredWidth = (xf0Var.getMeasuredWidth() / 2.0f) + xf0Var.getLeft() + cm.M(18.0f);
                float measuredHeight = ((xf0Var.getMeasuredHeight() / 2.0f) + xf0Var.getTop()) - cm.M(20.83f);
                y2c y2cVar2 = this.Q;
                if (y2cVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = y2cVar2.c + cm.M(10.0f);
                        float M2 = cm.M(14.33f);
                        RectF rectF = cm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-cm.M(1.33f), cm.M(-1.33f));
                        int u0 = j6c.u0(j6c.b5, f6cVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(cm.M(1.33f), cm.M(1.33f));
                        paint.setColor(j6c.u0(j6c.v5, f6cVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        y2cVar = this.Q;
                        if (y2cVar == null) {
                            f6cVar = f6cVar2;
                            y2cVar.c(cm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            f6cVar = f6cVar2;
                        }
                    }
                } else {
                    f4 = measuredWidth;
                    f = 0.0f;
                    f3 = 5.0f;
                }
                StringBuilder sb = new StringBuilder("⭐️");
                long j6 = this.L;
                this.P = j6;
                sb.append(cm.p0((int) j6, 0));
                f2 = 9.33f;
                y2cVar2 = new y2c(fhb.c1(sb.toString(), 0.65f, null), 9.33f, cm.o());
                this.Q = y2cVar2;
                float M3 = y2cVar2.c + cm.M(10.0f);
                float M22 = cm.M(14.33f);
                RectF rectF2 = cm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-cm.M(1.33f), cm.M(-1.33f));
                int u02 = j6c.u0(j6c.b5, f6cVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(cm.M(1.33f), cm.M(1.33f));
                paint2.setColor(j6c.u0(j6c.v5, f6cVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                y2cVar = this.Q;
                if (y2cVar == null) {
                }
            } else {
                f6cVar = f6cVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.I.d(this.J);
            if (d2 > f) {
                int bottom = xf0Var.getBottom() - cm.M(9.0f);
                int right = xf0Var.getRight() - cm.M(f2);
                canvas.save();
                j6c.q0.setColor(j6c.u0(j6c.X5, f6cVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, cm.M(12.0f) * d2, j6c.q0);
                p09 p09Var2 = this.M;
                if (p09Var2 == null) {
                    p09Var = new p09(j6c.uk, j6c.vk, -1, -1, this.H);
                    this.M = p09Var;
                } else {
                    p09Var = p09Var2;
                }
                p09Var.d(right - cm.M(10.0f), 0.0f, bottom - cm.M(10.0f), cm.M(10.0f) + right, 0.0f, cm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, cm.M(10.0f) * d2, this.M.f);
                if (this.N == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.N = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.N.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d2)), (int) (f9 - (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f) * d2)), (int) (((this.N.getIntrinsicWidth() / 2.0f) * 0.875f * d2) + f8), (int) (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f * d2) + f9));
                this.N.setAlpha((int) (255.0f * d2));
                this.N.draw(canvas);
                canvas.restore();
            }
            if (!this.J) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ep7.s1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = xf0Var.getBottom() - cm.M(6.0f);
                            int right2 = xf0Var.getRight() - cm.M(10.0f);
                            j6c.q0.setColor(j6c.u0(j6c.X5, f6cVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, cm.M(7.0f) * this.r * f12 * f13, j6c.q0);
                            j6c.q0.setColor(j6c.u0(j6c.N8, f6cVar));
                            canvas.drawCircle(f10, f11, cyb.C(cm.M(f3), this.r, f12, f13), j6c.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    xf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                xf0Var.invalidate();
                                invalidate();
                                return drawChild;
                            }
                        }
                    }
                }
            }
            z = false;
            if (!z) {
            }
            int bottom22 = xf0Var.getBottom() - cm.M(6.0f);
            int right22 = xf0Var.getRight() - cm.M(10.0f);
            j6c.q0.setColor(j6c.u0(j6c.X5, f6cVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, cm.M(7.0f) * this.r * f122 * f132, j6c.q0);
            j6c.q0.setColor(j6c.u0(j6c.N8, f6cVar));
            canvas.drawCircle(f102, f112, cyb.C(cm.M(f3), this.r, f122, f132), j6c.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public xf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.y).b(this, v18.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.y).n(this, v18.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xf0 xf0Var = this.a;
        int measuredWidth = (xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft();
        int measuredHeight = (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop();
        j6c.l0.setColor(j6c.u0(j6c.v5, this.H));
        j6c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = cm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = cm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, xf0Var.getRoundRadius()[0], xf0Var.getRoundRadius()[0], j6c.l0);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
