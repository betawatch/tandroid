// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wv0 extends zv1 {
    public boolean be;
    public final /* synthetic */ TLRPC.User ce;
    public final /* synthetic */ long de;
    public final /* synthetic */ vw0 ee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv0(vw0 vw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.ee = vw0Var;
        this.ce = user;
        this.de = j;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.be) {
            return;
        }
        this.be = true;
        j41.b0(this).I(R.raw.contact_check, wi6.a0(null, null, 2131751695, moc.r(this.ce)), bm.R2(wi6.a0(null, null, 2131751696, moc.r(this.ee.V)), -1, 0, new hu(this, this.de, (byte) 3), null)).j();
    }
}
