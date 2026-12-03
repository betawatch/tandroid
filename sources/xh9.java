// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xh9 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Od;
    public final /* synthetic */ long Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
        t31 O = b41.b0(this).O(this.Od.getDocument(), of6.M0(2131752858, null), of6.a0(null, null, 2131752859, uh3.r(this.currentAccount, this.Pd)));
        O.s = false;
        O.j();
        lm4 lm4Var = this.L9;
        if (lm4Var != null) {
            lm4Var.c(true);
        }
    }
}
