// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x1e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ e2e a;

    public x1e(e2e e2eVar) {
        this.a = e2eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        e2e e2eVar = this.a;
        synchronized (e2eVar.h) {
            if (e2eVar.d == null || e2eVar.e == null) {
                return;
            }
            e2e.j.b("the network is lost", new Object[0]);
            if (e2eVar.e.remove(network)) {
                e2eVar.d.remove(network);
            }
            e2eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        e2e e2eVar = this.a;
        synchronized (e2eVar.h) {
            if (e2eVar.d == null || e2eVar.e == null) {
                return;
            }
            e2e.j.b("all networks are unavailable.", new Object[0]);
            e2eVar.d.clear();
            e2eVar.e.clear();
            e2eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}
