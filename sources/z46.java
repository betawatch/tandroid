// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z46 extends gw1 {
    public final /* synthetic */ k56 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z46(k56 k56Var) {
        super(null);
        this.Yd = k56Var;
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
    public final ayb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override // gw1, r02
    public final TLRPC.User h() {
        return glc.h(this.currentAccount).f();
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
