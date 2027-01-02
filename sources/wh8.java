// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wh8 extends hx6 {
    public final MediaRouter.RouteInfo a;

    public wh8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // hx6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // hx6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
