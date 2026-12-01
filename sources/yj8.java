// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class yj8 extends fz6 implements tz6 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final q25 r;
    public final MediaRouter s;
    public final sz6 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        J = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        K = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public yj8(Context context, q25 q25Var) {
        super(context, new mi4((Object) new ComponentName("android", yj8.class.getName()), (byte) 17));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = q25Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new sz6(this);
        this.x = vz6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static xj8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof xj8) {
            return (xj8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        sz6 sz6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(sz6Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, sz6Var, (this.F ? 1 : 0) | 2);
    }

    public final void B() {
        A();
        MediaRouter mediaRouter = this.s;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z |= n((MediaRouter.RouteInfo) obj);
        }
        if (z) {
            y();
        }
    }

    public void C(xj8 xj8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = xj8Var.b;
        nz6 nz6Var = xj8Var.a;
        userRouteInfo.setName(nz6Var.d);
        userRouteInfo.setPlaybackType(nz6Var.l);
        userRouteInfo.setPlaybackStream(nz6Var.m);
        userRouteInfo.setVolume(nz6Var.p);
        userRouteInfo.setVolumeMax(nz6Var.q);
        userRouteInfo.setVolumeHandling((!nz6Var.e() || pz6.g()) ? nz6Var.o : 0);
        userRouteInfo.setDescription(nz6Var.e);
    }

    @Override // tz6
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        xj8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // tz6
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        xj8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // fz6
    public final ez6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new vj8(((wj8) this.H.get(p)).a);
        }
        return null;
    }

    @Override // fz6
    public final void f(ky6 ky6Var) {
        boolean z;
        int i = 0;
        if (ky6Var != null) {
            ky6Var.a();
            ArrayList c = ky6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = ky6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.E == i && this.F == z) {
            return;
        }
        this.E = i;
        this.F = z;
        B();
    }

    public final boolean n(MediaRouter.RouteInfo routeInfo) {
        String format;
        String str;
        if (s(routeInfo) != null || o(routeInfo) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo r = r();
        Context context = this.a;
        if (r == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        if (p(format) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str = format + "_" + i;
                if (p(str) < 0) {
                    break;
                }
                i++;
            }
            format = str;
        }
        wj8 wj8Var = new wj8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        hy6 hy6Var = new hy6(format, name2 != null ? name2.toString() : "");
        u(wj8Var, hy6Var);
        wj8Var.c = hy6Var.b();
        this.H.add(wj8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((wj8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((wj8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(nz6 nz6Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((xj8) arrayList.get(i)).a == nz6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(wj8 wj8Var) {
        return wj8Var.a.isConnecting();
    }

    public void u(wj8 wj8Var, hy6 hy6Var) {
        MediaRouter.RouteInfo routeInfo = wj8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            hy6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            hy6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = hy6Var.a;
        Bundle bundle2 = hy6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(wj8Var)) {
            bundle2.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle2.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle2.putString("status", description.toString());
        }
    }

    public final void v(nz6 nz6Var) {
        fz6 c = nz6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((wj8) this.H.get(o)).b.equals(nz6Var.b)) {
                return;
            }
            nz6Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        xj8 xj8Var = new xj8(nz6Var, createUserRoute);
        createUserRoute.setTag(xj8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(xj8Var);
        this.I.add(xj8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(nz6 nz6Var) {
        int q;
        if (nz6Var.c() == this || (q = q(nz6Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((xj8) this.I.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(nz6 nz6Var) {
        if (nz6Var.g()) {
            if (nz6Var.c() != this) {
                int q = q(nz6Var);
                if (q >= 0) {
                    z(((xj8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(nz6Var.b);
            if (p >= 0) {
                z(((wj8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            iy6 iy6Var = ((wj8) arrayList2.get(i)).c;
            if (iy6Var == null) {
                ue6.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(iy6Var)) {
                    ue6.j("route descriptor already added");
                    return;
                }
                arrayList.add(iy6Var);
            }
        }
        g(new fq4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
