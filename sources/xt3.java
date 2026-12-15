// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xt3(zmc zmcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(arrayList);
                break;
            default:
                if (zmcVar != null) {
                    zmcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
