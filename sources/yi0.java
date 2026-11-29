// default package

import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class yi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj0 b;

    public /* synthetic */ yi0(dj0 dj0Var, byte b) {
        this.a = b;
        this.b = dj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dj0 dj0Var = this.b;
        switch (b) {
            case 0:
                dj0Var.getClass();
                try {
                    dj0Var.o(Collections.singletonList(dj0.k), new zi0(dj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                dj0Var.q();
                break;
        }
    }
}
