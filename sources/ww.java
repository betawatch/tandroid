// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ww extends i58 {
    public final /* synthetic */ yw c;

    public ww(yw ywVar) {
        this.c = ywVar;
    }

    @Override // i58
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // i58
    public final int c(Object obj) {
        return this.c.e.items.contains(((vw) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i58
    public final Object e(ajf ajfVar, int i) {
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
        ajfVar.addView(gxVar);
        vw vwVar = new vw();
        vwVar.b = gxVar;
        vwVar.a = pageBlock;
        return vwVar;
    }
}
