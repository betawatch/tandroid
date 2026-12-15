// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn0 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ wn0(AtomicBoolean atomicBoolean, u11 u11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = u11Var;
    }

    @Override // zmc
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
