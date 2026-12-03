// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yh9 extends cw1 {
    public boolean Qd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Rd;
    public final /* synthetic */ long Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Rd = tL_starGiftUnique;
        this.Sd = j;
        this.Qd = false;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Qd) {
            return;
        }
        this.Qd = true;
        u31 O = c41.b0(this).O(this.Rd.getDocument(), qf6.M0(2131752858, null), qf6.a0(null, null, 2131752859, vh3.r(this.currentAccount, this.Sd)));
        O.s = false;
        O.j();
        mm4 mm4Var = this.L9;
        if (mm4Var != null) {
            mm4Var.c(true);
        }
    }
}
