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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class zna extends FrameLayout implements qv7 {
    public final cyb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public xt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public xub N;
    public final mf0 a;
    public final ha9 b;
    public final yva c;
    public final yi2 d;
    public final xna e;
    public yna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public zna(int i, cyb cybVar, Context context) {
        super(context);
        this.y = ilc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = cybVar;
        this.e = new xna(this, cybVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(mf0Var, l3f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, l3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ha9 ha9Var = new ha9(context, b);
        this.b = ha9Var;
        uv7.i(ha9Var);
        izb.X(ha9Var, this.G ? gyb.w6 : gyb.d5, cybVar);
        ha9Var.setTextSize(1, 12.0f);
        ha9Var.setMaxLines(2);
        ha9Var.setGravity(49);
        ha9Var.setLines(2);
        ha9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(ha9Var, l3f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setTextSize(12);
        yvaVar.setMaxLines(2);
        yvaVar.setGravity(49);
        yvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(yvaVar, l3f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, cybVar, context);
        this.d = yi2Var;
        yi2Var.b(gyb.v5, gyb.b5, gyb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new wn9(this, (byte) 28));
        addView(yi2Var, l3f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = gyb.c6;
        Drawable V = gyb.V(gyb.u0(i2, cybVar), bm.M(2.0f), bm.M(2.0f));
        ezb M = izb.M(i2);
        setBackground(V);
        izb.j(this, V, null, M, cybVar);
    }

    public String a() {
        return ki6.M0(2131750439, null);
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
        xna xnaVar = this.e;
        xnaVar.p = 1.0f;
        ha9 ha9Var = this.b;
        mf0 mf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            ha9Var.setText(a());
            yna ynaVar = this.f;
            if (ynaVar == null) {
                yna ynaVar2 = new yna(getContext(), mf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = ynaVar2;
                ynaVar = ynaVar2;
            }
            mf0Var.n(null, null, ynaVar, null);
        } else {
            boolean D = si3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = oj7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = oj7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = si3.j(P2);
                int i2 = this.G ? gyb.w6 : gyb.d5;
                cyb cybVar = this.E;
                izb.X(ha9Var, i2, cybVar);
                gnVar2.a(this.G);
                gnVar.a(this.I > 0);
                invalidate();
                xnaVar.q(this.h);
                if (this.n != 2) {
                    if (wlc.B(this.h)) {
                        ha9Var.setText(ki6.M0(2131745906, null));
                        xnaVar.f(12);
                        mf0Var.n(null, null, xnaVar, this.h);
                    } else if (wlc.D(this.h)) {
                        ha9Var.setText(ki6.M0(2131745541, null));
                        xnaVar.f(1);
                        mf0Var.n(null, null, xnaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? by2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && oj7.s1(i).r2(j)) {
                    y2a y2aVar = new y2a(2);
                    y2aVar.b(gyb.u0(gyb.d9, cybVar));
                    ip2 ip2Var = new ip2(2, y2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                ha9Var.setText(str);
                mf0Var.g(this.h, xnaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = oj7.s1(i).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    ha9Var.setText(str);
                } else if (M0 == null) {
                    ha9Var.setText("");
                } else if (M0.monoforum) {
                    ha9Var.setText(ps4.i(i, M0, false));
                } else {
                    ha9Var.setText(M0.title);
                }
                if (bf2.p0(M0)) {
                    ps4.n(i, M0, xnaVar, mf0Var);
                } else {
                    xnaVar.p(M0);
                    mf0Var.g(M0, xnaVar);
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
        yva yvaVar = this.c;
        pza pzaVar = (pza) yvaVar.getTag(R.id.spring_tag);
        if (pzaVar != null) {
            pzaVar.d();
        }
        if (z4) {
            if (z) {
                yvaVar.l(oj7.s1(this.y).A1(si3.n(tL_forumTopic.from_id), false), false);
            } else {
                yvaVar.l(ps4.j(tL_forumTopic, yvaVar.getTextPaint(), null), false);
            }
            yvaVar.requestLayout();
        }
        if (z2) {
            pza pzaVar2 = new pza(new vo4(z4 ? 0.0f : 1000.0f));
            qza qzaVar = new qza(z4 ? 1000.0f : 0.0f);
            qzaVar.b(1500.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            pzaVar2.b(new p20(this, (byte) 16));
            pzaVar2.a(new qx0(this, (byte) 13));
            yvaVar.setTag(R.id.spring_tag, pzaVar2);
            pzaVar2.h();
        } else {
            ha9 ha9Var = this.b;
            if (z4) {
                yvaVar.setAlpha(1.0f);
                ha9Var.setAlpha(0.0f);
                yvaVar.setTranslationX(0.0f);
                ha9Var.setTranslationX(bm.M(10.0f));
            } else {
                yvaVar.setAlpha(0.0f);
                ha9Var.setAlpha(1.0f);
                yvaVar.setTranslationX(-bm.M(10.0f));
                ha9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? oj7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? oj7.s1(i3).M1(this.w) : si3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            izb.X(this.b, z ? gyb.w6 : gyb.d5, this.E);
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
        cyb cybVar;
        float f;
        float f2;
        float f3;
        boolean z;
        xt8 xt8Var;
        float f4;
        xub xubVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        mf0 mf0Var = this.a;
        if (view == mf0Var && this.n != 2 && (user = this.h) != null && !oj7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            cyb cybVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (mf0Var.getMeasuredWidth() / 2.0f) + mf0Var.getLeft() + bm.M(18.0f);
                float measuredHeight = ((mf0Var.getMeasuredHeight() / 2.0f) + mf0Var.getTop()) - bm.M(20.83f);
                xub xubVar2 = this.N;
                if (xubVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = xubVar2.c + bm.M(10.0f);
                        float M2 = bm.M(14.33f);
                        RectF rectF = bm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-bm.M(1.33f), bm.M(-1.33f));
                        int u0 = gyb.u0(gyb.b5, cybVar2);
                        Paint paint = this.L;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(bm.M(1.33f), bm.M(1.33f));
                        paint.setColor(gyb.u0(gyb.v5, cybVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        xubVar = this.N;
                        if (xubVar == null) {
                            cybVar = cybVar2;
                            xubVar.c(bm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            cybVar = cybVar2;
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
                xubVar2 = new xub(m9b.V0(sb.toString(), 0.65f, null), 9.33f, bm.o());
                this.N = xubVar2;
                float M3 = xubVar2.c + bm.M(10.0f);
                float M22 = bm.M(14.33f);
                RectF rectF2 = bm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-bm.M(1.33f), bm.M(-1.33f));
                int u02 = gyb.u0(gyb.b5, cybVar2);
                Paint paint2 = this.L;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(bm.M(1.33f), bm.M(1.33f));
                paint2.setColor(gyb.u0(gyb.v5, cybVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                xubVar = this.N;
                if (xubVar == null) {
                }
            } else {
                cybVar = cybVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = mf0Var.getBottom() - bm.M(9.0f);
                int right = mf0Var.getRight() - bm.M(f2);
                canvas.save();
                gyb.q0.setColor(gyb.u0(gyb.X5, cybVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, bm.M(12.0f) * d2, gyb.q0);
                xt8 xt8Var2 = this.J;
                if (xt8Var2 == null) {
                    xt8Var = new xt8(gyb.uk, gyb.vk, -1, -1, this.E);
                    this.J = xt8Var;
                } else {
                    xt8Var = xt8Var2;
                }
                xt8Var.d(right - bm.M(10.0f), 0.0f, bottom - bm.M(10.0f), bm.M(10.0f) + right, 0.0f, bm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, bm.M(10.0f) * d2, this.J.f);
                if (this.K == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.K = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.K.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d2)), (int) (f9 - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * d2)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * d2) + f8), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * d2) + f9));
                this.K.setAlpha((int) (255.0f * d2));
                this.K.draw(canvas);
                canvas.restore();
            }
            if (!this.G) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || oj7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = mf0Var.getBottom() - bm.M(6.0f);
                            int right2 = mf0Var.getRight() - bm.M(10.0f);
                            gyb.q0.setColor(gyb.u0(gyb.X5, cybVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, bm.M(7.0f) * this.r * f12 * f13, gyb.q0);
                            gyb.q0.setColor(gyb.u0(gyb.N8, cybVar));
                            canvas.drawCircle(f10, f11, n4c.B(bm.M(f3), this.r, f12, f13), gyb.q0);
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
            gyb.q0.setColor(gyb.u0(gyb.X5, cybVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, bm.M(7.0f) * this.r * f122 * f132, gyb.q0);
            gyb.q0.setColor(gyb.u0(gyb.N8, cybVar));
            canvas.drawCircle(f102, f112, n4c.B(bm.M(f3), this.r, f122, f132), gyb.q0);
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
        uv7.f(this.y).b(this, uv7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.y).n(this, uv7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        gyb.l0.setColor(gyb.u0(gyb.v5, this.E));
        gyb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = bm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], gyb.l0);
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
