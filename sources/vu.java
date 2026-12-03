// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vu extends sc9 {
    public final /* synthetic */ yu c;

    public vu(yu yuVar) {
        this.c = yuVar;
    }

    @Override // sc9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // sc9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        yu yuVar = this.c;
        xu xuVar = yuVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            ov ovVar = (ov) view;
            ovVar.S = (l87) xuVar.b.get(pageBlock);
            ovVar.a((TL_iv.pageBlockPhoto) pageBlock, yuVar.x.F.cached_page, false, true);
        } else {
            jw jwVar = (jw) view;
            jwVar.U = (l87) xuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            jwVar.b(pageblockvideo, (kw) yuVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        yu yuVar = this.c;
        px pxVar = yuVar.x;
        o oVar = yuVar.y;
        return new wb9(i != 0 ? new jw(yuVar.getContext(), oVar, pxVar, 2) : new ov(yuVar.getContext(), oVar, pxVar, 2));
    }
}
