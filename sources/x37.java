// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class x37 extends MediaRouter.Callback {
    public final xp8 a;

    public x37(xp8 xp8Var) {
        this.a = xp8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xp8 xp8Var = this.a;
        if (xp8Var.n(routeInfo)) {
            xp8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) != null || (o = xp8Var.o(routeInfo)) < 0) {
            return;
        }
        vp8 vp8Var = (vp8) xp8Var.H.get(o);
        String str = vp8Var.b;
        CharSequence name = vp8Var.a.getName(xp8Var.a);
        n27 n27Var = new n27(str, name != null ? name.toString() : "");
        xp8Var.u(vp8Var, n27Var);
        vp8Var.c = n27Var.b();
        xp8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xp8 xp8Var = this.a;
        int o = xp8Var.o(routeInfo);
        if (o >= 0) {
            vp8 vp8Var = (vp8) xp8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != vp8Var.c.a.getInt("presentationDisplayId", -1)) {
                o27 o27Var = vp8Var.c;
                if (o27Var == null) {
                    vi6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(o27Var.a);
                ArrayList c = o27Var.c();
                ArrayList b = o27Var.b();
                HashSet a = o27Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                vp8Var.c = new o27(bundle);
                xp8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) != null || (o = xp8Var.o(routeInfo)) < 0) {
            return;
        }
        xp8Var.H.remove(o);
        xp8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        s37 a;
        xp8 xp8Var = this.a;
        if (routeInfo == xp8Var.s.getSelectedRoute(8388611)) {
            wp8 s = xp8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xp8Var.o(routeInfo);
            if (o >= 0) {
                vp8 vp8Var = (vp8) xp8Var.H.get(o);
                h65 h65Var = xp8Var.r;
                String str = vp8Var.b;
                h65Var.a.removeMessages(xw7.k4);
                r37 d = h65Var.d(h65Var.s);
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
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) != null || (o = xp8Var.o(routeInfo)) < 0) {
            return;
        }
        vp8 vp8Var = (vp8) xp8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != vp8Var.c.a.getInt("volume")) {
            o27 o27Var = vp8Var.c;
            if (o27Var == null) {
                vi6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(o27Var.a);
            ArrayList c = o27Var.c();
            ArrayList b = o27Var.b();
            HashSet a = o27Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            vp8Var.c = new o27(bundle);
            xp8Var.y();
        }
    }
}
