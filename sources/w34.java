// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w34 extends zp {
    public final /* synthetic */ h44 c;

    public w34(h44 h44Var) {
        this.c = h44Var;
    }

    @Override // zp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        h44 h44Var = this.c;
        tg5 tg5Var = h44Var.w1;
        u34 u34Var = h44Var.n1;
        gx gxVar = h44Var.p1;
        if (gxVar.getAdapter() == null || gxVar.getAdapter().d(i) != 1) {
            return tg5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = u34Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (u34Var.c.length > 1) {
                size = Math.min(tg5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = u34Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) u34Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
