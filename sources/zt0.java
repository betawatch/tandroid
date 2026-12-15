// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;

    public /* synthetic */ zt0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override // jmc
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
