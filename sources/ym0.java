// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ x01 c;

    public /* synthetic */ ym0(AtomicBoolean atomicBoolean, x01 x01Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = x01Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        x01 x01Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    x01Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && x01Var != null) {
                    x01Var.b();
                    break;
                }
                break;
        }
    }
}
