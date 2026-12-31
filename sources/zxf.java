// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyf b;

    public /* synthetic */ zxf(dyf dyfVar, byte b) {
        this.a = b;
        this.b = dyfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyf dyfVar = this.b;
        switch (b) {
            case 0:
                kg2 kg2Var = dyfVar.a;
                if (kg2Var.getParent() instanceof View) {
                    ((View) kg2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dyfVar.v();
                break;
        }
    }
}
