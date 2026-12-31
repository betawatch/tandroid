// default package

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu0 b;

    public /* synthetic */ xt0(gu0 gu0Var, byte b) {
        this.a = b;
        this.b = gu0Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.w0(false, 0L, (r0c) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.v0((ArrayList) obj);
                break;
        }
    }
}
