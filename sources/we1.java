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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class we1 {
    public static final bl6 l = new bl6("CastContext", null);
    public static final Object m = new Object();
    public static volatile we1 n;
    public final Context a;
    public final fnd b;
    public final gja c;
    public final pld d;
    public final ze1 e;
    public final pe4 f;
    public final imd g;
    public final lqd h;
    public final List i;
    public final qtd j;
    public final xmd k;

    public we1(Context context, ze1 ze1Var, List list, isd isdVar, pe4 pe4Var) {
        jod jodVar;
        hqd hqdVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ze1Var;
        this.f = pe4Var;
        this.i = list;
        this.h = new lqd(context);
        this.j = isdVar.e;
        if (TextUtils.isEmpty(ze1Var.a)) {
            this.k = null;
        } else {
            this.k = new xmd(context, ze1Var, isdVar);
        }
        HashMap hashMap = new HashMap();
        xmd xmdVar = this.k;
        if (xmdVar != null) {
            hashMap.put(xmdVar.b, xmdVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xmd xmdVar2 = (xmd) it.next();
                j7f.i(xmdVar2, "Additional SessionProvider must not be null.");
                String str = xmdVar2.b;
                j7f.g(str, "Category for SessionProvider must not be null or empty string.");
                j7f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, xmdVar2.c);
            }
        }
        ze1Var.G = new ecf(1);
        try {
            fnd a = mmd.a(context, ze1Var, isdVar, hashMap);
            this.b = a;
            try {
                vmd vmdVar = (vmd) a;
                Parcel T = vmdVar.T(vmdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    jodVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    jodVar = queryLocalInterface instanceof jod ? (jod) queryLocalInterface : new jod(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new pld(jodVar);
                try {
                    vmd vmdVar2 = (vmd) a;
                    Parcel T2 = vmdVar2.T(vmdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        hqdVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        hqdVar = queryLocalInterface2 instanceof hqd ? (hqd) queryLocalInterface2 : new hqd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    gja gjaVar = new gja(hqdVar, context);
                    this.c = gjaVar;
                    j7f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    qtd qtdVar = this.j;
                    if (qtdVar != null) {
                        qtdVar.f = gjaVar;
                        qtdVar.c.post(new ctd(qtdVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    g4e g4eVar = new g4e(context, newFixedThreadPool instanceof dsf ? (dsf) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new qsf((ScheduledExecutorService) newFixedThreadPool) : new dsf(newFixedThreadPool));
                    j7f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = g4eVar.c;
                    g4e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!g4eVar.f && connectivityManager != null && td.b(g4eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            g4eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), g4eVar.b);
                        g4eVar.f = true;
                    }
                    imd imdVar = new imd();
                    this.g = imdVar;
                    try {
                        vmd vmdVar3 = (vmd) a;
                        Parcel R = vmdVar3.R();
                        awd.d(R, imdVar);
                        vmdVar3.V(R, 3);
                        imdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ze1Var.x).isEmpty()) {
                            bl6 bl6Var = l;
                            Log.i(bl6Var.a, bl6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            lqd lqdVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            lqdVar.getClass();
                            lqd.f.b(io4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(mhf.a((String) it2.next()));
                            }
                            lqd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(lqdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (lqdVar.c) {
                                for (String str2 : linkedHashSet) {
                                    cqd cqdVar = (cqd) lqdVar.c.get(mhf.a(str2));
                                    if (cqdVar != null) {
                                        hashMap2.put(str2, cqdVar);
                                    }
                                }
                                lqdVar.c.clear();
                                lqdVar.c.putAll(hashMap2);
                            }
                            lqd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(lqdVar.c.keySet())), new Object[0]);
                            synchronized (lqdVar.d) {
                                lqdVar.d.clear();
                                lqdVar.d.addAll(linkedHashSet);
                            }
                            lqdVar.m();
                        }
                        pe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new m1e(this));
                        xtb b2 = ytb.b();
                        b2.a = new vid(pe4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 8);
                        b2.c = new xb4[]{dud.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        pe4Var.e(0, b2.a()).addOnSuccessListener(new skd(this));
                    } catch (RemoteException e) {
                        vu3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    vu3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                vu3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            vu3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static we1 c(Context context) {
        j7f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ze1 castOptions = d.getCastOptions(applicationContext);
                    pe4 pe4Var = new pe4(applicationContext, pe4.u, xo.g, b65.c);
                    try {
                        n = new we1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new isd(applicationContext, o27.d(applicationContext), castOptions, pe4Var), pe4Var);
                    } catch (on7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            q53 a = hed.a(context);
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
            vu3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final g27 a() {
        j7f.e("Must be called from the main thread.");
        try {
            vmd vmdVar = (vmd) this.b;
            Parcel T = vmdVar.T(vmdVar.R(), 1);
            Bundle bundle = (Bundle) awd.a(T, Bundle.CREATOR);
            T.recycle();
            return g27.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", fnd.class.getSimpleName());
            return null;
        }
    }

    public final gja b() {
        j7f.e("Must be called from the main thread.");
        return this.c;
    }
}
