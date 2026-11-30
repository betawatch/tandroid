// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wmc implements RendererCommon.RendererEvents {
    public final /* synthetic */ enc a;

    public wmc(enc encVar) {
        this.a = encVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new l1c(this, (byte) 25));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new bva((byte) 11));
    }
}
