// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xe9 extends cv1 {
    public boolean Kd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Ld;
    public final /* synthetic */ long Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Ld = tL_starGiftUnique;
        this.Md = j;
        this.Kd = false;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Kd) {
            return;
        }
        this.Kd = true;
        w21 O = e31.b0(this).O(this.Ld.getDocument(), sc6.M0(2131752858, null), sc6.a0(null, null, 2131752859, fg3.r(this.currentAccount, this.Md)));
        O.s = false;
        O.j();
        pk4 pk4Var = this.K9;
        if (pk4Var != null) {
            pk4Var.c(true);
        }
    }
}
