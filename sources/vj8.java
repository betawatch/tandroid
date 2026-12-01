// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vj8 extends ez6 {
    public final MediaRouter.RouteInfo a;

    public vj8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // ez6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // ez6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
