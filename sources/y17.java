// default package

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y17 extends n37 {
    public final t17 H;
    public final k60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final be3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final x17 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public y17(Context context, be3 be3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new x17(this);
        this.H = new t17(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = be3Var;
        this.I = new k60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new w17(this, (byte) 1);
        } else {
            this.x = new w17(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(m37 m37Var) {
        MediaRouter2.RoutingController routingController;
        if ((m37Var instanceof u17) && (routingController = ((u17) m37Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // n37
    public final l37 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            u17 u17Var = (u17) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, u17Var.f)) {
                return u17Var;
            }
        }
        return null;
    }

    @Override // n37
    public final m37 d(String str) {
        return new v17((String) this.K.get(str), null);
    }

    @Override // n37
    public final m37 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (u17 u17Var : this.w.values()) {
            if (TextUtils.equals(str2, u17Var.p())) {
                return new v17(str3, u17Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new v17(str3, null);
    }

    @Override // n37
    public final void f(s27 s27Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = x37.c == null ? 0 : x37.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        t17 t17Var = this.H;
        x17 x17Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(x17Var);
            this.r.unregisterControllerCallback(t17Var);
            return;
        }
        z37 z37Var = x37.c().u;
        boolean z = z37Var == null ? false : z37Var.d;
        if (s27Var == null) {
            s27Var = new s27(p37.c, false);
        }
        s27Var.a();
        ArrayList c = s27Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        o37 o37Var = new o37();
        o37Var.a(c);
        p37 b = o37Var.b();
        boolean b2 = s27Var.b();
        if (b == null) {
            ej6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            pf3.c();
            build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle.getBoolean("activeScan");
            ArrayList arrayList = new ArrayList();
            ArrayList c2 = b.c();
            int size = c2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = c2.get(i2);
                i2++;
                str = (String) obj;
                str.getClass();
                switch (str) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str = "android.media.route.feature.LIVE_VIDEO";
                        break;
                }
                arrayList.add(str);
            }
            build = new RouteDiscoveryPreference.Builder(arrayList, z2).build();
        }
        k60 k60Var = this.I;
        mediaRouter2.registerRouteCallback(k60Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(k60Var, x17Var);
        this.r.registerControllerCallback(k60Var, t17Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MediaRoute2Info f = ej6.f(obj);
            if (TextUtils.equals(f.getId(), str)) {
                return f;
            }
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.r.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info f = ej6.f(it.next());
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
            }
        }
        if (arrayList.equals(this.J)) {
            return;
        }
        this.J = arrayList;
        ArrayMap arrayMap = this.K;
        arrayMap.clear();
        ArrayList arrayList2 = this.J;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info f2 = ej6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            } else {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.J;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = ej6.f(obj2);
            q27 z = tta.z(f3);
            if (f3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                q27 q27Var = (q27) obj3;
                if (q27Var == null) {
                    ej6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(q27Var)) {
                        ej6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(q27Var);
                }
            }
        }
        g(new zs4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        p27 p27Var;
        u17 u17Var = (u17) this.w.get(routingController);
        if (u17Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = tta.i(selectedRoutes);
        int i2 = 0;
        q27 z = tta.z(ej6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        q27 q27Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    q27Var = new q27(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (q27Var == null) {
            p27Var = new p27(routingController.getId(), string);
            Bundle bundle2 = p27Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            p27Var = new p27(q27Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = p27Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        p27Var.c.clear();
        p27Var.a(z.b());
        ArrayList arrayList = p27Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ej6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        q27 b = p27Var.b();
        ArrayList i3 = tta.i(routingController.getSelectableRoutes());
        ArrayList i4 = tta.i(routingController.getDeselectableRoutes());
        zs4 zs4Var = (zs4) this.n;
        if (zs4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<q27> list = zs4Var.b;
        if (!list.isEmpty()) {
            for (q27 q27Var2 : list) {
                String d = q27Var2.d();
                arrayList2.add(new k37(q27Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        u17Var.o = b;
        u17Var.l(b, arrayList2);
    }

    public final void s(String str) {
        MediaRoute2Info o = o(str);
        if (o != null) {
            this.r.transferTo(o);
            return;
        }
        Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
    }
}
