// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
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
