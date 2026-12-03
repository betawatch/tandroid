// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class we5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ xe5 a;

    public we5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pl.e3(new sc5(this.a, (byte) 5));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new sc5(this.a, (byte) 5));
    }
}
