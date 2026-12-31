// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ zl3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.c = false;
                am3Var.b.run();
                ArrayList arrayList = am3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - am3Var.f > 3600000) {
                    arrayList.clear();
                    am3Var.e = false;
                    am3Var.g = null;
                    am3Var.a();
                    break;
                }
                break;
            default:
                am3Var.i = false;
                break;
        }
    }
}
