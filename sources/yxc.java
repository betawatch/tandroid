// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yxc implements RendererCommon.RendererEvents {
    public final /* synthetic */ hyc a;

    public yxc(hyc hycVar) {
        this.a = hycVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.g3(new hsc(this, (byte) 11));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
