// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vnc extends FrameLayout implements h0c {
    public final k0c a;
    public final mf0 b;
    public final og0 c;
    public final xxa d;
    public final ImageView e;
    public final ad0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public vnc(Context context, k0c k0cVar) {
        super(context);
        this.r = znc.t0;
        this.x = true;
        this.a = k0cVar;
        this.s = p0c.u0(p0c.s6, k0cVar);
        this.w = p0c.u0(p0c.h6, k0cVar);
        this.f = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = wi6.a0;
        addView(mf0Var, n6f.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        og0 og0Var = new og0(context, (byte) 5);
        this.c = og0Var;
        xw7.i(og0Var);
        r1c.W(og0Var, p0c.A6, k0cVar);
        og0Var.setTextSize(17);
        og0Var.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z2 = wi6.a0;
        addView(og0Var, n6f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z3 = wi6.a0;
        addView(xxaVar, n6f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = wi6.a0;
        addView(imageView, n6f.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        mf0 mf0Var = this.b;
        xxa xxaVar = this.d;
        og0 og0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            og0Var.k("");
            xxaVar.l("", false);
            mf0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            user = null;
        } else {
            chat = null;
            user = null;
        }
        ad0 ad0Var = this.f;
        if (user != null) {
            ad0Var.q(user);
        } else if (chat != null) {
            ad0Var.p(chat);
        } else {
            ad0Var.j(this.n, "#", null, null);
        }
        og0Var.k(user != null ? moc.r(user) : chat.title);
        if (this.h != null) {
            xxaVar.setTextColor(this.s);
            xxaVar.l(this.h, false);
            if (mf0Var != null) {
                mf0Var.g(user, ad0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                xxaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    xxaVar.l(wi6.M0(2131752921, null), false);
                } else {
                    xxaVar.l(wi6.M0(2131752922, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == znc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || pk7.u1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    xxaVar.setTextColor(this.w);
                    xxaVar.l(wi6.M0(2131747419, null), false);
                } else {
                    xxaVar.setTextColor(this.s);
                    xxaVar.l(wi6.d0(i, user, null, null), false);
                }
            }
            mf0Var.g(user, ad0Var);
        } else if (chat != null) {
            xxaVar.setTextColor(this.s);
            if (!bf2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    xxaVar.l(wi6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    xxaVar.l(wi6.M0(2131748311, null), false);
                } else if (bf2.t0(chat)) {
                    xxaVar.l(wi6.M0(2131748307, null), false);
                } else {
                    xxaVar.l(wi6.M0(2131748310, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    xxaVar.l(wi6.G(i3, "Subscribers", new Object[0]), false);
                } else if (bf2.t0(chat)) {
                    xxaVar.l(wi6.M0(2131752279, null), false);
                } else {
                    xxaVar.l(wi6.M0(2131752290, null), false);
                }
            }
            mf0Var.g(chat, ad0Var);
        } else {
            mf0Var.setImageDrawable(ad0Var);
        }
        mf0Var.setRoundRadius(bm.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() != 0) {
            imageView.getVisibility();
        } else {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // h0c
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            k0c k0cVar = this.a;
            if (this.x) {
                this.s = p0c.u0(p0c.s6, k0cVar);
                this.w = p0c.u0(p0c.h6, k0cVar);
            }
            xxa xxaVar = this.d;
            if (xxaVar != null) {
                int textColor = xxaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    xxaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    xxaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
