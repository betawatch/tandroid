// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zx1 extends ku1 {
    public boolean je;
    public final /* synthetic */ w8d ke;
    public final /* synthetic */ w8d le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx1(Bundle bundle, w8d w8dVar, w8d w8dVar2, long j) {
        super(bundle);
        this.ke = w8dVar;
        this.le = w8dVar2;
        this.me = j;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        d41.b0(this).I(R.raw.contact_check, md6.a0(null, null, 2131751662, hif.r(this.ke)), pm.S2(md6.a0(null, null, 2131751663, hif.r(this.le)), -1, 0, new uu(this, this.me, (byte) 6), null)).j();
    }
}
