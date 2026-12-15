// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn0 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ wn0(AtomicBoolean atomicBoolean, u11 u11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = u11Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    u11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && u11Var != null) {
                    u11Var.b();
                    break;
                }
                break;
        }
    }
}
