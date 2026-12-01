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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zfc extends FrameLayout implements xsb {
    public final atb a;
    public final ne0 b;
    public final pf0 c;
    public final era d;
    public final ImageView e;
    public final bc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public zfc(Context context, atb atbVar) {
        super(context);
        this.r = dgc.t0;
        this.x = true;
        this.a = atbVar;
        this.s = etb.v0(etb.y6, atbVar);
        this.w = etb.v0(etb.n6, atbVar);
        this.f = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z = ue6.a0;
        addView(ne0Var, vxe.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        pf0 pf0Var = new pf0(context, (byte) 5);
        this.c = pf0Var;
        or7.i(pf0Var);
        cub.W(pf0Var, etb.G6, atbVar);
        pf0Var.setTextSize(17);
        pf0Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z2 = ue6.a0;
        addView(pf0Var, vxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        era eraVar = new era(context);
        this.d = eraVar;
        eraVar.setTextSize(14);
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z3 = ue6.a0;
        addView(eraVar, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, atbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = ue6.a0;
        addView(imageView, vxe.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        ne0 ne0Var = this.b;
        era eraVar = this.d;
        pf0 pf0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            pf0Var.k("");
            eraVar.l("", false);
            ne0Var.setImageDrawable(null);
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
        bc0 bc0Var = this.f;
        if (user != null) {
            bc0Var.q(user);
        } else if (chat != null) {
            bc0Var.p(chat);
        } else {
            bc0Var.j(this.n, "#", null, null);
        }
        pf0Var.k(user != null ? rgc.r(user) : chat.title);
        if (this.h != null) {
            eraVar.setTextColor(this.s);
            eraVar.l(this.h, false);
            if (ne0Var != null) {
                ne0Var.g(user, bc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                eraVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    eraVar.l(ue6.M0(2131752919, null), false);
                } else {
                    eraVar.l(ue6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == dgc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || fg7.s1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    eraVar.setTextColor(this.w);
                    eraVar.l(ue6.M0(2131747543, null), false);
                } else {
                    eraVar.setTextColor(this.s);
                    eraVar.l(ue6.d0(i, user, null, null), false);
                }
            }
            ne0Var.g(user, bc0Var);
        } else if (chat != null) {
            eraVar.setTextColor(this.s);
            if (!ae2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    eraVar.l(ue6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    eraVar.l(ue6.M0(2131748388, null), false);
                } else if (ae2.t0(chat)) {
                    eraVar.l(ue6.M0(2131748384, null), false);
                } else {
                    eraVar.l(ue6.M0(2131748387, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    eraVar.l(ue6.G(i3, "Subscribers", new Object[0]), false);
                } else if (ae2.t0(chat)) {
                    eraVar.l(ue6.M0(2131752280, null), false);
                } else {
                    eraVar.l(ue6.M0(2131752291, null), false);
                }
            }
            ne0Var.g(chat, bc0Var);
        } else {
            ne0Var.setImageDrawable(bc0Var);
        }
        ne0Var.setRoundRadius(gl.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // xsb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            atb atbVar = this.a;
            if (this.x) {
                this.s = etb.v0(etb.y6, atbVar);
                this.w = etb.v0(etb.n6, atbVar);
            }
            era eraVar = this.d;
            if (eraVar != null) {
                int textColor = eraVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    eraVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    eraVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
