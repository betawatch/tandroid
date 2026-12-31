// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z16 extends p6b {
    public final /* synthetic */ j26 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z16(j26 j26Var, Context context, PointF pointF, float f, float f2, xpa xpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, xpaVar, document, obj);
        this.D0 = j26Var;
    }

    @Override // p6b
    public final void q(a79 a79Var) {
        PhotoViewer photoViewer = ((oh8) this.D0).Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        long S = bofVar.S();
        long j = photoViewer.A8;
        a79Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
