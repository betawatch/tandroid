// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vb6 extends hw1 {
    public boolean Zd;
    public final /* synthetic */ TLRPC.User ae;
    public final /* synthetic */ TLRPC.User[] be;
    public final /* synthetic */ long ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ae = user;
        this.be = userArr;
        this.ce = j;
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Zd) {
            return;
        }
        this.Zd = true;
        m41.b0(this).I(R.raw.contact_check, jh6.a0(null, null, 2131751698, rjc.r(this.ae)), am.Q2(jh6.a0(null, null, 2131751699, rjc.r(this.be[0])), -1, 0, new gu((Object) this, this.ce, (byte) 18), null)).j();
    }
}
