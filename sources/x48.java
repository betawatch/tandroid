// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class x48 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ x48(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 1:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 2:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 3:
                return q9b.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return q9b.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return q9b.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((u1d) obj).a;
        }
    }
}
