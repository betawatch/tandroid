// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
