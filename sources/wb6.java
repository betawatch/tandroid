// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wb6 extends kw1 {
    public boolean Vd;
    public final /* synthetic */ TLRPC.User Wd;
    public final /* synthetic */ TLRPC.User[] Xd;
    public final /* synthetic */ long Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Wd = user;
        this.Xd = userArr;
        this.Yd = j;
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        m41.b0(this).I(R.raw.contact_check, kh6.a0(null, null, 2131751697, bkc.r(this.Wd)), bm.Q2(kh6.a0(null, null, 2131751698, bkc.r(this.Xd[0])), -1, 0, new gu((Object) this, this.Yd, (byte) 18), null)).j();
    }
}
