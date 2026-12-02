// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wbc implements lab {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ bcc b;

    public wbc(bcc bccVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = bccVar;
        this.a = inputStickerSet;
    }

    @Override // lab
    public final void a() {
        bcc bccVar = this.b;
        sc9 adapter = bccVar.n.getAdapter();
        acc accVar = bccVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == accVar) {
            while (i < accVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) accVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    accVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        uab uabVar = bccVar.w;
        ArrayList arrayList = uabVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                uabVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
