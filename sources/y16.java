// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y16 extends kw1 {
    public boolean Vd;
    public final /* synthetic */ boolean Wd;
    public final /* synthetic */ long Xd;
    public final /* synthetic */ z16 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y16(z16 z16Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = z16Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Jd(long j, TLRPC.Chat chat) {
        if (bm.F1(getParentActivity())) {
            esb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Yd.H0);
        }
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd || !this.Wd) {
            return;
        }
        this.Vd = true;
        xi7 messagesController = getMessagesController();
        long j = this.Xd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (we2.h(M0)) {
            e41 K = m41.b0(this).K(R.raw.contact_check, kh6.M0(2131748809, null), kh6.M0(2131748808, null), new tg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, kh6.M0(2131748809, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
