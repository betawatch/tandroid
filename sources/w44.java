// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w44 extends xq {
    public final /* synthetic */ h54 c;

    public w44(h54 h54Var) {
        this.c = h54Var;
    }

    @Override // xq
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        h54 h54Var = this.c;
        ph5 ph5Var = h54Var.w1;
        u44 u44Var = h54Var.n1;
        fy fyVar = h54Var.p1;
        if (fyVar.getAdapter() == null || fyVar.getAdapter().d(i) != 1) {
            return ph5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = u44Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (u44Var.c.length > 1) {
                size = Math.min(ph5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = u44Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) u44Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
