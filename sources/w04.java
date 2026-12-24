// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x04 b;

    public /* synthetic */ w04(x04 x04Var, byte b) {
        this.a = b;
        this.b = x04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        x04 x04Var = this.b;
        switch (b) {
            case 0:
                x04Var.post(new w04(x04Var, b2));
                break;
            case 1:
                x04Var.h();
                x04Var.d();
                break;
            case 2:
                x04Var.y = false;
                x04Var.d = false;
                x04Var.h();
                ArrayList arrayList = x04Var.a;
                if (!arrayList.isEmpty()) {
                    ((y8b) arrayList.get(0)).q = new w04(x04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(x04Var.getHeight(), 2.0d) + Math.pow(x04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((y8b) obj).j(x04Var.w, x04Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                x04Var.post(new w04(x04Var, (byte) 4));
                break;
            default:
                x04Var.j(false, true);
                break;
        }
    }
}
