// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
