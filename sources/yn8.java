// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yn8 extends b27 {
    public final MediaRouter.RouteInfo a;

    public yn8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // b27
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // b27
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
