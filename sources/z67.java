// default package

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z67 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ a77 a;

    public z67(a77 a77Var) {
        this.a = a77Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        a77 a77Var = this.a;
        p87 p87Var = (p87) a77Var.w.remove(routingController);
        if (p87Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        ob5 ob5Var = (ob5) a77Var.s.b;
        if (p87Var != ob5Var.e) {
            int i = ob5.F;
            return;
        }
        x87 c = ob5Var.c();
        if (ob5Var.e() != c) {
            ob5Var.j(c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        x87 x87Var;
        a77 a77Var = this.a;
        a77Var.w.remove(routingController);
        if (routingController2 == a77Var.r.getSystemController()) {
            ob5 ob5Var = (ob5) a77Var.s.b;
            x87 c = ob5Var.c();
            if (ob5Var.e() != c) {
                ob5Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = no6.f(selectedRoutes.get(0)).getId();
        a77Var.w.put(routingController2, new w67(a77Var, routingController2, id));
        ob5 ob5Var2 = (ob5) a77Var.s.b;
        ArrayList arrayList = ob5Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                x87Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            x87Var = (x87) obj;
            if (x87Var.c() == ob5Var2.r && TextUtils.equals(id, x87Var.b)) {
                break;
            }
        }
        if (x87Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            ob5Var2.j(x87Var, 3);
        }
        a77Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
