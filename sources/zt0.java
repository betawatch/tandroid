// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;

    public /* synthetic */ zt0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override // vmc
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
