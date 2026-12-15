// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class xq9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ gr9 e;

    public xq9(gr9 gr9Var, int i, int i2, int i3, int i4) {
        this.e = gr9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        gr9 gr9Var = this.e;
        ArrayList arrayList = gr9Var.u3;
        int i = this.a;
        wl0 wl0Var = (wl0) arrayList.get(i);
        ArrayList arrayList2 = gr9Var.u3;
        int i2 = this.b;
        wl0 wl0Var2 = (wl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        TL_iv.PageBlock pageBlock2 = wl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = gr9Var.R4(wl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : gr9Var.R4(wl0Var2, 0, i3);
        if (R4 != null) {
            wl0Var.b = R4;
        }
        if (R42 != null) {
            wl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = gr9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = gr9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = gr9Var.C2(i, i2);
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
