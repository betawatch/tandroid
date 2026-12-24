// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
