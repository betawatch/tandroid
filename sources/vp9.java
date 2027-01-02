// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp9 b;

    public /* synthetic */ vp9(zp9 zp9Var, byte b) {
        this.a = b;
        this.b = zp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zp9 zp9Var = this.b;
        switch (b) {
            case 0:
                ir9 ir9Var = zp9Var.Y;
                if (ir9Var != null && zp9Var.a0) {
                    zp9Var.a0 = false;
                    z01 z01Var = ir9Var.e;
                    Objects.requireNonNull(z01Var);
                    ir9Var.b.post(new i01(z01Var, (byte) 7));
                    break;
                } else if (!zp9Var.w && zp9Var.S != null && ir9Var == null) {
                    zp9Var.Y = new ir9(zp9Var.e, zp9Var.f, zp9Var.k(), new vm7(zp9Var, (byte) 18));
                    jr9 jr9Var = new jr9();
                    zp9Var.Z = jr9Var;
                    xp9 xp9Var = zp9Var.T;
                    if (xp9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = jr9Var.a;
                        if (!copyOnWriteArrayList.contains(xp9Var)) {
                            copyOnWriteArrayList.add(xp9Var);
                        }
                    }
                    zp9Var.Y.l(zp9Var.Z, null);
                    ir9 ir9Var2 = zp9Var.Y;
                    float f = zp9Var.K;
                    ir9Var2.getClass();
                    ir9Var2.b.post(new tu(ir9Var2, f, (byte) 6));
                    zp9Var.Y.k(a.o());
                    ir9 ir9Var3 = zp9Var.Y;
                    ir9Var3.getClass();
                    ir9Var3.b.post(new dq9(ir9Var3, (byte) 3));
                    break;
                }
                break;
            case 1:
                zp9Var.C(true);
                break;
            default:
                zp9Var.C(true);
                break;
        }
    }
}
