// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vu extends rc9 {
    public final /* synthetic */ yu c;

    public vu(yu yuVar) {
        this.c = yuVar;
    }

    @Override // rc9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // rc9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        yu yuVar = this.c;
        xu xuVar = yuVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            ov ovVar = (ov) view;
            ovVar.S = (k87) xuVar.b.get(pageBlock);
            ovVar.a((TL_iv.pageBlockPhoto) pageBlock, yuVar.x.F.cached_page, false, true);
        } else {
            jw jwVar = (jw) view;
            jwVar.U = (k87) xuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            jwVar.b(pageblockvideo, (kw) yuVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        yu yuVar = this.c;
        px pxVar = yuVar.x;
        o oVar = yuVar.y;
        return new vb9(i != 0 ? new jw(yuVar.getContext(), oVar, pxVar, 2) : new ov(yuVar.getContext(), oVar, pxVar, 2));
    }
}
