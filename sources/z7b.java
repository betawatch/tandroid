// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z7b extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ j8b r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7b(j8b j8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = j8bVar;
        this.q7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.q7) {
            return;
        }
        this.r7.show();
    }
}
