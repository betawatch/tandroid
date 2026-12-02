// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
