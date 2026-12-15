// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ wt3(xmc xmcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(arrayList);
                break;
            default:
                if (xmcVar != null) {
                    xmcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
