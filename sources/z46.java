// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z46 extends tdb {
    public final /* synthetic */ j56 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z46(j56 j56Var, Context context, PointF pointF, float f, float f2, hwa hwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, hwaVar, document, obj);
        this.A0 = j56Var;
    }

    @Override // tdb
    public final void q(db9 db9Var) {
        PhotoViewer photoViewer = ((yk8) this.A0).U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null) {
            return;
        }
        long S = tpcVar.S();
        long j = photoViewer.t8;
        db9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
