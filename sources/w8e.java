// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w8e implements anb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ b9e b;

    public w8e(b9e b9eVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = b9eVar;
        this.a = inputStickerSet;
    }

    @Override // anb
    public final void a() {
        b9e b9eVar = this.b;
        un9 adapter = b9eVar.n.getAdapter();
        a9e a9eVar = b9eVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == a9eVar) {
            while (i < a9eVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) a9eVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    a9eVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        jnb jnbVar = b9eVar.w;
        ArrayList arrayList = jnbVar.I;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                jnbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
