// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ym8 extends h17 {
    public final MediaRouter.RouteInfo a;

    public ym8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // h17
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // h17
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
