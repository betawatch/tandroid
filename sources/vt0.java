// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu0 b;

    public /* synthetic */ vt0(fu0 fu0Var, byte b) {
        this.a = b;
        this.b = fu0Var;
    }

    @Override // vpc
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
