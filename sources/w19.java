// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
