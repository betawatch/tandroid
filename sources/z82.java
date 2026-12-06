// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o92 b;
    public final /* synthetic */ ql0 c;

    public /* synthetic */ z82(o92 o92Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = o92Var;
        this.c = ql0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.c;
        o92 o92Var = this.b;
        switch (b) {
            case 0:
                op9 op9Var = o92Var.K;
                View J1 = op9Var.J1(ql0Var);
                if (!(J1 instanceof fq9)) {
                    op9Var.h3.O(false);
                    break;
                } else {
                    ((fq9) J1).g(ql0Var, op9Var.getMapDelegate());
                    break;
                }
            case 1:
                o92Var.K.g5(ql0Var, 0);
                break;
            case 2:
                o92Var.K.g5(ql0Var, 1);
                break;
            case 3:
                o92Var.K.g5(ql0Var, 2);
                break;
            case 4:
                o92Var.K.g5(ql0Var, 3);
                break;
            case 5:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                op9 op9Var2 = o92Var.K;
                ArrayList arrayList = op9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                op9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                op9 op9Var3 = o92Var.K;
                ArrayList arrayList2 = op9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                op9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
