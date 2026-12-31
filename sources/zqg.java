// default package

import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zqg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrg b;

    public /* synthetic */ zqg(nrg nrgVar, byte b) {
        this.a = b;
        this.b = nrgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nrg nrgVar = this.b;
        switch (b) {
            case 0:
                ii6 ii6Var = nrg.i;
                Log.i(ii6Var.a, ii6Var.d("transfer with type = %d has timed out", Integer.valueOf(nrgVar.e)));
                nrgVar.b(101);
                break;
            default:
                y6g y6gVar = new y6g((Object) nrgVar, (byte) 6);
                tda tdaVar = nrgVar.f;
                z6i.h(tdaVar);
                tdaVar.a(y6gVar);
                break;
        }
    }
}
