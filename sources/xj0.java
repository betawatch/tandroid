// default package

import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck0 b;

    public /* synthetic */ xj0(ck0 ck0Var, byte b) {
        this.a = b;
        this.b = ck0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ck0 ck0Var = this.b;
        switch (b) {
            case 0:
                ck0Var.getClass();
                try {
                    ck0Var.o(Collections.singletonList(ck0.k), new yj0(ck0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                ck0Var.q();
                break;
        }
    }
}
