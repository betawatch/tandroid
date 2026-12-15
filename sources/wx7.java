// default package

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ wx7(byte b) {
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
                return a1b.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return a1b.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return a1b.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((pqc) obj).a;
        }
    }
}
