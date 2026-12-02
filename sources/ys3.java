// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ys3(qic qicVar, ArrayList arrayList, byte b) {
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
