// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yga extends ky9 {
    @Override // ky9
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || de2.B((TLRPC.Chat) tLObject);
    }
}
