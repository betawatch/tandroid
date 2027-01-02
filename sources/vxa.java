// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vxa extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ fya r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vxa(fya fyaVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = fyaVar;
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
