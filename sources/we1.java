// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.chromecast.ChromecastOptionsProvider;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class we1 {
    public static final el6 l = new el6("CastContext", null);
    public static final Object m = new Object();
    public static volatile we1 n;
    public final Context a;
    public final jnd b;
    public final jja c;
    public final tld d;
    public final ze1 e;
    public final qe4 f;
    public final mmd g;
    public final pqd h;
    public final List i;
    public final utd j;
    public final bnd k;

    public we1(Context context, ze1 ze1Var, List list, msd msdVar, qe4 qe4Var) {
        nod nodVar;
        lqd lqdVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ze1Var;
        this.f = qe4Var;
        this.i = list;
        this.h = new pqd(context);
        this.j = msdVar.e;
        if (TextUtils.isEmpty(ze1Var.a)) {
            this.k = null;
        } else {
            this.k = new bnd(context, ze1Var, msdVar);
        }
        HashMap hashMap = new HashMap();
        bnd bndVar = this.k;
        if (bndVar != null) {
            hashMap.put(bndVar.b, bndVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bnd bndVar2 = (bnd) it.next();
                n7f.i(bndVar2, "Additional SessionProvider must not be null.");
                String str = bndVar2.b;
                n7f.g(str, "Category for SessionProvider must not be null or empty string.");
                n7f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, bndVar2.c);
            }
        }
        ze1Var.G = new icf(1);
        try {
            jnd a = qmd.a(context, ze1Var, msdVar, hashMap);
            this.b = a;
            try {
                zmd zmdVar = (zmd) a;
                Parcel T = zmdVar.T(zmdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    nodVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    nodVar = queryLocalInterface instanceof nod ? (nod) queryLocalInterface : new nod(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new tld(nodVar);
                try {
                    zmd zmdVar2 = (zmd) a;
                    Parcel T2 = zmdVar2.T(zmdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        lqdVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        lqdVar = queryLocalInterface2 instanceof lqd ? (lqd) queryLocalInterface2 : new lqd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    jja jjaVar = new jja(lqdVar, context);
                    this.c = jjaVar;
                    n7f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    utd utdVar = this.j;
                    if (utdVar != null) {
                        utdVar.f = jjaVar;
                        utdVar.c.post(new gtd(utdVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    k4e k4eVar = new k4e(context, newFixedThreadPool instanceof hsf ? (hsf) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new usf((ScheduledExecutorService) newFixedThreadPool) : new hsf(newFixedThreadPool));
                    n7f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = k4eVar.c;
                    k4e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!k4eVar.f && connectivityManager != null && td.b(k4eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            k4eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), k4eVar.b);
                        k4eVar.f = true;
                    }
                    mmd mmdVar = new mmd();
                    this.g = mmdVar;
                    try {
                        zmd zmdVar3 = (zmd) a;
                        Parcel R = zmdVar3.R();
                        ewd.d(R, mmdVar);
                        zmdVar3.V(R, 3);
                        mmdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ze1Var.x).isEmpty()) {
                            el6 el6Var = l;
                            Log.i(el6Var.a, el6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            pqd pqdVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            pqdVar.getClass();
                            pqd.f.b(jo4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(qhf.a((String) it2.next()));
                            }
                            pqd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(pqdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (pqdVar.c) {
                                for (String str2 : linkedHashSet) {
                                    gqd gqdVar = (gqd) pqdVar.c.get(qhf.a(str2));
                                    if (gqdVar != null) {
                                        hashMap2.put(str2, gqdVar);
                                    }
                                }
                                pqdVar.c.clear();
                                pqdVar.c.putAll(hashMap2);
                            }
                            pqd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(pqdVar.c.keySet())), new Object[0]);
                            synchronized (pqdVar.d) {
                                pqdVar.d.clear();
                                pqdVar.d.addAll(linkedHashSet);
                            }
                            pqdVar.m();
                        }
                        qe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new q1e(this));
                        dub b2 = eub.b();
                        b2.a = new zid(qe4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 8);
                        b2.c = new yb4[]{hud.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        qe4Var.e(0, b2.a()).addOnSuccessListener(new wkd(this));
                    } catch (RemoteException e) {
                        wu3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    wu3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                wu3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            wu3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static we1 c(Context context) {
        n7f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ze1 castOptions = d.getCastOptions(applicationContext);
                    qe4 qe4Var = new qe4(applicationContext, qe4.u, xo.g, e65.c);
                    try {
                        n = new we1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new msd(applicationContext, r27.d(applicationContext), castOptions, qe4Var), qe4Var);
                    } catch (rn7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            q53 a = led.a(context);
            Bundle bundle = a.a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                l.c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (ChromecastOptionsProvider) Class.forName(string).asSubclass(ChromecastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            wu3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final j27 a() {
        n7f.e("Must be called from the main thread.");
        try {
            zmd zmdVar = (zmd) this.b;
            Parcel T = zmdVar.T(zmdVar.R(), 1);
            Bundle bundle = (Bundle) ewd.a(T, Bundle.CREATOR);
            T.recycle();
            return j27.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", jnd.class.getSimpleName());
            return null;
        }
    }

    public final jja b() {
        n7f.e("Must be called from the main thread.");
        return this.c;
    }
}
