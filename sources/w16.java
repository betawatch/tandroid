// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w16 extends hw1 {
    public boolean Zd;
    public final /* synthetic */ boolean ae;
    public final /* synthetic */ long be;
    public final /* synthetic */ x16 ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w16(x16 x16Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.ce = x16Var;
        this.ae = z;
        this.be = j;
        this.Zd = false;
    }

    public final void Kd(long j, TLRPC.Chat chat) {
        if (am.F1(getParentActivity())) {
            asb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.ce.H0);
        }
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Zd || !this.ae) {
            return;
        }
        this.Zd = true;
        li7 messagesController = getMessagesController();
        long j = this.be;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ve2.h(M0)) {
            e41 K = m41.b0(this).K(R.raw.contact_check, jh6.M0(2131748801, null), jh6.M0(2131748800, null), new sg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, jh6.M0(2131748801, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
