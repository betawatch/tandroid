// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ve5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ we5 a;

    public ve5(we5 we5Var) {
        this.a = we5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ol.d3(new rc5(this.a, (byte) 5));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new rc5(this.a, (byte) 5));
    }
}
