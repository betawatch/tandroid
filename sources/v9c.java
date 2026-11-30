// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v9c implements n8b {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ aac b;

    public v9c(aac aacVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = aacVar;
        this.a = inputStickerSet;
    }

    @Override // n8b
    public final void a() {
        aac aacVar = this.b;
        xa9 adapter = aacVar.n.getAdapter();
        z9c z9cVar = aacVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == z9cVar) {
            while (i < z9cVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) z9cVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    z9cVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        w8b w8bVar = aacVar.w;
        ArrayList arrayList = w8bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                w8bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
