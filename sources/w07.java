// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w07 extends MediaRouter.Callback {
    public final xl8 a;

    public w07(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xl8 xl8Var = this.a;
        if (xl8Var.n(routeInfo)) {
            xl8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) != null || (o = xl8Var.o(routeInfo)) < 0) {
            return;
        }
        vl8 vl8Var = (vl8) xl8Var.H.get(o);
        String str = vl8Var.b;
        CharSequence name = vl8Var.a.getName(xl8Var.a);
        lz6 lz6Var = new lz6(str, name != null ? name.toString() : "");
        xl8Var.u(vl8Var, lz6Var);
        vl8Var.c = lz6Var.b();
        xl8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xl8 xl8Var = this.a;
        int o = xl8Var.o(routeInfo);
        if (o >= 0) {
            vl8 vl8Var = (vl8) xl8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != vl8Var.c.a.getInt("presentationDisplayId", -1)) {
                mz6 mz6Var = vl8Var.c;
                if (mz6Var == null) {
                    zf6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(mz6Var.a);
                ArrayList c = mz6Var.c();
                ArrayList b = mz6Var.b();
                HashSet a = mz6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                vl8Var.c = new mz6(bundle);
                xl8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) != null || (o = xl8Var.o(routeInfo)) < 0) {
            return;
        }
        xl8Var.H.remove(o);
        xl8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        r07 a;
        xl8 xl8Var = this.a;
        if (routeInfo == xl8Var.s.getSelectedRoute(8388611)) {
            wl8 s = xl8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xl8Var.o(routeInfo);
            if (o >= 0) {
                vl8 vl8Var = (vl8) xl8Var.H.get(o);
                t35 t35Var = xl8Var.r;
                String str = vl8Var.b;
                t35Var.a.removeMessages(rt7.k4);
                q07 d = t35Var.d(t35Var.s);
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
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) != null || (o = xl8Var.o(routeInfo)) < 0) {
            return;
        }
        vl8 vl8Var = (vl8) xl8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != vl8Var.c.a.getInt("volume")) {
            mz6 mz6Var = vl8Var.c;
            if (mz6Var == null) {
                zf6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(mz6Var.a);
            ArrayList c = mz6Var.c();
            ArrayList b = mz6Var.b();
            HashSet a = mz6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            vl8Var.c = new mz6(bundle);
            xl8Var.y();
        }
    }
}
