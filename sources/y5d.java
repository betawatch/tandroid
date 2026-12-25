// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y5d implements RendererCommon.RendererEvents {
    public final /* synthetic */ h6d a;

    public y5d(h6d h6dVar) {
        this.a = h6dVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cn.g3(new ulc(this, (byte) 29));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new ebb((byte) 13));
    }
}
