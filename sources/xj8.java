// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xj8 extends dz6 {
    public final MediaRouter.RouteInfo a;

    public xj8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // dz6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // dz6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
