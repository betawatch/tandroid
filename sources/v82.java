// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class v82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i92 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ v82(i92 i92Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = i92Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                fs9 fs9Var = i92Var.N;
                View L1 = fs9Var.L1(nm0Var);
                if (!(L1 instanceof ws9)) {
                    fs9Var.j3.O(false);
                    break;
                } else {
                    ((ws9) L1).g(nm0Var, fs9Var.getMapDelegate());
                    break;
                }
            case 1:
                i92Var.N.i5(nm0Var, 0);
                break;
            case 2:
                i92Var.N.i5(nm0Var, 1);
                break;
            case 3:
                i92Var.N.i5(nm0Var, 2);
                break;
            case 4:
                i92Var.N.i5(nm0Var, 3);
                break;
            case 5:
                i92Var.N.h5(nm0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                fs9 fs9Var2 = i92Var.N;
                ArrayList arrayList = fs9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                fs9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                fs9 fs9Var3 = i92Var.N;
                ArrayList arrayList2 = fs9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                fs9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                i92Var.N.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                i92Var.N.h5(nm0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
