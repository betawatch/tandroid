// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yha extends jz9 {
    @Override // jz9
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || gd2.B((TLRPC.Chat) tLObject);
    }
}
