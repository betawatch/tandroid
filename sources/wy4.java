// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy4 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ wy4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.u2.setTitleMinSideInset(hm.L(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (rz4Var.getContext() != null && !rz4Var.J) {
                    ArrayList c = oo0.c(1, list);
                    rz4Var.U1 = c;
                    List d = oo0.d(c);
                    rz4Var.U1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        rz4Var.c1();
                        ncc nccVar = rz4Var.T1;
                        if (nccVar != null) {
                            nccVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
