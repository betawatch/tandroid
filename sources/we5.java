// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
