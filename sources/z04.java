// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z04 extends yp {
    public final /* synthetic */ l14 c;

    public z04(l14 l14Var) {
        this.c = l14Var;
    }

    @Override // yp
    public final int i(int i) {
        TLRPC.StickerSet stickerSet;
        l14 l14Var = this.c;
        ac5 ac5Var = l14Var.t1;
        x04 x04Var = l14Var.k1;
        ex exVar = l14Var.m1;
        if (exVar.getAdapter() == null || exVar.getAdapter().d(i) != 1) {
            return ac5Var.J;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = x04Var.c;
            if (i2 >= arrayListArr.length) {
                break;
            }
            int size = arrayListArr[i2].size();
            if (x04Var.c.length > 1) {
                size = Math.min(ac5Var.J << 1, size);
            }
            i3 += size + 2;
            if (i < i3) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = x04Var.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (arrayList == null || i2 >= arrayList.size()) ? null : (TLRPC.TL_messages_stickerSet) x04Var.b.get(i2);
        return (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) ? 5 : 8;
    }
}
