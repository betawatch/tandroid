// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zv extends tz7 {
    public final /* synthetic */ bw c;

    public zv(bw bwVar) {
        this.c = bwVar;
    }

    @Override // tz7
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // tz7
    public final int c(Object obj) {
        return this.c.e.items.contains(((yv) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tz7
    public final Object e(goc gocVar, int i) {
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
        gocVar.addView(jwVar);
        yv yvVar = new yv();
        yvVar.b = jwVar;
        yvVar.a = pageBlock;
        return yvVar;
    }
}
