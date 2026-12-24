// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve9 implements ko9, we {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ ve9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // ko9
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
