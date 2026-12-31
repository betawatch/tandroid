// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eeb b;

    public /* synthetic */ vc1(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eeb eebVar = this.b;
        switch (b) {
            case 0:
                eebVar.n();
                break;
            case 1:
                eebVar.N0 = false;
                eebVar.O0 = TLObject.FLAG_31;
                eebVar.invalidate();
                eebVar.V0.setVisibility(0);
                eebVar.W0.setVisibility(0);
                break;
            default:
                neb nebVar = eebVar.V1;
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.S = false;
                    debVar.b();
                    deb debVar2 = nebVar.b1;
                    debVar2.m(0L);
                    oze ozeVar = debVar2.J;
                    if (ozeVar != null) {
                        ozeVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
