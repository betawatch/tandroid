// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yh5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ zh5 a;

    public yh5(zh5 zh5Var) {
        this.a = zh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.g3(new ya5(this.a, (byte) 9));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.g3(new ya5(this.a, (byte) 9));
    }
}
