// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w19 implements kb9, ed {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ w19(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.f0();
    }
}
