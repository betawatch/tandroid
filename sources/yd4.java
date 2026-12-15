// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf b;

    public /* synthetic */ yd4(wf wfVar, byte b) {
        this.a = b;
        this.b = wfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf wfVar = this.b;
        switch (b) {
            case 0:
                ((ge4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                break;
            case 1:
                ((ge4) wfVar.c).a(wfVar.b, -3, (ArrayList) wfVar.d);
                break;
            default:
                ((ge4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                break;
        }
    }
}
