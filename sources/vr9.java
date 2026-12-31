// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr9 b;

    public /* synthetic */ vr9(zr9 zr9Var, byte b) {
        this.a = b;
        this.b = zr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                if (zr9Var.W0) {
                    try {
                        if (zr9Var.Z == null) {
                            zr9Var.Z = new y76();
                        }
                        if (zr9Var.p && zr9Var.Y == null) {
                            zr9Var.Y = new ks9();
                        }
                        if (zr9Var.a0 == null) {
                            zr9Var.a0 = new vt9();
                            break;
                        }
                    } catch (RuntimeException e) {
                        zr9Var.z(e);
                        return;
                    }
                }
                break;
            case 1:
                zr9Var.j();
                break;
            case 2:
                zr9Var.L1 = 0L;
                zr9Var.I();
                break;
            case 3:
                zr9Var.j2 = false;
                if (zr9Var.W0) {
                    if (zr9Var.N0 && zr9Var.z0 != 0) {
                        zr9Var.j();
                        break;
                    } else if (zr9Var.d0 != 0) {
                        zr9Var.g();
                        zr9Var.s();
                        break;
                    }
                }
                break;
            case 4:
                zr9Var.I();
                break;
            default:
                if (zr9Var.z0 != 0) {
                    zr9Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
