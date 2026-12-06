// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y26 extends mbb {
    public final /* synthetic */ i36 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y26(i36 i36Var, Context context, PointF pointF, float f, float f2, fua fuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, fuaVar, document, obj);
        this.A0 = i36Var;
    }

    @Override // mbb
    public final void q(d99 d99Var) {
        PhotoViewer photoViewer = ((zi8) this.A0).T1;
        inc incVar = photoViewer.G2;
        if (incVar == null) {
            return;
        }
        long S = incVar.S();
        long j = photoViewer.s8;
        d99Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
