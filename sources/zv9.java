// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw9 b;
    public final /* synthetic */ mm0 c;

    public /* synthetic */ zv9(tw9 tw9Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = tw9Var;
        this.c = mm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                View J1 = tw9Var.T.J1(mm0Var);
                boolean z = J1 instanceof bz9;
                ky9 ky9Var = tw9Var.T;
                if (!z) {
                    ky9Var.k3.O(false);
                    break;
                } else {
                    ((bz9) J1).g(mm0Var, ky9Var.getMapDelegate());
                    break;
                }
            case 1:
                ky9 ky9Var2 = tw9Var.T;
                ArrayList arrayList = ky9.E4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ky9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                ky9 ky9Var3 = tw9Var.T;
                ArrayList arrayList2 = ky9.E4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ky9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                tw9Var.T.g5(mm0Var, 0);
                break;
            case 7:
                tw9Var.T.g5(mm0Var, 1);
                break;
            case 8:
                tw9Var.T.g5(mm0Var, 2);
                break;
            default:
                tw9Var.T.g5(mm0Var, 3);
                break;
        }
    }
}
