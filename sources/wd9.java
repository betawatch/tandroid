// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd9 implements kn9, we {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ wd9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.m0();
    }
}
