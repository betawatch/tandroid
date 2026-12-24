// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;

    public /* synthetic */ wb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = ec2Var.n;
                p5b p5bVar = (p5b) atomicReference.get();
                if (p5bVar != null) {
                    ec2Var.removeView(p5bVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = ec2Var.w;
                p5b p5bVar2 = (p5b) atomicReference2.get();
                if (p5bVar2 != null) {
                    ec2Var.removeView(p5bVar2);
                    atomicReference2.set(null);
                    if (!ec2Var.b) {
                        ec2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                ec2Var.n0 = false;
                ec2Var.l0.c(false);
                if (ec2Var.a()) {
                    ec2Var.f();
                    break;
                }
                break;
        }
    }
}
