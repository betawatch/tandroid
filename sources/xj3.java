// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xj3 extends dm3 {
    public final /* synthetic */ rl3 c0;
    public final /* synthetic */ sl3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj3(sl3 sl3Var, sl3 sl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, rl3 rl3Var) {
        super(sl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = sl3Var;
        this.c0 = rl3Var;
    }

    @Override // dm3
    public final void K() {
        this.d0.presentFragment(new ps());
    }

    @Override // dm3
    public final void L() {
        sl3 sl3Var = this.d0;
        qd qdVar = new qd(3, null, sl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = sl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = x07.j(0, "step");
            Boolean bool = sl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ij1 ij1Var = new ij1(j);
            ij1Var.v0 = new p((Object) sl3Var, (Object) ij1Var, (Object) qdVar, (byte) 8);
            sl3Var.presentFragment(ij1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = sl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{sl3Var.getUserConfig().e()} : new long[]{sl3Var.getUserConfig().e(), sl3Var.I});
            Boolean bool3 = sl3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            tg5 tg5Var = new tg5(bundle);
            tg5Var.Z = new pk3(sl3Var, qdVar);
            sl3Var.presentFragment(tg5Var);
        }
    }

    @Override // dm3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ah7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // dm3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // dm3, sc9
    public final void f() {
        b();
        int i = rl3.M;
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        sl3 sl3Var = this.d0;
        if (sl3Var.T0 == 15) {
            sl3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // dm3, jh3
    public final void o(nh3 nh3Var) {
        int i;
        if (nh3Var.getMessage() != null) {
            sl3 sl3Var = this.d0;
            q4c q4cVar = sl3Var.getMessagesController().j4;
            long j = -nh3Var.getDialogId();
            i = ((e) sl3Var).currentAccount;
            TLRPC.TL_forumTopic f = q4cVar.f(j, u87.c2(i, nh3Var.getMessage().k, true, false));
            if (f != null) {
                if (sl3Var.n2) {
                    sl3Var.k3(nh3Var.getDialogId(), f.id, false, null);
                } else {
                    lr4.n(sl3Var, -nh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // dm3, jh3
    public final void v(nh3 nh3Var) {
        rl3 rl3Var = this.c0;
        rl3Var.a.getClass();
        this.d0.D4(nh3Var, RecyclerView.S(nh3Var), 0.0f, rl3Var.d);
    }
}
