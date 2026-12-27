// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wse extends rqd {
    public final /* synthetic */ xse P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wse(xse xseVar, Context context) {
        super(context);
        this.P = xseVar;
    }

    @Override // rqd, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
