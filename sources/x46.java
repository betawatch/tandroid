// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x46 extends qdb {
    public final /* synthetic */ h56 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x46(h56 h56Var, Context context, PointF pointF, float f, float f2, ewa ewaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, ewaVar, document, obj);
        this.A0 = h56Var;
    }

    @Override // qdb
    public final void q(ab9 ab9Var) {
        PhotoViewer photoViewer = ((vk8) this.A0).U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar == null) {
            return;
        }
        long S = mpcVar.S();
        long j = photoViewer.t8;
        ab9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
