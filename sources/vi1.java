// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vi1 implements co1 {
    public final /* synthetic */ xi1 a;

    public vi1(xi1 xi1Var) {
        this.a = xi1Var;
    }

    @Override // co1
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        aj1 aj1Var = this.a.n;
        if (aj1Var.F0) {
            return;
        }
        Object obj = aj1Var.D0.containsKey(tL_chatInviteExported.link) ? aj1Var.D0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                aj1Var.m1((TLRPC.TL_messages_exportedChatInvite) obj, aj1Var.E0);
                return;
            } else {
                ax2.v(null, 2131748549, d61.b0(aj1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLMethod_messages_getExportedChatInvite tLMethod_messages_getExportedChatInvite = new TLMethod_messages_getExportedChatInvite();
        tLMethod_messages_getExportedChatInvite.peer = aj1Var.getMessagesController().m1(-aj1Var.f.id);
        tLMethod_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        aj1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        ef efVar = new ef(3, null, aj1Var.getParentActivity());
        efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ui1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                vi1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        efVar.r(300L);
        int sendRequest = aj1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvite, new ww0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) efVar, (byte) 2));
        ConnectionsManager connectionsManager = aj1Var.getConnectionsManager();
        i = ((e) aj1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // co1
    public final boolean Y0(fo1 fo1Var, float f, float f2) {
        aj1 aj1Var = this.a.n;
        int i = aj1.U0;
        return aj1Var.U0(fo1Var, 0.0f, 0.0f);
    }

    @Override // co1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // co1
    public final long c() {
        return 0L;
    }

    @Override // co1
    public final boolean f() {
        return true;
    }

    @Override // co1
    public final void q0(long j) {
        int i;
        int i2;
        aj1 aj1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) aj1Var).currentAccount;
            if (pq7.v1(i2).C(bundle, aj1Var, null, null)) {
                aj1Var.presentFragment(new yx1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) aj1Var).currentAccount;
        if (j != hwc.h(i).e()) {
            Bundle i3 = yz6.i(j, "user_id");
            aj1Var.R0(i3, j);
            ProfileActivity profileActivity = new ProfileActivity(i3, null);
            profileActivity.V3(0);
            aj1Var.presentFragment(profileActivity);
        }
    }

    @Override // co1
    public final void r(fo1 fo1Var) {
        aj1 aj1Var = this.a.n;
        fi7 messageObject = fo1Var.getMessageObject();
        if (messageObject.D == 22) {
            al1 al1Var = new al1(a());
            al1Var.p0 = aj1Var;
            aj1Var.presentFragment(al1Var);
            return;
        }
        PhotoViewer.r0().U1(null, aj1Var, null);
        TLRPC.PhotoSize y = ok4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.r0().m1(messageObject, null, 0L, 0L, 0L, aj1Var.G0);
        } else {
            PhotoViewer.r0().l1(y.location, xz5.i(y, messageObject.k.action.photo), aj1Var.G0);
        }
    }

    @Override // co1
    public final e x() {
        return this.a.n;
    }

    @Override // co1
    public final void z0(fo1 fo1Var) {
        aj1 aj1Var = this.a.n;
        if (aj1Var.w != null) {
            ViewParent parent = fo1Var.getParent();
            ew ewVar = aj1Var.w;
            if (parent == ewVar) {
                ewVar.getClass();
                int U = RecyclerView.U(fo1Var);
                if (U != -1) {
                    aj1Var.I.g(U);
                }
            }
        }
    }

    @Override // co1
    public final void B0(fo1 fo1Var) {
    }

    @Override // co1
    public final void l(fo1 fo1Var) {
    }

    @Override // co1
    public final void u0(fo1 fo1Var) {
    }

    @Override // co1
    public final void L(fo1 fo1Var, int i) {
    }

    @Override // co1
    public final void n(fo1 fo1Var, String str) {
    }

    @Override // co1
    public final void D0(zd2 zd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // co1
    public final void N0(fo1 fo1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // co1
    public final void p(fo1 fo1Var, int i, int i2) {
    }

    @Override // co1
    public final void K(fo1 fo1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
