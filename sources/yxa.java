// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ yxa(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.r = false;
                zxaVar.invalidate();
                zxaVar.a();
                zxaVar.c();
                break;
            case 1:
                zxaVar.invalidate();
                break;
            default:
                zxaVar.setMessageCell(null);
                ArrayList arrayList = zxaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((j49) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
