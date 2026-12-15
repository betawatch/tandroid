// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xt3(cnc cncVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(arrayList);
                break;
            default:
                if (cncVar != null) {
                    cncVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
