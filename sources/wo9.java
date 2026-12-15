// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ wo9(pp9 pp9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = pp9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                View J1 = pp9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof xr9;
                gr9 gr9Var = pp9Var.Q;
                if (!z) {
                    gr9Var.h3.O(false);
                    break;
                } else {
                    ((xr9) J1).g(wl0Var, gr9Var.getMapDelegate());
                    break;
                }
            case 1:
                gr9 gr9Var2 = pp9Var.Q;
                ArrayList arrayList = gr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                gr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                pp9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                pp9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                pp9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                gr9 gr9Var3 = pp9Var.Q;
                ArrayList arrayList2 = gr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                gr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                pp9Var.Q.g5(wl0Var, 0);
                break;
            case 7:
                pp9Var.Q.g5(wl0Var, 1);
                break;
            case 8:
                pp9Var.Q.g5(wl0Var, 2);
                break;
            default:
                pp9Var.Q.g5(wl0Var, 3);
                break;
        }
    }
}
