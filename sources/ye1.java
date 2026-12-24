// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ye1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jvb b;

    public /* synthetic */ ye1(jvb jvbVar, byte b) {
        this.a = b;
        this.b = jvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jvb jvbVar = this.b;
        switch (b) {
            case 0:
                jvbVar.n();
                break;
            case 1:
                jvbVar.N0 = false;
                jvbVar.O0 = TLObject.FLAG_31;
                jvbVar.invalidate();
                jvbVar.V0.setVisibility(0);
                jvbVar.W0.setVisibility(0);
                break;
            default:
                svb svbVar = jvbVar.V1;
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.S = false;
                    ivbVar.b();
                    ivb ivbVar2 = svbVar.b1;
                    ivbVar2.m(0L);
                    kdc kdcVar = ivbVar2.J;
                    if (kdcVar != null) {
                        kdcVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
