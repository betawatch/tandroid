// default package

import java.util.Collections;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj0 b;

    public /* synthetic */ vi0(aj0 aj0Var, byte b) {
        this.a = b;
        this.b = aj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj0 aj0Var = this.b;
        switch (b) {
            case 0:
                aj0Var.getClass();
                try {
                    aj0Var.o(Collections.singletonList(aj0.k), new wi0(aj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                aj0Var.q();
                break;
        }
    }
}
