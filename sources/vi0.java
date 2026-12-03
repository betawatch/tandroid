// default package

import java.util.Collections;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
