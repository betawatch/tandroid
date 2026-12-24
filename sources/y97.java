// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y97 extends MediaRouter.Callback {
    public final kw8 a;

    public y97(kw8 kw8Var) {
        this.a = kw8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kw8 kw8Var = this.a;
        if (kw8Var.n(routeInfo)) {
            kw8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) != null || (o = kw8Var.o(routeInfo)) < 0) {
            return;
        }
        iw8 iw8Var = (iw8) kw8Var.K.get(o);
        String str = iw8Var.b;
        CharSequence name = iw8Var.a.getName(kw8Var.a);
        n87 n87Var = new n87(str, name != null ? name.toString() : "");
        kw8Var.u(iw8Var, n87Var);
        iw8Var.c = n87Var.b();
        kw8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kw8 kw8Var = this.a;
        int o = kw8Var.o(routeInfo);
        if (o >= 0) {
            iw8 iw8Var = (iw8) kw8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != iw8Var.c.a.getInt("presentationDisplayId", -1)) {
                o87 o87Var = iw8Var.c;
                if (o87Var == null) {
                    wo6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(o87Var.a);
                ArrayList c = o87Var.c();
                ArrayList b = o87Var.b();
                HashSet a = o87Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                iw8Var.c = new o87(bundle);
                kw8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) != null || (o = kw8Var.o(routeInfo)) < 0) {
            return;
        }
        kw8Var.K.remove(o);
        kw8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        t97 a;
        kw8 kw8Var = this.a;
        if (routeInfo == kw8Var.s.getSelectedRoute(8388611)) {
            jw8 s = kw8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = kw8Var.o(routeInfo);
            if (o >= 0) {
                iw8 iw8Var = (iw8) kw8Var.K.get(o);
                vb5 vb5Var = kw8Var.r;
                String str = iw8Var.b;
                vb5Var.a.removeMessages(j38.k4);
                s97 d = vb5Var.d(vb5Var.s);
                if (d == null || (a = d.a(str)) == null) {
                    return;
                }
                a.l();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) != null || (o = kw8Var.o(routeInfo)) < 0) {
            return;
        }
        iw8 iw8Var = (iw8) kw8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != iw8Var.c.a.getInt("volume")) {
            o87 o87Var = iw8Var.c;
            if (o87Var == null) {
                wo6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(o87Var.a);
            ArrayList c = o87Var.c();
            ArrayList b = o87Var.b();
            HashSet a = o87Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            iw8Var.c = new o87(bundle);
            kw8Var.y();
        }
    }
}
