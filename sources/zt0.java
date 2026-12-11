// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;

    public /* synthetic */ zt0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.q0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.p0((ArrayList) obj);
                break;
        }
    }
}
