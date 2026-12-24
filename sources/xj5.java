// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xj5 extends FrameLayout implements h0c {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final k0c N;
    public final gn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public ov8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final mf0 a;
    public final og0 b;
    public final xxa c;
    public final yi2 d;
    public final ad0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public xj5(int i, int i2, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = znc.t0;
        this.O = new gn(this, 0L, 350L, a73.h);
        this.N = k0cVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z3 = wi6.a0;
        addView(mf0Var, o6f.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        og0 og0Var = new og0(context, (byte) 2);
        this.b = og0Var;
        xw7.i(og0Var);
        r1c.W(og0Var, z2 ? p0c.Wg : p0c.A6, k0cVar);
        og0Var.setTypeface(bm.o());
        og0Var.setTextSize(16);
        og0Var.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z4 = wi6.a0;
        addView(og0Var, o6f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z5 = wi6.a0;
        addView(xxaVar, o6f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.d = yi2Var;
            yi2Var.b(-1, p0c.X5, p0c.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z6 = wi6.a0;
            addView(yi2Var, o6f.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static ad0 a(boolean z) {
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.f(8);
        ad0Var.p = z ? 0.8f : 1.1f;
        ad0Var.h(p0c.v0(null, p0c.N7, false), p0c.v0(null, p0c.U7, false));
        return ad0Var;
    }

    public static jp2 b(Context context, boolean z) {
        jp2 jp2Var = new jp2(new hn5(new ov8(p0c.vk, p0c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = bm.M(18.0f);
            int M2 = bm.M(18.0f);
            jp2Var.e = M;
            jp2Var.f = M2;
        }
        return jp2Var;
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.a(z, z2);
            return;
        }
        if (this.w != 2 || this.I == z) {
            return;
        }
        this.I = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new kd4((Object) this, (byte) 19));
            this.H.addListener(new xx4((Object) this, (byte) 9));
            this.H.setDuration(180L);
            this.H.setInterpolator(a73.g);
            this.H.start();
        } else {
            float f = this.I ? 0.82f : 1.0f;
            mf0 mf0Var = this.a;
            mf0Var.setScaleX(f);
            mf0Var.setScaleY(this.I ? 0.82f : 1.0f);
            this.J = this.I ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.F = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        ov8 ov8Var;
        super.dispatchDraw(canvas);
        float e = this.O.e(this.P);
        if (e > 0.0f) {
            mf0 mf0Var = this.a;
            float height = (mf0Var.getHeight() / 2.0f) + mf0Var.getY() + bm.M(18.0f);
            float width = (mf0Var.getWidth() / 2.0f) + mf0Var.getX() + bm.M(18.0f);
            canvas.save();
            Paint paint2 = p0c.q0;
            int i = p0c.X5;
            k0c k0cVar = this.N;
            paint2.setColor(p0c.u0(i, k0cVar));
            canvas.drawCircle(width, height, bm.M(11.33f) * e, p0c.q0);
            if (this.R == null) {
                ov8 ov8Var2 = this.T;
                if (ov8Var2 == null) {
                    ov8 ov8Var3 = new ov8(p0c.uk, p0c.vk, -1, -1, this.N);
                    this.T = ov8Var3;
                    ov8Var = ov8Var3;
                } else {
                    ov8Var = ov8Var2;
                }
                ov8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(p0c.u0(p0c.W7, k0cVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, bm.M(10.0f) * e, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.U = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.U.setBounds((int) (width - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.U.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
            this.U.setAlpha((int) (e * 255.0f));
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.F = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        String str;
        TLRPC.Chat chat;
        String str2;
        String str3;
        TLRPC.UserStatus userStatus;
        CharSequence charSequence;
        char c;
        Object obj = this.f;
        if (obj == null || this.r || this.s) {
            return;
        }
        boolean z = obj instanceof String;
        k0c k0cVar = this.N;
        yi2 yi2Var = this.d;
        boolean z2 = this.L;
        mf0 mf0Var = this.a;
        og0 og0Var = this.b;
        ad0 ad0Var = this.e;
        xxa xxaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = mf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = mf0Var.getLayoutParams();
            int M = bm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (yi2Var != null) {
                ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).topMargin = bm.M(25.0f);
                if (wi6.a0) {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).rightMargin = bm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).leftMargin = bm.M(32.0f);
                }
            }
            String str4 = (String) this.f;
            str4.getClass();
            char c2 = 65535;
            switch (str4.hashCode()) {
                case -1716307998:
                    if (str4.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    ad0Var.f(11);
                    break;
                case 1:
                    ad0Var.f(6);
                    break;
                case 2:
                    ad0Var.f(5);
                    break;
                case 3:
                    ad0Var.f(4);
                    break;
                case 4:
                    ad0Var.f(24);
                    break;
                case 5:
                    ad0Var.f(8);
                    break;
                case 6:
                    ad0Var.f(10);
                    break;
                case 7:
                    ad0Var.f(9);
                    break;
                case '\b':
                    ad0Var.f(23);
                    break;
                case '\t':
                    ad0Var.f(7);
                    break;
            }
            this.y = null;
            og0Var.l(this.h, true);
            xxaVar.l(null, false);
            mf0Var.p(null, "50_50", ad0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = mf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = mf0Var.getLayoutParams();
            int M2 = bm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (yi2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) yi2Var.getLayoutParams();
                int M3 = bm.M(29.0f);
                byte b = this.G;
                layoutParams5.topMargin = M3 + b;
                if (wi6.a0) {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).rightMargin = bm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) yi2Var.getLayoutParams()).leftMargin = bm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof TLRPC.User)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                TLRPC.FileLocation fileLocation = chatPhoto != null ? chatPhoto.photo_small : null;
                if (i != 0) {
                    int i2 = pk7.w5;
                    boolean z3 = ((i & 2) == 0 || fileLocation == null) ? false : true;
                    if (z3 || this.h != null || (str2 = this.y) == null || (i & 1) == 0) {
                        str = null;
                    } else {
                        str = chat2.title;
                        if (!str.equals(str2)) {
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        return;
                    }
                } else {
                    str = null;
                }
                ad0Var.p(chat2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    og0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = chat2.title;
                    }
                    this.y = str;
                    og0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = p0c.s6;
                    xxaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = p0c.Xg;
                    }
                    r1c.W(xxaVar, i3, null);
                    xxaVar.setEmojiColor(xxaVar.getTextColor());
                    if (chat2.participants_count != 0) {
                        if (!bf2.T(chat2) || chat2.megagroup) {
                            xxaVar.l(wi6.G(chat2.participants_count, "Members", new Object[0]), false);
                        } else {
                            xxaVar.l(wi6.G(chat2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (chat2.has_geo) {
                        xxaVar.l(wi6.M0(2131748311, null), false);
                    } else if (bf2.t0(chat2)) {
                        if (!bf2.T(chat2) || chat2.megagroup) {
                            xxaVar.l(wi6.M0(2131748307, null), false);
                        } else {
                            xxaVar.l(wi6.M0(2131752279, null), false);
                        }
                    } else if (!bf2.T(chat2) || chat2.megagroup) {
                        xxaVar.l(wi6.M0(2131748310, null), false);
                    } else {
                        xxaVar.l(wi6.M0(2131752290, null), false);
                    }
                }
                mf0Var.g(chat2, ad0Var);
                chat = chat2;
                mf0Var.setRoundRadius(bm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    xxaVar.l(charSequence, true);
                    int i4 = p0c.s6;
                    xxaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = p0c.Xg;
                    }
                    r1c.W(xxaVar, i4, k0cVar);
                    xxaVar.setEmojiColor(xxaVar.getTextColor());
                }
                g();
            }
            TLRPC.User user = (TLRPC.User) obj2;
            if (this.M && moc.D(user)) {
                og0Var.l(wi6.M0(2131745491, null), true);
                xxaVar.l(null, false);
                ad0Var.f(1);
                mf0Var.n(null, "50_50", ad0Var, user);
                ((FrameLayout.LayoutParams) og0Var.getLayoutParams()).topMargin = bm.M(19.0f);
                return;
            }
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation2 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i5 = pk7.w5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.E) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = moc.r(user);
                    if (!str3.equals(this.y)) {
                        z4 = true;
                    }
                }
                if (!z4) {
                    return;
                }
            } else {
                str3 = null;
            }
            ad0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            this.E = userStatus3 != null ? userStatus3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                og0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = moc.r(user);
                }
                this.y = str3;
                og0Var.l(str3, false);
            }
            if (this.n == null) {
                if (user.bot) {
                    int i6 = p0c.s6;
                    xxaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = p0c.Xg;
                    }
                    r1c.W(xxaVar, i6, k0cVar);
                    xxaVar.l(wi6.M0(2131753143, null), false);
                } else {
                    long j = user.id;
                    int i7 = this.x;
                    if (j == znc.h(i7).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || pk7.u1(i7).c0.containsKey(Long.valueOf(user.id)))) {
                        int i8 = p0c.h6;
                        xxaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = p0c.Yg;
                        }
                        r1c.W(xxaVar, i8, k0cVar);
                        xxaVar.l(wi6.M0(2131747419, null), false);
                    } else {
                        int i9 = p0c.s6;
                        xxaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = p0c.Xg;
                        }
                        r1c.W(xxaVar, i9, k0cVar);
                        xxaVar.l(wi6.d0(i7, user, null, null), false);
                    }
                }
                xxaVar.setEmojiColor(xxaVar.getTextColor());
            }
            mf0Var.g(user, ad0Var);
        }
        chat = null;
        mf0Var.setRoundRadius(bm.M((chat == null && chat.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = pk7.u1(this.x).Q2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == qi3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = qi3.j(requirementToContact);
        this.O.g(this.P, true);
        invalidate();
    }

    public yi2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public xxa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.O.e(this.P);
        k0c k0cVar = this.N;
        if (e <= 0.0f && this.w == 2 && (this.I || this.J > 0.0f)) {
            int u0 = p0c.u0(p0c.Q6, k0cVar);
            Paint paint = this.K;
            paint.setColor(u0);
            mf0 mf0Var = this.a;
            canvas.drawCircle((mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft(), (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop(), (bm.M(4.0f) * this.J) + bm.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = wi6.a0;
            byte b = this.G;
            int M = bm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - bm.M(wi6.a0 ? b + 72 : 0.0f);
            if (!this.L) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), p0c.U0(k0cVar));
            } else {
                p0c.i0.setColor(p0c.u0(p0c.Pg, k0cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), p0c.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.d;
        if (yi2Var != null ? yi2Var.a.q : this.I) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // h0c
    public final void updateColors() {
        int textColor;
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = xxaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    xxaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.invalidate();
        }
        try {
            if (!this.s || mf0Var == null) {
                return;
            }
            Drawable s = mf0Var.getImageReceiver().s();
            if (s instanceof ad0) {
                ((ad0) s).h(p0c.v0(null, p0c.N7, false), p0c.v0(null, p0c.U7, false));
                mf0Var.invalidate();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public xj5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
