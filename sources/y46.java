// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y46 extends gw1 {
    public final /* synthetic */ j56 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y46(j56 j56Var) {
        super(null);
        this.Yd = j56Var;
    }

    @Override // gw1
    public final boolean U7() {
        return false;
    }

    @Override // gw1, r02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return bm.X(this.Yd.getContext());
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final yxb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override // gw1, r02
    public final TLRPC.User h() {
        return dlc.h(this.currentAccount).f();
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
