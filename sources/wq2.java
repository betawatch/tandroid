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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wq2 implements tp2 {
    public final Context a;
    public final hvb b;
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
    public final lm6 g = new lm6();
    public final ArrayList j = new ArrayList();

    public wq2(Context context, hvb hvbVar, c41 c41Var, int i, long j) {
        this.a = context;
        this.b = hvbVar;
        this.c = c41Var;
        this.d = i;
        this.e = j;
        this.f = kh7.s1(i).M0(Long.valueOf(j));
        this.o = kh7.s1(i).a4.getLong(wx6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(uh3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(fhc fhcVar) {
        if (this.m || this.n || fhcVar.f3.M0() + 10 <= fhcVar.g3.E.size()) {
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
                long n = uh3.n(communityPeerRequest.peer);
                if (!this.g.d(n)) {
                    TLRPC.User X1 = kh7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                    boolean z = !communityPeerRequest.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = vp2.b;
                    rfc L = rfc.L(vp2.class);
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
        arrayList.add(rfc.p(29));
    }

    public final void d() {
        if (this.m || this.n || !ne2.y(27, this.f)) {
            return;
        }
        byte b = 1;
        this.m = true;
        kh7 s1 = kh7.s1(this.d);
        String str = this.k;
        tq2 tq2Var = new tq2(this, b);
        TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
        tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
        tL_communities_getPeerLinkRequests.offset = str;
        tL_communities_getPeerLinkRequests.limit = 100;
        s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new qc((byte) 0), new xe7(s1, tq2Var, b));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        kh7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                qd M = rj.M(this.a, this.b, ag6.M0(z ? 2131751940 : 2131751892, null), pl.U2(ag6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), ag6.M0(z ? 2131754479 : 2131751561, null), new mic((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.c(-1)) == null) {
                    return;
                }
                jwb.X(textView, lvb.q7, null);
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
            kh7 s1 = kh7.s1(this.d);
            tq2 tq2Var = new tq2(this, b);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new qc(b), new az4((Object) s1, j, (Object) tq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        vq2 vq2Var = this.h;
        if (vq2Var != null) {
            vq2Var.S();
        }
        int i2 = z ? 2131751837 : 2131751836;
        int i3 = this.d;
        SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, i2, uh3.r(i3, j)));
        uq2 uq2Var = this.i;
        if (uq2Var != null) {
            uq2Var.run();
        }
        this.i = new uq2((Object) this, j, z, (byte) 0);
        hvb hvbVar = this.b;
        Context context = this.a;
        t31 t31Var = new t31(hvbVar, context, false);
        TLObject b2 = kh7.s1(i3).b2(j);
        hd0 hd0Var = t31Var.a;
        if (b2 != null) {
            hd0Var.setCount(1);
            hd0Var.b(0, nic.t0, b2);
            i = 1;
        } else {
            i = 0;
        }
        hd0Var.setTranslationX(pl.M(7.0f));
        hd0Var.setScaleX(1.333f);
        hd0Var.setScaleY(1.333f);
        hd0Var.a(false);
        ya6 ya6Var = t31Var.b;
        ya6Var.setSingleLine(false);
        ya6Var.setMaxLines(2);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setText(U2);
        if (ya6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pl.M(74 - ((3 - i) * 12));
            if (ag6.a0) {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ag6.a0) {
            hd0Var.setTranslationX(pl.M(32 - ((i - 1) * 12)));
        }
        s31 s31Var = new s31(hvbVar, context, true, true);
        s31Var.e(ag6.M0(2131743481, null));
        s31Var.b = new wt((Object) this, j, (byte) 11);
        s31Var.c = this.i;
        t31Var.setButton(s31Var);
        this.c.b(t31Var, 5000).j();
    }
}
