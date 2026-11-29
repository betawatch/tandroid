// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class yk9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ hl9 e;

    public yk9(hl9 hl9Var, int i, int i2, int i3, int i4) {
        this.e = hl9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        hl9 hl9Var = this.e;
        ArrayList arrayList = hl9Var.t3;
        int i = this.a;
        ml0 ml0Var = (ml0) arrayList.get(i);
        ArrayList arrayList2 = hl9Var.t3;
        int i2 = this.b;
        ml0 ml0Var2 = (ml0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = ml0Var.b;
        TL_iv.PageBlock pageBlock2 = ml0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock M4 = hl9Var.M4(ml0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock M42 = i == i2 ? null : hl9Var.M4(ml0Var2, 0, i3);
        if (M4 != null) {
            ml0Var.b = M4;
        }
        if (M42 != null) {
            ml0Var2.b = M42;
        }
        try {
            ArrayList<TL_iv.PageBlock> W2 = hl9Var.W2(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> y2 = hl9Var.y2(i, i2);
            ArrayList<TLRPC.Document> x2 = hl9Var.x2(i, i2);
            ml0Var.b = pageBlock;
            ml0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = W2;
            richMessage.photos = y2;
            richMessage.documents = x2;
            return richMessage;
        } catch (Throwable th) {
            ml0Var.b = pageBlock;
            ml0Var2.b = pageBlock2;
            throw th;
        }
    }
}
