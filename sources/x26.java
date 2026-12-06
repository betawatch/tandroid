// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x26 extends gw1 {
    public final /* synthetic */ i36 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x26(i36 i36Var) {
        super(null);
        this.Vd = i36Var;
    }

    @Override // gw1
    public final boolean X7() {
        return false;
    }

    @Override // gw1, q02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, hv5
    public final Activity getParentActivity() {
        return ul.X(this.Vd.getContext());
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        return this.Vd.q1;
    }

    @Override // gw1, q02
    public final TLRPC.User i() {
        return uic.h(this.currentAccount).f();
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
