// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz7 b;

    public /* synthetic */ xz7(zz7 zz7Var, byte b) {
        this.a = b;
        this.b = zz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz7 zz7Var = this.b;
        switch (b) {
            case 0:
                zz7Var.invalidate();
                zz7Var.b();
                break;
            default:
                ArrayList arrayList = zz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((l79) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
