// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yfc implements keb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ dgc b;

    public yfc(dgc dgcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = dgcVar;
        this.a = inputStickerSet;
    }

    @Override // keb
    public final void a() {
        dgc dgcVar = this.b;
        fg9 adapter = dgcVar.n.getAdapter();
        cgc cgcVar = dgcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == cgcVar) {
            while (i < cgcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) cgcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    cgcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        teb tebVar = dgcVar.w;
        ArrayList arrayList = tebVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                tebVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
