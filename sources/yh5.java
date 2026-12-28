// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yh5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ zh5 a;

    public yh5(zh5 zh5Var) {
        this.a = zh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        nm.h3(new r45(this.a, (byte) 17));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new r45(this.a, (byte) 17));
    }
}
