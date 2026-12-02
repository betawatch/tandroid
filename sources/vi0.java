// default package

import java.util.Collections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    ve4.g(e, true);
                    return;
                }
            default:
                aj0Var.q();
                break;
        }
    }
}
