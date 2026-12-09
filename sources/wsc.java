// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wsc implements RendererCommon.RendererEvents {
    public final /* synthetic */ etc a;

    public wsc(etc etcVar) {
        this.a = etcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new inc(this, (byte) 11));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new mta((byte) 15));
    }
}
