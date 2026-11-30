// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy4 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz4 b;

    public /* synthetic */ vy4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                qz4Var.u2.setTitleMinSideInset(hl.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (qz4Var.getContext() != null && !qz4Var.J) {
                    ArrayList c = on0.c(1, list);
                    qz4Var.U1 = c;
                    List d = on0.d(c);
                    qz4Var.U1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        qz4Var.c1();
                        jdc jdcVar = qz4Var.T1;
                        if (jdcVar != null) {
                            jdcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
