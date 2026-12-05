// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ytc extends mub {
    public final /* synthetic */ ztc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytc(ztc ztcVar, Context context) {
        super(context);
        this.M = ztcVar;
    }

    @Override // mub, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
