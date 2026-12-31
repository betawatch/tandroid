// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vz5 extends wu1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ wz5 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz5(wz5 wz5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = wz5Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ce(long j, iqb iqbVar) {
        if (pm.G1(getParentActivity())) {
            sqe.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, iqbVar.admin_rights != null, iqbVar.creator, this.me.K0);
        }
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        gg7 messagesController = getMessagesController();
        long j = this.le;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        if (gd2.h(O0)) {
            c41 K = j41.b0(this).K(R.raw.contact_check, rf6.M0(2131748713, null), rf6.M0(2131748712, null), new bf2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            c41 Q = j41.b0(this).Q(R.raw.contact_check, 36, rf6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
