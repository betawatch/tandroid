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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class xl8 extends j07 implements x07 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final t35 r;
    public final MediaRouter s;
    public final w07 w;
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

    public xl8(Context context, t35 t35Var) {
        super(context, new qj4((Object) new ComponentName("android", xl8.class.getName()), (byte) 17));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = t35Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new w07(this);
        this.x = z07.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static wl8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof wl8) {
            return (wl8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        w07 w07Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(w07Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, w07Var, (this.F ? 1 : 0) | 2);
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

    public void C(wl8 wl8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = wl8Var.b;
        r07 r07Var = wl8Var.a;
        userRouteInfo.setName(r07Var.d);
        userRouteInfo.setPlaybackType(r07Var.l);
        userRouteInfo.setPlaybackStream(r07Var.m);
        userRouteInfo.setVolume(r07Var.p);
        userRouteInfo.setVolumeMax(r07Var.q);
        userRouteInfo.setVolumeHandling((!r07Var.e() || t07.g()) ? r07Var.o : 0);
        userRouteInfo.setDescription(r07Var.e);
    }

    @Override // x07
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        wl8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // x07
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        wl8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // j07
    public final i07 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new ul8(((vl8) this.H.get(p)).a);
        }
        return null;
    }

    @Override // j07
    public final void f(oz6 oz6Var) {
        boolean z;
        int i = 0;
        if (oz6Var != null) {
            oz6Var.a();
            ArrayList c = oz6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = oz6Var.b();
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
        vl8 vl8Var = new vl8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        lz6 lz6Var = new lz6(format, name2 != null ? name2.toString() : "");
        u(vl8Var, lz6Var);
        vl8Var.c = lz6Var.b();
        this.H.add(vl8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vl8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vl8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(r07 r07Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((wl8) arrayList.get(i)).a == r07Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(vl8 vl8Var) {
        return vl8Var.a.isConnecting();
    }

    public void u(vl8 vl8Var, lz6 lz6Var) {
        MediaRouter.RouteInfo routeInfo = vl8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            lz6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            lz6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = lz6Var.a;
        Bundle bundle2 = lz6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(vl8Var)) {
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

    public final void v(r07 r07Var) {
        j07 c = r07Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((vl8) this.H.get(o)).b.equals(r07Var.b)) {
                return;
            }
            r07Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        wl8 wl8Var = new wl8(r07Var, createUserRoute);
        createUserRoute.setTag(wl8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(wl8Var);
        this.I.add(wl8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(r07 r07Var) {
        int q;
        if (r07Var.c() == this || (q = q(r07Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((wl8) this.I.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(r07 r07Var) {
        if (r07Var.g()) {
            if (r07Var.c() != this) {
                int q = q(r07Var);
                if (q >= 0) {
                    z(((wl8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(r07Var.b);
            if (p >= 0) {
                z(((vl8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            mz6 mz6Var = ((vl8) arrayList2.get(i)).c;
            if (mz6Var == null) {
                zf6.i("route must not be null");
                return;
            } else {
                if (arrayList.contains(mz6Var)) {
                    zf6.i("route descriptor already added");
                    return;
                }
                arrayList.add(mz6Var);
            }
        }
        g(new hr4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
