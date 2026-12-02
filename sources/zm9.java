// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class zm9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ in9 e;

    public zm9(in9 in9Var, int i, int i2, int i3, int i4) {
        this.e = in9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        in9 in9Var = this.e;
        ArrayList arrayList = in9Var.t3;
        int i = this.a;
        xk0 xk0Var = (xk0) arrayList.get(i);
        ArrayList arrayList2 = in9Var.t3;
        int i2 = this.b;
        xk0 xk0Var2 = (xk0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        TL_iv.PageBlock pageBlock2 = xk0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock Q4 = in9Var.Q4(xk0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock Q42 = i == i2 ? null : in9Var.Q4(xk0Var2, 0, i3);
        if (Q4 != null) {
            xk0Var.b = Q4;
        }
        if (Q42 != null) {
            xk0Var2.b = Q42;
        }
        try {
            ArrayList<TL_iv.PageBlock> a3 = in9Var.a3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> C2 = in9Var.C2(i, i2);
            ArrayList<TLRPC.Document> B2 = in9Var.B2(i, i2);
            xk0Var.b = pageBlock;
            xk0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = a3;
            richMessage.photos = C2;
            richMessage.documents = B2;
            return richMessage;
        } catch (Throwable th) {
            xk0Var.b = pageBlock;
            xk0Var2.b = pageBlock2;
            throw th;
        }
    }
}
