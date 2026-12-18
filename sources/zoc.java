// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zoc implements jmb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ epc b;

    public zoc(epc epcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = epcVar;
        this.a = inputStickerSet;
    }

    @Override // jmb
    public final void a() {
        epc epcVar = this.b;
        gn9 adapter = epcVar.n.getAdapter();
        dpc dpcVar = epcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == dpcVar) {
            while (i < dpcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) dpcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    dpcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        smb smbVar = epcVar.w;
        ArrayList arrayList = smbVar.I;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                smbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
