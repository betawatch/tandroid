// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ys9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ht9 e;

    public ys9(ht9 ht9Var, int i, int i2, int i3, int i4) {
        this.e = ht9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        ht9 ht9Var = this.e;
        ArrayList arrayList = ht9Var.t3;
        int i = this.a;
        vl0 vl0Var = (vl0) arrayList.get(i);
        ArrayList arrayList2 = ht9Var.t3;
        int i2 = this.b;
        vl0 vl0Var2 = (vl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        TL_iv.PageBlock pageBlock2 = vl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock S4 = ht9Var.S4(vl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock S42 = i == i2 ? null : ht9Var.S4(vl0Var2, 0, i3);
        if (S4 != null) {
            vl0Var.b = S4;
        }
        if (S42 != null) {
            vl0Var2.b = S42;
        }
        try {
            ArrayList<TL_iv.PageBlock> c3 = ht9Var.c3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> E2 = ht9Var.E2(i, i2);
            ArrayList<TLRPC.Document> D2 = ht9Var.D2(i, i2);
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2;
            richMessage.documents = D2;
            return richMessage;
        } catch (Throwable th) {
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
