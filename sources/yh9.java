// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yh9 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Od;
    public final /* synthetic */ long Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Od = tL_starGiftUnique;
        this.Pd = j;
        this.Nd = false;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        t31 O = b41.b0(this).O(this.Od.getDocument(), pf6.M0(2131752858, null), pf6.a0(null, null, 2131752859, uh3.r(this.currentAccount, this.Pd)));
        O.s = false;
        O.j();
        mm4 mm4Var = this.L9;
        if (mm4Var != null) {
            mm4Var.c(true);
        }
    }
}
