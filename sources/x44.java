// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x44 extends xq {
    public final /* synthetic */ i54 c;

    public x44(i54 i54Var) {
        this.c = i54Var;
    }

    @Override // xq
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        i54 i54Var = this.c;
        rh5 rh5Var = i54Var.w1;
        v44 v44Var = i54Var.n1;
        fy fyVar = i54Var.p1;
        if (fyVar.getAdapter() == null || fyVar.getAdapter().d(i) != 1) {
            return rh5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = v44Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (v44Var.c.length > 1) {
                size = Math.min(rh5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = v44Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) v44Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
