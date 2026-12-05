// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xkc extends ImageReceiver {
    public final /* synthetic */ ykc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xkc(ykc ykcVar) {
        super(null);
        this.K1 = ykcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, mm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
