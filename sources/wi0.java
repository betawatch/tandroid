// default package

import java.util.Collections;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class wi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj0 b;

    public /* synthetic */ wi0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                bj0Var.getClass();
                try {
                    bj0Var.o(Collections.singletonList(bj0.k), new xi0(bj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                bj0Var.q();
                break;
        }
    }
}
