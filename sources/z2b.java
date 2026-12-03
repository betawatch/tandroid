// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z2b {
    public final u2b a;
    public final s87 b;
    public final bw1 c;
    public final t31 d;
    public final n31 e;
    public final a3b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public d1b o;
    public final x2b p;
    public final /* synthetic */ b3b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public z2b(b3b b3bVar, u2b u2bVar, s87 s87Var, bw1 bw1Var, boolean z) {
        this.q = b3bVar;
        boolean z2 = false;
        z2 = false;
        x2b x2bVar = new x2b(this, z2 ? (byte) 1 : (byte) 0);
        this.p = x2bVar;
        this.a = u2bVar;
        this.b = s87Var;
        this.c = bw1Var;
        Context q = b3b.q(bw1Var);
        n31 n31Var = new n31(q, bw1Var.Da);
        this.e = n31Var;
        n31Var.a.f(R.raw.stars_topup, 32, 32, null);
        n31Var.b.setText(d());
        r31 r31Var = new r31(bw1Var.Da, q, true, false);
        r31Var.e(of6.M0(2131744666, null));
        r31Var.b = new x2b(this, (byte) 1);
        a3b a3bVar = new a3b(q, bw1Var.Da);
        this.f = a3bVar;
        a3bVar.b = 5000L;
        int i = wtb.xj;
        zv1 zv1Var = bw1Var.Da;
        bqa bqaVar = new bqa((byte) 8);
        bqa bqaVar2 = new bqa((byte) 9);
        int P = uub.P(i, -1, 0, 0.0f, zv1Var);
        bqaVar2.a(P, a3bVar);
        oub w = uub.w(101, a3bVar);
        w.c(i, -1, 0, 0.0f, zv1Var);
        w.n = bqaVar;
        w.o = bqaVar2;
        w.m = false;
        w.g = P;
        r31Var.addView(a3bVar, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        r31Var.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
        n31Var.setButton(r31Var);
        t31 b = b41.b0(bw1Var).b(n31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = x2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (s87Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= s87Var.k.reactions.results.size()) {
                    break;
                }
                if (s87Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = s87Var.k.reactions.results.get(i2).chosen;
                    break;
                }
                i2++;
            }
        }
        this.g = z2;
    }

    public final void a() {
        b3b b3bVar = this.q;
        int i = b3bVar.a;
        ol.r(this.p);
        this.j = true;
        this.d.b();
        d1b d1bVar = this.o;
        if (d1bVar != null) {
            d1bVar.c();
        }
        int i2 = (int) (-this.h);
        boolean z = this.g;
        long c = c();
        s87 s87Var = this.b;
        s87Var.f(i2, c, z);
        b3bVar.g -= this.h;
        ds7.f(i).k(ds7.z3, new Object[0]);
        ds7.f(i).k(ds7.o1, Long.valueOf(s87.B0(s87Var.k)), Integer.valueOf(s87Var.e1()), s87Var.k.reactions);
        if (b3bVar.B == this) {
            b3bVar.B = null;
        }
    }

    public final void b() {
        s87 s87Var;
        String str;
        int i = ds7.z3;
        ol.r(this.p);
        byte b = 0;
        if (!this.l) {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            b3b b3bVar = this.q;
            b3bVar.g -= this.h;
            ds7.f(b3bVar.a).k(i, new Object[0]);
        } else if (!this.i && !this.j) {
            b3b v = b3b.v(this.q.a, false);
            yg7 s1 = yg7.s1(this.q.a);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
            long j = this.h;
            if (!v.e || v.n(null, false, false).amount >= j) {
                this.i = true;
                TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                tL_messages_sendPaidReaction.msg_id = this.a.b;
                tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                tL_messages_sendPaidReaction.count = (int) this.h;
                tL_messages_sendPaidReaction.flags |= 1;
                long c = c();
                if (c == 0 || c == xgc.h(this.q.a).e()) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (c == 2666000) {
                    tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = s1.j1(c);
                }
                this.q.L();
                connectionsManager.sendRequest(tL_messages_sendPaidReaction, new rc7(this, s1, j));
            } else {
                this.j = true;
                this.b.f((int) (-this.h), c(), this.g);
                b3b b3bVar2 = this.q;
                b3bVar2.g = 0L;
                ds7.f(b3bVar2.a).k(i, new Object[0]);
                ds7.f(this.q.a).k(ds7.o1, Long.valueOf(s87.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                long j2 = this.a.a;
                bw1 bw1Var = this.c;
                if (j2 >= 0) {
                    str = lhc.l(bw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                } else {
                    TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                    str = M0 == null ? "" : M0.title;
                }
                String str2 = str;
                Context parentActivity = this.c.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                new u4b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new y2b(this, j, b), 0L).show();
            }
        }
        this.d.b();
        d1b d1bVar = this.o;
        if (d1bVar != null && (s87Var = this.b) != null && s87Var.e1() == d1bVar.c) {
            this.o.c();
        }
        b3b b3bVar3 = this.q;
        if (b3bVar3.B == this) {
            b3bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        return l != null ? l.longValue() : this.q.x(this.b);
    }

    public final String d() {
        return c() == 2666000 ? of6.M0(2131744672, null) : (c() == 0 || c() == xgc.h(this.q.a).e()) ? of6.M0(2131744668, null) : of6.a0(null, null, 2131744667, uh3.s(c()));
    }
}
