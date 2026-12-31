// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class y8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ y8a(hba hbaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().w3(arrayList, j);
                break;
            case 1:
                hbaVar.getMessagesController().w3(arrayList, j);
                break;
            default:
                hbaVar.getMessagesController().w3(arrayList, j);
                break;
        }
    }
}
