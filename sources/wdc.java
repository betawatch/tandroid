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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wdc extends FrameLayout implements tqb {
    public final wqb a;
    public final df0 b;
    public final fg0 c;
    public final yoa d;
    public final ImageView e;
    public final rc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public wdc(Context context, wqb wqbVar) {
        super(context);
        this.r = aec.t0;
        this.x = true;
        this.a = wqbVar;
        this.s = brb.v0(brb.y6, wqbVar);
        this.w = brb.v0(brb.n6, wqbVar);
        this.f = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z = nd6.a0;
        addView(df0Var, dve.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 5);
        this.c = fg0Var;
        op7.i(fg0Var);
        asb.W(fg0Var, brb.G6, wqbVar);
        fg0Var.setTextSize(17);
        fg0Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z2 = nd6.a0;
        addView(fg0Var, dve.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z3 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = nd6.a0;
        addView(imageView, dve.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        df0 df0Var = this.b;
        yoa yoaVar = this.d;
        fg0 fg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            fg0Var.k("");
            yoaVar.l("", false);
            df0Var.setImageDrawable(null);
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
        rc0 rc0Var = this.f;
        if (user != null) {
            rc0Var.q(user);
        } else if (chat != null) {
            rc0Var.p(chat);
        } else {
            rc0Var.j(this.n, "#", null, null);
        }
        fg0Var.k(user != null ? nec.r(user) : chat.title);
        if (this.h != null) {
            yoaVar.setTextColor(this.s);
            yoaVar.l(this.h, false);
            if (df0Var != null) {
                df0Var.g(user, rc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                yoaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    yoaVar.l(nd6.M0(2131752895, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131752896, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == aec.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ye7.t1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    yoaVar.setTextColor(this.w);
                    yoaVar.l(nd6.M0(2131747521, null), false);
                } else {
                    yoaVar.setTextColor(this.s);
                    yoaVar.l(nd6.d0(i, user, null, null), false);
                }
            }
            df0Var.g(user, rc0Var);
        } else if (chat != null) {
            yoaVar.setTextColor(this.s);
            if (!de2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    yoaVar.l(nd6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    yoaVar.l(nd6.M0(2131748364, null), false);
                } else if (de2.t0(chat)) {
                    yoaVar.l(nd6.M0(2131748360, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131748363, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    yoaVar.l(nd6.G(i3, "Subscribers", new Object[0]), false);
                } else if (de2.t0(chat)) {
                    yoaVar.l(nd6.M0(2131752256, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131752267, null), false);
                }
            }
            df0Var.g(chat, rc0Var);
        } else {
            df0Var.setImageDrawable(rc0Var);
        }
        df0Var.setRoundRadius(hm.L((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // tqb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            wqb wqbVar = this.a;
            if (this.x) {
                this.s = brb.v0(brb.y6, wqbVar);
                this.w = brb.v0(brb.n6, wqbVar);
            }
            yoa yoaVar = this.d;
            if (yoaVar != null) {
                int textColor = yoaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    yoaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    yoaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
