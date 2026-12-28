// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ww extends p38 {
    public final /* synthetic */ yw c;

    public ww(yw ywVar) {
        this.c = ywVar;
    }

    @Override // p38
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // p38
    public final int c(Object obj) {
        return this.c.e.items.contains(((vw) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p38
    public final Object e(dff dffVar, int i) {
        gx gxVar;
        yw ywVar = this.c;
        my myVar = ywVar.y;
        l lVar = ywVar.H;
        TL_iv.PageBlock pageBlock = ywVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            lw lwVar = new lw(ywVar.getContext(), lVar, myVar, 1);
            lwVar.a((TL_iv.pageBlockPhoto) pageBlock, myVar.I.cached_page, false, true);
            gxVar = lwVar;
        } else {
            gx gxVar2 = new gx(ywVar.getContext(), lVar, myVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            gxVar2.b(pageblockvideo, (hx) lVar.H.f(pageblockvideo.video_id), false, true);
            gxVar = gxVar2;
        }
        dffVar.addView(gxVar);
        vw vwVar = new vw();
        vwVar.b = gxVar;
        vwVar.a = pageBlock;
        return vwVar;
    }
}
