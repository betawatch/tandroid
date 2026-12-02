// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl9 b;
    public final /* synthetic */ xk0 c;

    public /* synthetic */ yk9(rl9 rl9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = rl9Var;
        this.c = xk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                View I1 = rl9Var.Q.I1(xk0Var);
                boolean z = I1 instanceof zn9;
                in9 in9Var = rl9Var.Q;
                if (!z) {
                    in9Var.g3.O(false);
                    break;
                } else {
                    ((zn9) I1).g(xk0Var, in9Var.getMapDelegate());
                    break;
                }
            case 1:
                in9 in9Var2 = rl9Var.Q;
                ArrayList arrayList = in9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                in9Var2.d5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                rl9Var.Q.e5(xk0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                in9 in9Var3 = rl9Var.Q;
                ArrayList arrayList2 = in9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                in9Var3.d5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                rl9Var.Q.f5(xk0Var, 0);
                break;
            case 7:
                rl9Var.Q.f5(xk0Var, 1);
                break;
            case 8:
                rl9Var.Q.f5(xk0Var, 2);
                break;
            default:
                rl9Var.Q.f5(xk0Var, 3);
                break;
        }
    }
}
