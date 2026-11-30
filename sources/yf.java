// default package

import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ yf(gfc gfcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(hashMap);
                break;
            default:
                gfcVar.a(hashMap);
                break;
        }
    }
}
