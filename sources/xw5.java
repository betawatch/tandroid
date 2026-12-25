// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xw5 extends ActionBarLayout {
    public final /* synthetic */ wg0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw5(Activity activity, wg0 wg0Var) {
        super(activity, false);
        this.C1 = wg0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, dx5
    public final h01 getBottomSheet() {
        return ((h01[]) this.C1.b)[0];
    }
}
