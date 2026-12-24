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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class wpa extends FrameLayout implements tw7 {
    public final k0c E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public ov8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public dxb N;
    public final mf0 a;
    public final cc9 b;
    public final xxa c;
    public final yi2 d;
    public final upa e;
    public vpa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public wpa(int i, k0c k0cVar, Context context) {
        super(context);
        this.y = znc.t0;
        a73 a73Var = a73.h;
        this.F = new gn(this, 0L, 350L, a73Var);
        this.H = new gn(this, 0L, 350L, a73Var);
        this.L = new Paint();
        this.E = k0cVar;
        this.e = new upa(this, k0cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(mf0Var, n6f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, n6f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        cc9 cc9Var = new cc9(context, b);
        this.b = cc9Var;
        xw7.i(cc9Var);
        r1c.X(cc9Var, this.G ? p0c.w6 : p0c.d5, k0cVar);
        byte b2 = 1;
        cc9Var.setTextSize(1, 12.0f);
        cc9Var.setMaxLines(2);
        cc9Var.setGravity(49);
        cc9Var.setLines(2);
        cc9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(cc9Var, n6f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setTextSize(12);
        xxaVar.setMaxLines(2);
        xxaVar.setGravity(49);
        xxaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(xxaVar, n6f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, k0cVar, context);
        this.d = yi2Var;
        yi2Var.b(p0c.v5, p0c.b5, p0c.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new eea(this, b2));
        addView(yi2Var, n6f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = p0c.c6;
        Drawable W = p0c.W(p0c.u0(i2, k0cVar), bm.M(2.0f), bm.M(2.0f));
        n1c M = r1c.M(i2);
        setBackground(W);
        r1c.j(this, W, null, M, k0cVar);
    }

    public String a() {
        return wi6.M0(2131750402, null);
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
        upa upaVar = this.e;
        upaVar.p = 1.0f;
        cc9 cc9Var = this.b;
        mf0 mf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            cc9Var.setText(a());
            vpa vpaVar = this.f;
            if (vpaVar == null) {
                vpa vpaVar2 = new vpa(getContext(), mf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = vpaVar2;
                vpaVar = vpaVar2;
            }
            mf0Var.n(null, null, vpaVar, null);
        } else {
            boolean D = qi3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = pk7.u1(i).Z1(Long.valueOf(j));
                TL_account.RequirementToContact Q2 = pk7.u1(i).Q2(j);
                this.G = Q2 instanceof TL_account.requirementToContactPremium;
                this.I = qi3.j(Q2);
                int i2 = this.G ? p0c.w6 : p0c.d5;
                k0c k0cVar = this.E;
                r1c.X(cc9Var, i2, k0cVar);
                gnVar2.a(this.G);
                gnVar.a(this.I > 0);
                invalidate();
                upaVar.q(this.h);
                if (this.n != 2) {
                    if (moc.B(this.h)) {
                        cc9Var.setText(wi6.M0(2131745856, null));
                        upaVar.f(12);
                        mf0Var.n(null, null, upaVar, this.h);
                    } else if (moc.D(this.h)) {
                        cc9Var.setText(wi6.M0(2131745491, null));
                        upaVar.f(1);
                        mf0Var.n(null, null, upaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? yx2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && pk7.u1(i).t2(j)) {
                    s4a s4aVar = new s4a(2);
                    s4aVar.b(p0c.u0(p0c.d9, k0cVar));
                    gp2 gp2Var = new gp2(2, s4aVar);
                    gp2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                cc9Var.setText(str);
                mf0Var.g(this.h, upaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.f(true, 0.0f);
                this.I = pk7.u1(i).O1(j);
                gnVar.getClass();
                gnVar.f(true, 0.0f);
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    cc9Var.setText(str);
                } else if (M0 == null) {
                    cc9Var.setText("");
                } else if (M0.monoforum) {
                    cc9Var.setText(ps4.i(i, M0, false));
                } else {
                    cc9Var.setText(M0.title);
                }
                if (bf2.p0(M0)) {
                    ps4.n(i, M0, upaVar, mf0Var);
                } else {
                    upaVar.p(M0);
                    mf0Var.g(M0, upaVar);
                }
                mf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? bm.M(28.0f) : bm.M(16.0f));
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
        xxa xxaVar = this.c;
        l1b l1bVar = (l1b) xxaVar.getTag(R.id.spring_tag);
        if (l1bVar != null) {
            l1bVar.d();
        }
        if (z4) {
            if (z) {
                xxaVar.l(pk7.u1(this.y).C1(qi3.n(tL_forumTopic.from_id), false), false);
            } else {
                xxaVar.l(ps4.j(tL_forumTopic, xxaVar.getTextPaint(), null), false);
            }
            xxaVar.requestLayout();
        }
        if (z2) {
            l1b l1bVar2 = new l1b(new to4(z4 ? 0.0f : 1000.0f));
            m1b m1bVar = new m1b(z4 ? 1000.0f : 0.0f);
            m1bVar.b(1500.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            l1bVar2.b(new p20(this, (byte) 16));
            l1bVar2.a(new mx0(this, (byte) 13));
            xxaVar.setTag(R.id.spring_tag, l1bVar2);
            l1bVar2.h();
        } else {
            cc9 cc9Var = this.b;
            if (z4) {
                xxaVar.setAlpha(1.0f);
                cc9Var.setAlpha(0.0f);
                xxaVar.setTranslationX(0.0f);
                cc9Var.setTranslationX(bm.M(10.0f));
            } else {
                xxaVar.setAlpha(0.0f);
                cc9Var.setAlpha(1.0f);
                xxaVar.setTranslationX(-bm.M(10.0f));
                cc9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.o3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact Q2 = user != null ? pk7.u1(i3).Q2(this.h.id) : null;
            long O1 = this.w < 0 ? pk7.u1(i3).O1(this.w) : qi3.j(Q2);
            boolean z = Q2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == O1) {
                return;
            }
            this.G = z;
            this.I = O1;
            r1c.X(this.b, z ? p0c.w6 : p0c.d5, this.E);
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
        k0c k0cVar;
        float f;
        float f2;
        float f3;
        boolean z;
        ov8 ov8Var;
        float f4;
        dxb dxbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        mf0 mf0Var = this.a;
        if (view == mf0Var && this.n != 2 && (user = this.h) != null && !pk7.L2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.H.e(this.I > 0);
            k0c k0cVar2 = this.E;
            if (e > 0.0f) {
                float measuredWidth = (mf0Var.getMeasuredWidth() / 2.0f) + mf0Var.getLeft() + bm.M(18.0f);
                float measuredHeight = ((mf0Var.getMeasuredHeight() / 2.0f) + mf0Var.getTop()) - bm.M(20.83f);
                dxb dxbVar2 = this.N;
                if (dxbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = dxbVar2.c + bm.M(10.0f);
                        float M2 = bm.M(14.33f);
                        RectF rectF = bm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-bm.M(1.33f), bm.M(-1.33f));
                        int u0 = p0c.u0(p0c.b5, k0cVar2);
                        Paint paint = this.L;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(bm.M(1.33f), bm.M(1.33f));
                        paint.setColor(p0c.u0(p0c.v5, k0cVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        dxbVar = this.N;
                        if (dxbVar == null) {
                            k0cVar = k0cVar2;
                            dxbVar.c(bm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            k0cVar = k0cVar2;
                        }
                    }
                } else {
                    f4 = measuredWidth;
                    f = 0.0f;
                    f3 = 5.0f;
                }
                StringBuilder sb = new StringBuilder("⭐️");
                long j6 = this.I;
                this.M = j6;
                sb.append(bm.p0((int) j6, 0));
                f2 = 9.33f;
                dxbVar2 = new dxb(fbb.V0(sb.toString(), 0.65f, null), 9.33f, bm.o());
                this.N = dxbVar2;
                float M3 = dxbVar2.c + bm.M(10.0f);
                float M22 = bm.M(14.33f);
                RectF rectF2 = bm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-bm.M(1.33f), bm.M(-1.33f));
                int u02 = p0c.u0(p0c.b5, k0cVar2);
                Paint paint2 = this.L;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(bm.M(1.33f), bm.M(1.33f));
                paint2.setColor(p0c.u0(p0c.v5, k0cVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                dxbVar = this.N;
                if (dxbVar == null) {
                }
            } else {
                k0cVar = k0cVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.F.e(this.G);
            if (e2 > f) {
                int bottom = mf0Var.getBottom() - bm.M(9.0f);
                int right = mf0Var.getRight() - bm.M(f2);
                canvas.save();
                p0c.q0.setColor(p0c.u0(p0c.X5, k0cVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, bm.M(12.0f) * e2, p0c.q0);
                ov8 ov8Var2 = this.J;
                if (ov8Var2 == null) {
                    ov8Var = new ov8(p0c.uk, p0c.vk, -1, -1, this.E);
                    this.J = ov8Var;
                } else {
                    ov8Var = ov8Var2;
                }
                ov8Var.d(right - bm.M(10.0f), 0.0f, bottom - bm.M(10.0f), bm.M(10.0f) + right, 0.0f, bm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, bm.M(10.0f) * e2, this.J.f);
                if (this.K == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.K = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.K.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * e2)), (int) (f9 - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * e2)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * e2) + f8), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * e2) + f9));
                this.K.setAlpha((int) (255.0f * e2));
                this.K.draw(canvas);
                canvas.restore();
            }
            if (!this.G) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || pk7.u1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = mf0Var.getBottom() - bm.M(6.0f);
                            int right2 = mf0Var.getRight() - bm.M(10.0f);
                            p0c.q0.setColor(p0c.u0(p0c.X5, k0cVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, bm.M(7.0f) * this.r * f12 * f13, p0c.q0);
                            p0c.q0.setColor(p0c.u0(p0c.N8, k0cVar));
                            canvas.drawCircle(f10, f11, m0c.C(bm.M(f3), this.r, f12, f13), p0c.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    mf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                mf0Var.invalidate();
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
            int bottom22 = mf0Var.getBottom() - bm.M(6.0f);
            int right22 = mf0Var.getRight() - bm.M(10.0f);
            p0c.q0.setColor(p0c.u0(p0c.X5, k0cVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, bm.M(7.0f) * this.r * f122 * f132, p0c.q0);
            p0c.q0.setColor(p0c.u0(p0c.N8, k0cVar));
            canvas.drawCircle(f102, f112, m0c.C(bm.M(f3), this.r, f122, f132), p0c.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public mf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.y).b(this, xw7.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.y).n(this, xw7.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        p0c.l0.setColor(p0c.u0(p0c.v5, this.E));
        p0c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = bm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], p0c.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
