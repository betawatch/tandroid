// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xz5 extends p1b {
    public final /* synthetic */ g06 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz5(g06 g06Var, Context context, PointF pointF, float f, float f2, ala alaVar, dsb dsbVar, Object obj) {
        super(context, pointF, f, f2, alaVar, dsbVar, obj);
        this.D0 = g06Var;
    }

    @Override // p1b
    public final void q(n39 n39Var) {
        PhotoViewer photoViewer = ((ue8) this.D0).Y1;
        aof aofVar = photoViewer.J2;
        if (aofVar == null) {
            return;
        }
        long S = aofVar.S();
        long j = photoViewer.A8;
        n39Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
