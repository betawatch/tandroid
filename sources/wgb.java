// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_sendPaidReaction;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wgb {
    public final rgb a;
    public final fi7 b;
    public final yx1 c;
    public final w51 d;
    public final q51 e;
    public final xgb f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public afb o;
    public final ugb p;
    public final /* synthetic */ ygb q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public wgb(ygb ygbVar, rgb rgbVar, fi7 fi7Var, yx1 yx1Var, boolean z) {
        this.q = ygbVar;
        boolean z2 = false;
        z2 = false;
        ugb ugbVar = new ugb(this, z2 ? (byte) 1 : (byte) 0);
        this.p = ugbVar;
        this.a = rgbVar;
        this.b = fi7Var;
        this.c = yx1Var;
        Context q = ygb.q(yx1Var);
        q51 q51Var = new q51(q, yx1Var.Ma);
        this.e = q51Var;
        q51Var.a.f(R.raw.stars_topup, 32, 32, null);
        q51Var.b.setText(d());
        u51 u51Var = new u51(yx1Var.Ma, q, true, false);
        u51Var.e(xo6.M0(2131744473, null));
        u51Var.b = new ugb(this, (byte) 1);
        xgb xgbVar = new xgb(q, yx1Var.Ma);
        this.f = xgbVar;
        xgbVar.b = 5000L;
        int i = l8c.pj;
        wx1 wx1Var = yx1Var.Ma;
        vga vgaVar = new vga((byte) 20);
        vga vgaVar2 = new vga((byte) 21);
        int P = n9c.P(i, -1, 0, 0.0f, wx1Var);
        vgaVar2.d(P, xgbVar);
        h9c w = n9c.w(101, xgbVar);
        w.c(i, -1, 0, 0.0f, wx1Var);
        w.n = vgaVar;
        w.o = vgaVar2;
        w.m = false;
        w.g = P;
        u51Var.addView(xgbVar, mgf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        q51Var.setButton(u51Var);
        w51 b = d61.b0(yx1Var).b(q51Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = ugbVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (fi7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= fi7Var.k.reactions.results.size()) {
                    break;
                }
                if (fi7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = fi7Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        ygb ygbVar = this.q;
        int i = ygbVar.a;
        cn.r(this.p);
        this.j = true;
        this.d.b();
        afb afbVar = this.o;
        if (afbVar != null) {
            afbVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        fi7 fi7Var = this.b;
        fi7Var.f(i2, c, z);
        ygbVar.g -= this.h;
        j38.f(i).k(j38.E3, new Object[0]);
        j38.f(i).k(j38.q1, Long.valueOf(fi7.E0(fi7Var.k)), Integer.valueOf(fi7Var.i1()), fi7Var.k.reactions);
        if (ygbVar.B == this) {
            ygbVar.B = null;
        }
    }

    public final void b() {
        fi7 fi7Var;
        String str;
        int i = j38.E3;
        cn.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            ygb ygbVar = this.q;
            ygbVar.g -= this.h;
            j38.f(ygbVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            ygb v = ygb.v(this.q.a, false);
            pq7 v1 = pq7.v1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                TLMethod_messages_sendPaidReaction tLMethod_messages_sendPaidReaction = new TLMethod_messages_sendPaidReaction();
                tLMethod_messages_sendPaidReaction.peer = v1.m1(this.a.a);
                tLMethod_messages_sendPaidReaction.msg_id = this.a.b;
                tLMethod_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                tLMethod_messages_sendPaidReaction.count = (int) this.h;
                long c = c();
                if (c == 0 || c == hwc.h(this.q.a).e()) {
                    tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_sendPaidReaction.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = v1.m1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tLMethod_messages_sendPaidReaction, new im7(this, v1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                ygb ygbVar2 = this.q;
                ygbVar2.g = 0L;
                j38.f(ygbVar2.a).k(i, new Object[0]);
                j38.f(this.q.a).k(j38.q1, Long.valueOf(fi7.E0(this.b.k)), Integer.valueOf(this.b.i1()), this.b.k.reactions);
                long j2 = this.a.a;
                yx1 yx1Var = this.c;
                if (j2 >= 0) {
                    str = uwc.l(yx1Var.getMessagesController().a2(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-this.a.a));
                    str = N0 == null ? "" : N0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.O1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new sib(parentActivity, this.c.getResourceProvider(), j, 5, str2, new vgb(this, j, b), 0L).show();
            }
        }
        this.d.b();
        afb afbVar = this.o;
        if (afbVar != null && (fi7Var = this.b) != null && fi7Var.i1() == afbVar.c) {
            this.o.c();
        }
        ygb ygbVar3 = this.q;
        if (ygbVar3.B == this) {
            ygbVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? xo6.M0(2131744479, null) : (c() == 0 || c() == hwc.h(this.q.a).e()) ? xo6.M0(2131744475, null) : xo6.a0(null, null, 2131744474, km3.s(c()));
    }
}
