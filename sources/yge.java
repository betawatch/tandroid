// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yge extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ fhe a;

    public yge(fhe fheVar) {
        this.a = fheVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        fhe fheVar = this.a;
        synchronized (fheVar.h) {
            if (fheVar.d == null || fheVar.e == null) {
                return;
            }
            fhe.j.b("the network is lost", new Object[0]);
            if (fheVar.e.remove(network)) {
                fheVar.d.remove(network);
            }
            fheVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        fhe fheVar = this.a;
        synchronized (fheVar.h) {
            if (fheVar.d == null || fheVar.e == null) {
                return;
            }
            fhe.j.b("all networks are unavailable.", new Object[0]);
            fheVar.d.clear();
            fheVar.e.clear();
            fheVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}
