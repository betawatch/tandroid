// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k92 b;
    public final /* synthetic */ kl0 c;

    public /* synthetic */ v82(k92 k92Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = k92Var;
        this.c = kl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        k92 k92Var = this.b;
        switch (b) {
            case 0:
                xn9 xn9Var = k92Var.K;
                View J1 = xn9Var.J1(kl0Var);
                if (!(J1 instanceof oo9)) {
                    xn9Var.g3.O(false);
                    break;
                } else {
                    ((oo9) J1).g(kl0Var, xn9Var.getMapDelegate());
                    break;
                }
            case 1:
                k92Var.K.g5(kl0Var, 0);
                break;
            case 2:
                k92Var.K.g5(kl0Var, 1);
                break;
            case 3:
                k92Var.K.g5(kl0Var, 2);
                break;
            case 4:
                k92Var.K.g5(kl0Var, 3);
                break;
            case 5:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                xn9 xn9Var2 = k92Var.K;
                ArrayList arrayList = xn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xn9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                xn9 xn9Var3 = k92Var.K;
                ArrayList arrayList2 = xn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xn9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
