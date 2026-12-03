// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ vc1(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                ehbVar.n();
                break;
            case 1:
                ehbVar.K0 = false;
                ehbVar.L0 = TLObject.FLAG_31;
                ehbVar.invalidate();
                ehbVar.S0.setVisibility(0);
                ehbVar.T0.setVisibility(0);
                break;
            default:
                ohb ohbVar = ehbVar.S1;
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.P = false;
                    dhbVar.b();
                    dhb dhbVar2 = ohbVar.Y0;
                    dhbVar2.m(0L);
                    hyb hybVar = dhbVar2.G;
                    if (hybVar != null) {
                        hybVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
