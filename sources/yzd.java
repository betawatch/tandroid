// default package

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yzd {
    public static final ji6 j = new ji6("ConnectivityMonitor", null);
    public final vnf a;
    public final ConnectivityManager c;
    public boolean f;
    public final Context g;
    public final Object h = new Object();
    public final Set i = DesugarCollections.synchronizedSet(new HashSet());
    public final Map d = DesugarCollections.synchronizedMap(new HashMap());
    public final List e = DesugarCollections.synchronizedList(new ArrayList());
    public final rzd b = new rzd(this);

    public yzd(Context context, vnf vnfVar) {
        this.a = vnfVar;
        this.g = context;
        this.c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public final void a(Network network, LinkProperties linkProperties) {
        synchronized (this.h) {
            if (this.d == null || this.e == null) {
                return;
            }
            j.b("a new network is available", new Object[0]);
            if (this.d.containsKey(network)) {
                this.e.remove(network);
            }
            this.d.put(network, linkProperties);
            this.e.add(network);
            b();
        }
    }

    public final void b() {
        if (this.a == null) {
            return;
        }
        synchronized (this.i) {
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                if (!this.a.a.isShutdown()) {
                    this.a.execute(new aod((Object) this, (byte) 2));
                }
            }
        }
    }
}
