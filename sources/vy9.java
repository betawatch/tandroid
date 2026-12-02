// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy9 b;

    public /* synthetic */ vy9(xy9 xy9Var, byte b) {
        this.a = b;
        this.b = xy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xy9 xy9Var = this.b;
        switch (b) {
            case 0:
                xy9Var.o = false;
                xy9Var.l = false;
                break;
            case 1:
                xy9Var.o = false;
                break;
            case 2:
                xy9Var.k();
                break;
            case 3:
                xy9Var.g(false);
                break;
            default:
                if (!xy9Var.o) {
                    xy9Var.o = true;
                    ArrayList arrayList = new ArrayList(xy9Var.j);
                    pj7 a0 = pj7.a0(xy9Var.a);
                    a0.a.c(new is9((Object) xy9Var, (Object) a0, (Object) arrayList, (byte) 7));
                    break;
                }
                break;
        }
    }
}
