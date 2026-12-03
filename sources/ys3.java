// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
