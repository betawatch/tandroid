// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zv extends sz7 {
    public final /* synthetic */ bw c;

    public zv(bw bwVar) {
        this.c = bwVar;
    }

    @Override // sz7
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // sz7
    public final int c(Object obj) {
        return this.c.e.items.contains(((yv) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sz7
    public final Object e(foc focVar, int i) {
        jw jwVar;
        bw bwVar = this.c;
        px pxVar = bwVar.y;
        o oVar = bwVar.E;
        TL_iv.PageBlock pageBlock = bwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ov ovVar = new ov(bwVar.getContext(), oVar, pxVar, 1);
            ovVar.a((TL_iv.pageBlockPhoto) pageBlock, pxVar.F.cached_page, false, true);
            jwVar = ovVar;
        } else {
            jw jwVar2 = new jw(bwVar.getContext(), oVar, pxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            jwVar2.b(pageblockvideo, (kw) oVar.E.f(pageblockvideo.video_id), false, true);
            jwVar = jwVar2;
        }
        focVar.addView(jwVar);
        yv yvVar = new yv();
        yvVar.b = jwVar;
        yvVar.a = pageBlock;
        return yvVar;
    }
}
