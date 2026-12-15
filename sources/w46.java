// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w46 extends gw1 {
    public final /* synthetic */ h56 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w46(h56 h56Var) {
        super(null);
        this.Yd = h56Var;
    }

    @Override // gw1
    public final boolean U7() {
        return false;
    }

    @Override // gw1, r02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, fx5
    public final Activity getParentActivity() {
        return bm.X(this.Yd.getContext());
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final rxb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override // gw1, r02
    public final TLRPC.User h() {
        return wkc.h(this.currentAccount).f();
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
