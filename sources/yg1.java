// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yg1 implements hm1 {
    public final /* synthetic */ ah1 a;

    public yg1(ah1 ah1Var) {
        this.a = ah1Var;
    }

    @Override // hm1
    public final void D(long j) {
        int i;
        int i2;
        dh1 dh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) dh1Var).currentAccount;
            if (qh7.s1(i2).C(bundle, dh1Var, null, null)) {
                dh1Var.presentFragment(new gw1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) dh1Var).currentAccount;
        if (j != uic.h(i).e()) {
            Bundle k = ez6.k(j, "user_id");
            dh1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.I3(0);
            dh1Var.presentFragment(profileActivity);
        }
    }

    @Override // hm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // hm1
    public final long c() {
        return 0L;
    }

    @Override // hm1
    public final boolean f() {
        return true;
    }

    @Override // hm1
    public final boolean h0(km1 km1Var, float f, float f2) {
        dh1 dh1Var = this.a.n;
        int i = dh1.R0;
        return dh1Var.M0(km1Var, 0.0f, 0.0f);
    }

    @Override // hm1
    public final void n(km1 km1Var) {
        dh1 dh1Var = this.a.n;
        k97 messageObject = km1Var.getMessageObject();
        if (messageObject.D == 22) {
            dj1 dj1Var = new dj1(a());
            dj1Var.m0 = dh1Var;
            dh1Var.presentFragment(dj1Var);
            return;
        }
        PhotoViewer.r0().T1(null, dh1Var, null);
        TLRPC.PhotoSize x = df4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, dh1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, sr5.i(x, messageObject.k.action.photo), dh1Var.D0);
        }
    }

    @Override // hm1
    public final e v() {
        return this.a.n;
    }

    @Override // hm1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        dh1 dh1Var = this.a.n;
        if (dh1Var.C0) {
            return;
        }
        Object obj = dh1Var.A0.containsKey(tL_chatInviteExported.link) ? dh1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                dh1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, dh1Var.B0);
                return;
            } else {
                gu2.u(null, 2131748657, h41.b0(dh1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = dh1Var.getMessagesController().j1(-dh1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        dh1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        wd wdVar = new wd(3, null, dh1Var.getParentActivity());
        wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                yg1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        wdVar.t(300L);
        int sendRequest = dh1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new ev0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) wdVar, (byte) 2));
        ConnectionsManager connectionsManager = dh1Var.getConnectionsManager();
        i = ((e) dh1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // hm1
    public final void I(km1 km1Var) {
    }

    @Override // hm1
    public final void W(km1 km1Var) {
    }

    @Override // hm1
    public final void h(km1 km1Var) {
    }

    @Override // hm1
    public final void j(km1 km1Var, String str) {
    }

    @Override // hm1
    public final void y(km1 km1Var, int i) {
    }

    @Override // hm1
    public final void e0(km1 km1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // hm1
    public final void l(km1 km1Var, int i, int i2) {
    }

    @Override // hm1
    public final void p(km1 km1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // hm1
    public final void x(km1 km1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
