// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
