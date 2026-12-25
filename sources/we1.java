// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class we1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kub b;

    public /* synthetic */ we1(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kub kubVar = this.b;
        switch (b) {
            case 0:
                kubVar.n();
                break;
            case 1:
                kubVar.N0 = false;
                kubVar.O0 = TLObject.FLAG_31;
                kubVar.invalidate();
                kubVar.V0.setVisibility(0);
                kubVar.W0.setVisibility(0);
                break;
            default:
                uub uubVar = kubVar.V1;
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.S = false;
                    jubVar.b();
                    jub jubVar2 = uubVar.b1;
                    jubVar2.m(0L);
                    acc accVar = jubVar2.J;
                    if (accVar != null) {
                        accVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
