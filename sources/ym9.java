// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ym9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ hn9 e;

    public ym9(hn9 hn9Var, int i, int i2, int i3, int i4) {
        this.e = hn9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        hn9 hn9Var = this.e;
        ArrayList arrayList = hn9Var.t3;
        int i = this.a;
        xk0 xk0Var = (xk0) arrayList.get(i);
        ArrayList arrayList2 = hn9Var.t3;
        int i2 = this.b;
        xk0 xk0Var2 = (xk0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        TL_iv.PageBlock pageBlock2 = xk0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock Q4 = hn9Var.Q4(xk0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock Q42 = i == i2 ? null : hn9Var.Q4(xk0Var2, 0, i3);
        if (Q4 != null) {
            xk0Var.b = Q4;
        }
        if (Q42 != null) {
            xk0Var2.b = Q42;
        }
        try {
            ArrayList<TL_iv.PageBlock> a3 = hn9Var.a3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> C2 = hn9Var.C2(i, i2);
            ArrayList<TLRPC.Document> B2 = hn9Var.B2(i, i2);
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
