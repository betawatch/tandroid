// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wva extends pca {
    @Override // pca
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || xg2.B((TLRPC.Chat) tLObject);
    }
}
