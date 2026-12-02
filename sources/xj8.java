// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
