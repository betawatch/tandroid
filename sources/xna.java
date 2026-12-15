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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class xna extends FrameLayout implements ov7 {
    public final ayb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public vt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public vub N;
    public final mf0 a;
    public final fa9 b;
    public final wva c;
    public final yi2 d;
    public final vna e;
    public wna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public xna(int i, ayb aybVar, Context context) {
        super(context);
        this.y = glc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = aybVar;
        this.e = new vna(this, aybVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(mf0Var, j3f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, j3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        fa9 fa9Var = new fa9(context, b);
        this.b = fa9Var;
        sv7.i(fa9Var);
        gzb.X(fa9Var, this.G ? eyb.w6 : eyb.d5, aybVar);
        fa9Var.setTextSize(1, 12.0f);
        fa9Var.setMaxLines(2);
        fa9Var.setGravity(49);
        fa9Var.setLines(2);
        fa9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(fa9Var, j3f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setTextSize(12);
        wvaVar.setMaxLines(2);
        wvaVar.setGravity(49);
        wvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(wvaVar, j3f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, aybVar, context);
        this.d = yi2Var;
        yi2Var.b(eyb.v5, eyb.b5, eyb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new un9(this, (byte) 28));
        addView(yi2Var, j3f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = eyb.c6;
        Drawable V = eyb.V(eyb.u0(i2, aybVar), bm.M(2.0f), bm.M(2.0f));
        czb M = gzb.M(i2);
        setBackground(V);
        gzb.j(this, V, null, M, aybVar);
    }

    public String a() {
        return ii6.M0(2131750439, null);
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
        vna vnaVar = this.e;
        vnaVar.p = 1.0f;
        fa9 fa9Var = this.b;
        mf0 mf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            fa9Var.setText(a());
            wna wnaVar = this.f;
            if (wnaVar == null) {
                wna wnaVar2 = new wna(getContext(), mf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = wnaVar2;
                wnaVar = wnaVar2;
            }
            mf0Var.n(null, null, wnaVar, null);
        } else {
            boolean D = si3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = mj7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = mj7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = si3.j(P2);
                int i2 = this.G ? eyb.w6 : eyb.d5;
                ayb aybVar = this.E;
                gzb.X(fa9Var, i2, aybVar);
                gnVar2.a(this.G);
                gnVar.a(this.I > 0);
                invalidate();
                vnaVar.q(this.h);
                if (this.n != 2) {
                    if (tlc.B(this.h)) {
                        fa9Var.setText(ii6.M0(2131745906, null));
                        vnaVar.f(12);
                        mf0Var.n(null, null, vnaVar, this.h);
                    } else if (tlc.D(this.h)) {
                        fa9Var.setText(ii6.M0(2131745541, null));
                        vnaVar.f(1);
                        mf0Var.n(null, null, vnaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? by2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && mj7.s1(i).r2(j)) {
                    w2a w2aVar = new w2a(2);
                    w2aVar.b(eyb.u0(eyb.d9, aybVar));
                    ip2 ip2Var = new ip2(2, w2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                fa9Var.setText(str);
                mf0Var.g(this.h, vnaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = mj7.s1(i).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    fa9Var.setText(str);
                } else if (M0 == null) {
                    fa9Var.setText("");
                } else if (M0.monoforum) {
                    fa9Var.setText(ps4.i(i, M0, false));
                } else {
                    fa9Var.setText(M0.title);
                }
                if (bf2.p0(M0)) {
                    ps4.n(i, M0, vnaVar, mf0Var);
                } else {
                    vnaVar.p(M0);
                    mf0Var.g(M0, vnaVar);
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
        wva wvaVar = this.c;
        nza nzaVar = (nza) wvaVar.getTag(R.id.spring_tag);
        if (nzaVar != null) {
            nzaVar.d();
        }
        if (z4) {
            if (z) {
                wvaVar.l(mj7.s1(this.y).A1(si3.n(tL_forumTopic.from_id), false), false);
            } else {
                wvaVar.l(ps4.j(tL_forumTopic, wvaVar.getTextPaint(), null), false);
            }
            wvaVar.requestLayout();
        }
        if (z2) {
            nza nzaVar2 = new nza(new vo4(z4 ? 0.0f : 1000.0f));
            oza ozaVar = new oza(z4 ? 1000.0f : 0.0f);
            ozaVar.b(1500.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            nzaVar2.b(new p20(this, (byte) 16));
            nzaVar2.a(new qx0(this, (byte) 13));
            wvaVar.setTag(R.id.spring_tag, nzaVar2);
            nzaVar2.h();
        } else {
            fa9 fa9Var = this.b;
            if (z4) {
                wvaVar.setAlpha(1.0f);
                fa9Var.setAlpha(0.0f);
                wvaVar.setTranslationX(0.0f);
                fa9Var.setTranslationX(bm.M(10.0f));
            } else {
                wvaVar.setAlpha(0.0f);
                fa9Var.setAlpha(1.0f);
                wvaVar.setTranslationX(-bm.M(10.0f));
                fa9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? mj7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? mj7.s1(i3).M1(this.w) : si3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            gzb.X(this.b, z ? eyb.w6 : eyb.d5, this.E);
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
        ayb aybVar;
        float f;
        float f2;
        float f3;
        boolean z;
        vt8 vt8Var;
        float f4;
        vub vubVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        mf0 mf0Var = this.a;
        if (view == mf0Var && this.n != 2 && (user = this.h) != null && !mj7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            ayb aybVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (mf0Var.getMeasuredWidth() / 2.0f) + mf0Var.getLeft() + bm.M(18.0f);
                float measuredHeight = ((mf0Var.getMeasuredHeight() / 2.0f) + mf0Var.getTop()) - bm.M(20.83f);
                vub vubVar2 = this.N;
                if (vubVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = vubVar2.c + bm.M(10.0f);
                        float M2 = bm.M(14.33f);
                        RectF rectF = bm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-bm.M(1.33f), bm.M(-1.33f));
                        int u0 = eyb.u0(eyb.b5, aybVar2);
                        Paint paint = this.L;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(bm.M(1.33f), bm.M(1.33f));
                        paint.setColor(eyb.u0(eyb.v5, aybVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        vubVar = this.N;
                        if (vubVar == null) {
                            aybVar = aybVar2;
                            vubVar.c(bm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            aybVar = aybVar2;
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
                vubVar2 = new vub(k9b.V0(sb.toString(), 0.65f, null), 9.33f, bm.o());
                this.N = vubVar2;
                float M3 = vubVar2.c + bm.M(10.0f);
                float M22 = bm.M(14.33f);
                RectF rectF2 = bm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-bm.M(1.33f), bm.M(-1.33f));
                int u02 = eyb.u0(eyb.b5, aybVar2);
                Paint paint2 = this.L;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(bm.M(1.33f), bm.M(1.33f));
                paint2.setColor(eyb.u0(eyb.v5, aybVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                vubVar = this.N;
                if (vubVar == null) {
                }
            } else {
                aybVar = aybVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = mf0Var.getBottom() - bm.M(9.0f);
                int right = mf0Var.getRight() - bm.M(f2);
                canvas.save();
                eyb.q0.setColor(eyb.u0(eyb.X5, aybVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, bm.M(12.0f) * d2, eyb.q0);
                vt8 vt8Var2 = this.J;
                if (vt8Var2 == null) {
                    vt8Var = new vt8(eyb.uk, eyb.vk, -1, -1, this.E);
                    this.J = vt8Var;
                } else {
                    vt8Var = vt8Var2;
                }
                vt8Var.d(right - bm.M(10.0f), 0.0f, bottom - bm.M(10.0f), bm.M(10.0f) + right, 0.0f, bm.M(10.0f) + bottom);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || mj7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = mf0Var.getBottom() - bm.M(6.0f);
                            int right2 = mf0Var.getRight() - bm.M(10.0f);
                            eyb.q0.setColor(eyb.u0(eyb.X5, aybVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, bm.M(7.0f) * this.r * f12 * f13, eyb.q0);
                            eyb.q0.setColor(eyb.u0(eyb.N8, aybVar));
                            canvas.drawCircle(f10, f11, l4c.B(bm.M(f3), this.r, f12, f13), eyb.q0);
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
            eyb.q0.setColor(eyb.u0(eyb.X5, aybVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, bm.M(7.0f) * this.r * f122 * f132, eyb.q0);
            eyb.q0.setColor(eyb.u0(eyb.N8, aybVar));
            canvas.drawCircle(f102, f112, l4c.B(bm.M(f3), this.r, f122, f132), eyb.q0);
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
        sv7.f(this.y).b(this, sv7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.y).n(this, sv7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        eyb.l0.setColor(eyb.u0(eyb.v5, this.E));
        eyb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = bm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], eyb.l0);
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
