// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdb b;

    public /* synthetic */ xb1(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zdb zdbVar = this.b;
        switch (b) {
            case 0:
                zdbVar.n();
                break;
            case 1:
                zdbVar.K0 = false;
                zdbVar.L0 = TLObject.FLAG_31;
                zdbVar.invalidate();
                zdbVar.S0.setVisibility(0);
                zdbVar.T0.setVisibility(0);
                break;
            default:
                jeb jebVar = zdbVar.S1;
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.P = false;
                    ydbVar.b();
                    ydb ydbVar2 = jebVar.Y0;
                    ydbVar2.m(0L);
                    avb avbVar = ydbVar2.G;
                    if (avbVar != null) {
                        avbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
