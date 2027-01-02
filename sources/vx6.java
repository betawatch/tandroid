// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vx6 extends MediaRouter.Callback {
    public final zh8 a;

    public vx6(zh8 zh8Var) {
        this.a = zh8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        zh8 zh8Var = this.a;
        if (zh8Var.n(routeInfo)) {
            zh8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        zh8 zh8Var = this.a;
        zh8Var.getClass();
        if (zh8.s(routeInfo) != null || (o = zh8Var.o(routeInfo)) < 0) {
            return;
        }
        xh8 xh8Var = (xh8) zh8Var.K.get(o);
        String str = xh8Var.b;
        CharSequence name = xh8Var.a.getName(zh8Var.a);
        kw6 kw6Var = new kw6(str, name != null ? name.toString() : "");
        zh8Var.u(xh8Var, kw6Var);
        xh8Var.c = kw6Var.b();
        zh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        zh8 zh8Var = this.a;
        int o = zh8Var.o(routeInfo);
        if (o >= 0) {
            xh8 xh8Var = (xh8) zh8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != xh8Var.c.a.getInt("presentationDisplayId", -1)) {
                lw6 lw6Var = xh8Var.c;
                if (lw6Var == null) {
                    ld6.l("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(lw6Var.a);
                ArrayList c = lw6Var.c();
                ArrayList b = lw6Var.b();
                HashSet a = lw6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                xh8Var.c = new lw6(bundle);
                zh8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        zh8 zh8Var = this.a;
        zh8Var.getClass();
        if (zh8.s(routeInfo) != null || (o = zh8Var.o(routeInfo)) < 0) {
            return;
        }
        zh8Var.K.remove(o);
        zh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        qx6 a;
        zh8 zh8Var = this.a;
        if (routeInfo == zh8Var.s.getSelectedRoute(8388611)) {
            yh8 s = zh8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = zh8Var.o(routeInfo);
            if (o >= 0) {
                xh8 xh8Var = (xh8) zh8Var.K.get(o);
                x25 x25Var = zh8Var.r;
                String str = xh8Var.b;
                x25Var.a.removeMessages(jq7.k4);
                px6 d = x25Var.d(x25Var.s);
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
        zh8 zh8Var = this.a;
        zh8Var.getClass();
        if (zh8.s(routeInfo) != null || (o = zh8Var.o(routeInfo)) < 0) {
            return;
        }
        xh8 xh8Var = (xh8) zh8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != xh8Var.c.a.getInt("volume")) {
            lw6 lw6Var = xh8Var.c;
            if (lw6Var == null) {
                ld6.l("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(lw6Var.a);
            ArrayList c = lw6Var.c();
            ArrayList b = lw6Var.b();
            HashSet a = lw6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            xh8Var.c = new lw6(bundle);
            zh8Var.y();
        }
    }
}
