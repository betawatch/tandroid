// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zs3(qic qicVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(arrayList);
                break;
            default:
                if (qicVar != null) {
                    qicVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
