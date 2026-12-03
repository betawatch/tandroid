// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wq2 implements tp2 {
    public final Context a;
    public final stb b;
    public final c41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public vq2 h;
    public uq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public qd q;
    public int r;
    public final bm6 g = new bm6();
    public final ArrayList j = new ArrayList();

    public wq2(Context context, stb stbVar, c41 c41Var, int i, long j) {
        this.a = context;
        this.b = stbVar;
        this.c = c41Var;
        this.d = i;
        this.e = j;
        this.f = ah7.s1(i).M0(Long.valueOf(j));
        this.o = ah7.s1(i).a4.getLong(x07.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(vh3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(qfc qfcVar) {
        if (this.m || this.n || qfcVar.f3.M0() + 10 <= qfcVar.g3.E.size()) {
            return;
        }
        d();
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.j;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TL_communities.CommunityPeerRequest communityPeerRequest = (TL_communities.CommunityPeerRequest) arrayList2.get(i);
                long n = vh3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = ah7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = vp2.b;
                    cec L = cec.L(vp2.class);
                    L.H = new up2(n, X1, z);
                    L.I = this;
                    L.j = !z2;
                    arrayList.add(L);
                }
                i++;
            }
        }
        if (this.n) {
            return;
        }
        arrayList.add(cec.p(29));
    }

    public final void d() {
        if (this.m || this.n || !oe2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        ah7 s1 = ah7.s1(this.d);
        String str = this.k;
        tq2 tq2Var = new tq2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new qc((byte) 0), new ne7(s1, tq2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ah7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                qd M = rj.M(this.a, this.b, qf6.M0(z ? 2131751940 : 2131751892, null), pl.U2(qf6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), qf6.M0(z ? 2131754479 : 2131751561, null), new xgc((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.c(-1)) == null) {
                    return;
                }
                uub.X(textView, wtb.q7, null);
                return;
            }
            uq2 uq2Var = this.i;
            if (uq2Var != null) {
                uq2Var.run();
            }
            this.i = null;
            qd qdVar = new qd(3, this.b, this.a);
            this.q = qdVar;
            qdVar.setOnCancelListener(new bt0(this, (byte) 8));
            this.q.q(500L);
            ah7 s1 = ah7.s1(this.d);
            tq2 tq2Var = new tq2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new qc((byte) 0), new sy4((Object) s1, j, (Object) tq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        vq2 vq2Var = this.h;
        if (vq2Var != null) {
            vq2Var.U();
        }
        int i2 = z ? 2131751837 : 2131751836;
        int i3 = this.d;
        SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, i2, vh3.r(i3, j)));
        uq2 uq2Var = this.i;
        if (uq2Var != null) {
            uq2Var.run();
        }
        this.i = new uq2((Object) this, j, z, (byte) 0);
        stb stbVar = this.b;
        Context context = this.a;
        t31 t31Var = new t31(stbVar, context, false);
        TLObject b2 = ah7.s1(i3).b2(j);
        hd0 hd0Var = t31Var.a;
        if (b2 != null) {
            hd0Var.setCount(1);
            hd0Var.b(0, ygc.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        hd0Var.setTranslationX(pl.M(7.0f));
        hd0Var.setScaleX(1.333f);
        hd0Var.setScaleY(1.333f);
        hd0Var.a(false);
        oa6 oa6Var = t31Var.b;
        oa6Var.setSingleLine(false);
        oa6Var.setMaxLines(2);
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setText(U2);
        if (oa6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pl.M(74 - ((3 - i) * 12));
            if (qf6.a0) {
                ((ViewGroup.MarginLayoutParams) oa6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) oa6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (qf6.a0) {
            hd0Var.setTranslationX(pl.M(32 - ((i - 1) * 12)));
        }
        s31 s31Var = new s31(stbVar, context, true, true);
        s31Var.e(qf6.M0(2131743524, null));
        s31Var.b = new wt((Object) this, j, (byte) 11);
        s31Var.c = this.i;
        t31Var.setButton(s31Var);
        this.c.b(t31Var, 5000).j();
    }
}
