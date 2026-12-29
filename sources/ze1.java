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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ze1 {
    public static final zl6 l = new zl6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ze1 n;
    public final Context a;
    public final pdg b;
    public final bka c;
    public final ccg d;
    public final cf1 e;
    public final if4 f;
    public final scg g;
    public final ugg h;
    public final List i;
    public final xjg j;
    public final hdg k;

    public ze1(Context context, cf1 cf1Var, List list, oig oigVar, if4 if4Var) {
        teg tegVar;
        qgg qggVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = cf1Var;
        this.f = if4Var;
        this.i = list;
        this.h = new ugg(context);
        this.j = oigVar.e;
        if (TextUtils.isEmpty(cf1Var.a)) {
            this.k = null;
        } else {
            this.k = new hdg(context, cf1Var, oigVar);
        }
        HashMap hashMap = new HashMap();
        hdg hdgVar = this.k;
        if (hdgVar != null) {
            hashMap.put(hdgVar.b, hdgVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hdg hdgVar2 = (hdg) it.next();
                ryh.i(hdgVar2, "Additional SessionProvider must not be null.");
                String str = hdgVar2.b;
                ryh.g(str, "Category for SessionProvider must not be null or empty string.");
                ryh.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, hdgVar2.c);
            }
        }
        cf1Var.J = new j2i(1);
        try {
            pdg a = wcg.a(context, cf1Var, oigVar, hashMap);
            this.b = a;
            try {
                fdg fdgVar = (fdg) a;
                Parcel T = fdgVar.T(fdgVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    tegVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    tegVar = queryLocalInterface instanceof teg ? (teg) queryLocalInterface : new teg(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new ccg(tegVar);
                try {
                    fdg fdgVar2 = (fdg) a;
                    Parcel T2 = fdgVar2.T(fdgVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        qggVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        qggVar = queryLocalInterface2 instanceof qgg ? (qgg) queryLocalInterface2 : new qgg(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    bka bkaVar = new bka(qggVar, context);
                    this.c = bkaVar;
                    ryh.g("PrecacheManager", "The log tag cannot be null or empty.");
                    xjg xjgVar = this.j;
                    if (xjgVar != null) {
                        xjgVar.f = bkaVar;
                        xjgVar.c.post(new ijg(xjgVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    nug nugVar = new nug(context, newFixedThreadPool instanceof hii ? (hii) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new uii((ScheduledExecutorService) newFixedThreadPool) : new hii(newFixedThreadPool));
                    ryh.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = nugVar.c;
                    nug.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!nugVar.f && connectivityManager != null && pe.b(nugVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            nugVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), nugVar.b);
                        nugVar.f = true;
                    }
                    scg scgVar = new scg();
                    this.g = scgVar;
                    try {
                        fdg fdgVar3 = (fdg) a;
                        Parcel R = fdgVar3.R();
                        jmg.d(R, scgVar);
                        fdgVar3.V(R, 3);
                        scgVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(cf1Var.x).isEmpty()) {
                            zl6 zl6Var = l;
                            Log.i(zl6Var.a, zl6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            ugg uggVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            uggVar.getClass();
                            ugg.f.b(sh4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(a9i.a((String) it2.next()));
                            }
                            ugg.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(uggVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (uggVar.c) {
                                for (String str2 : linkedHashSet) {
                                    lgg lggVar = (lgg) uggVar.c.get(a9i.a(str2));
                                    if (lggVar != null) {
                                        hashMap2.put(str2, lggVar);
                                    }
                                }
                                uggVar.c.clear();
                                uggVar.c.putAll(hashMap2);
                            }
                            ugg.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(uggVar.c.keySet())), new Object[0]);
                            synchronized (uggVar.d) {
                                uggVar.d.clear();
                                uggVar.d.addAll(linkedHashSet);
                            }
                            uggVar.m();
                        }
                        if4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new tjg(this));
                        the b2 = uhe.b();
                        b2.a = new whe(if4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 16);
                        b2.c = new tc4[]{pkg.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        if4Var.e(0, b2.a()).addOnSuccessListener(new mif(this));
                    } catch (RemoteException e) {
                        bs3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    bs3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                bs3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            bs3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ze1 c(Context context) {
        ryh.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    cf1 castOptions = d.getCastOptions(applicationContext);
                    if4 if4Var = new if4(applicationContext, if4.u, jp.g, t75.c);
                    try {
                        n = new ze1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new oig(applicationContext, x37.d(applicationContext), castOptions, if4Var), if4Var);
                    } catch (so7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            cl0 a = v4g.a(context);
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
            bs3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final p37 a() {
        ryh.e("Must be called from the main thread.");
        try {
            fdg fdgVar = (fdg) this.b;
            Parcel T = fdgVar.T(fdgVar.R(), 1);
            Bundle bundle = (Bundle) jmg.a(T, Bundle.CREATOR);
            T.recycle();
            return p37.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", pdg.class.getSimpleName());
            return null;
        }
    }

    public final bka b() {
        ryh.e("Must be called from the main thread.");
        return this.c;
    }
}
