// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
