// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wj3 extends cm3 {
    public final /* synthetic */ ql3 c0;
    public final /* synthetic */ rl3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(rl3 rl3Var, rl3 rl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ql3 ql3Var) {
        super(rl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = rl3Var;
        this.c0 = ql3Var;
    }

    @Override // cm3
    public final void K() {
        this.d0.presentFragment(new os());
    }

    @Override // cm3
    public final void L() {
        rl3 rl3Var = this.d0;
        pd pdVar = new pd(3, null, rl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = rl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = ny6.j(0, "step");
            Boolean bool = rl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            hj1 hj1Var = new hj1(j);
            hj1Var.v0 = new p((Object) rl3Var, (Object) hj1Var, (Object) pdVar, (byte) 8);
            rl3Var.presentFragment(hj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = rl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{rl3Var.getUserConfig().e()} : new long[]{rl3Var.getUserConfig().e(), rl3Var.I});
            Boolean bool3 = rl3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            sg5 sg5Var = new sg5(bundle);
            sg5Var.Z = new ok3(rl3Var, pdVar);
            rl3Var.presentFragment(sg5Var);
        }
    }

    @Override // cm3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        zg7.s1(i).F3(null, user, null, 0, null, false, false);
    }

    @Override // cm3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // cm3, sc9
    public final void f() {
        b();
        int i = ql3.M;
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        rl3 rl3Var = this.d0;
        if (rl3Var.T0 == 15) {
            rl3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // cm3, ih3
    public final void o(mh3 mh3Var) {
        int i;
        if (mh3Var.getMessage() != null) {
            rl3 rl3Var = this.d0;
            q4c q4cVar = rl3Var.getMessagesController().h4;
            long j = -mh3Var.getDialogId();
            i = ((e) rl3Var).currentAccount;
            TLRPC.TL_forumTopic f = q4cVar.f(j, t87.b2(i, mh3Var.getMessage().k, true, false));
            if (f != null) {
                if (rl3Var.n2) {
                    rl3Var.k3(mh3Var.getDialogId(), f.id, false, null);
                } else {
                    kr4.n(rl3Var, -mh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // cm3, ih3
    public final void v(mh3 mh3Var) {
        ql3 ql3Var = this.c0;
        ql3Var.a.getClass();
        this.d0.D4(mh3Var, RecyclerView.S(mh3Var), 0.0f, ql3Var.d);
    }
}
