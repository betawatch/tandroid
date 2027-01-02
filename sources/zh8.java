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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class zh8 extends ix6 implements wx6 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final x25 r;
    public final MediaRouter s;
    public final vx6 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        M = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        N = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public zh8(Context context, x25 x25Var) {
        super(context, new se3((Object) new ComponentName("android", zh8.class.getName()), (byte) 25));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = x25Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new vx6(this);
        this.x = yx6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static yh8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof yh8) {
            return (yh8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        vx6 vx6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(vx6Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, vx6Var, (this.I ? 1 : 0) | 2);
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

    public void C(yh8 yh8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = yh8Var.b;
        qx6 qx6Var = yh8Var.a;
        userRouteInfo.setName(qx6Var.d);
        userRouteInfo.setPlaybackType(qx6Var.l);
        userRouteInfo.setPlaybackStream(qx6Var.m);
        userRouteInfo.setVolume(qx6Var.p);
        userRouteInfo.setVolumeMax(qx6Var.q);
        userRouteInfo.setVolumeHandling((!qx6Var.e() || sx6.g()) ? qx6Var.o : 0);
        userRouteInfo.setDescription(qx6Var.e);
    }

    @Override // wx6
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        yh8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // wx6
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        yh8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // ix6
    public final hx6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new wh8(((xh8) this.K.get(p)).a);
        }
        return null;
    }

    @Override // ix6
    public final void f(nw6 nw6Var) {
        boolean z;
        int i = 0;
        if (nw6Var != null) {
            nw6Var.a();
            ArrayList c = nw6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = nw6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.H == i && this.I == z) {
            return;
        }
        this.H = i;
        this.I = z;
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
        xh8 xh8Var = new xh8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        kw6 kw6Var = new kw6(format, name2 != null ? name2.toString() : "");
        u(xh8Var, kw6Var);
        xh8Var.c = kw6Var.b();
        this.K.add(xh8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((xh8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((xh8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(qx6 qx6Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((yh8) arrayList.get(i)).a == qx6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(xh8 xh8Var) {
        return xh8Var.a.isConnecting();
    }

    public void u(xh8 xh8Var, kw6 kw6Var) {
        MediaRouter.RouteInfo routeInfo = xh8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            kw6Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            kw6Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = kw6Var.a;
        Bundle bundle2 = kw6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(xh8Var)) {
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

    public final void v(qx6 qx6Var) {
        ix6 c = qx6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((xh8) this.K.get(o)).b.equals(qx6Var.b)) {
                return;
            }
            qx6Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        yh8 yh8Var = new yh8(qx6Var, createUserRoute);
        createUserRoute.setTag(yh8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(yh8Var);
        this.L.add(yh8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(qx6 qx6Var) {
        int q;
        if (qx6Var.c() == this || (q = q(qx6Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((yh8) this.L.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(qx6 qx6Var) {
        if (qx6Var.g()) {
            if (qx6Var.c() != this) {
                int q = q(qx6Var);
                if (q >= 0) {
                    z(((yh8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(qx6Var.b);
            if (p >= 0) {
                z(((xh8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            lw6 lw6Var = ((xh8) arrayList2.get(i)).c;
            if (lw6Var == null) {
                ld6.l("route must not be null");
                return;
            } else {
                if (arrayList.contains(lw6Var)) {
                    ld6.l("route descriptor already added");
                    return;
                }
                arrayList.add(lw6Var);
            }
        }
        g(new ro4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
