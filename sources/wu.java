// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wu extends yd9 {
    public final /* synthetic */ zu c;

    public wu(zu zuVar) {
        this.c = zuVar;
    }

    @Override // yd9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // yd9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        zu zuVar = this.c;
        yu yuVar = zuVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            pv pvVar = (pv) view;
            pvVar.S = (w87) yuVar.b.get(pageBlock);
            pvVar.a((TL_iv.pageBlockPhoto) pageBlock, zuVar.x.F.cached_page, false, true);
        } else {
            kw kwVar = (kw) view;
            kwVar.U = (w87) yuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            kwVar.b(pageblockvideo, (lw) zuVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        zu zuVar = this.c;
        qx qxVar = zuVar.x;
        o oVar = zuVar.y;
        return new dd9(i != 0 ? new kw(zuVar.getContext(), oVar, qxVar, 2) : new pv(zuVar.getContext(), oVar, qxVar, 2));
    }
}
