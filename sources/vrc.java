// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vrc implements RendererCommon.RendererEvents {
    public final /* synthetic */ esc a;

    public vrc(esc escVar) {
        this.a = escVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pl.e3(new nnc(this, (byte) 4));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
