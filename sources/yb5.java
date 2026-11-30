// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yb5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ zb5 a;

    public yb5(zb5 zb5Var) {
        this.a = zb5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new ib5(this.a, (byte) 1));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new ib5(this.a, (byte) 1));
    }
}
