// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class zaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ zaa(cda cdaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().s3(arrayList, j);
                break;
            case 1:
                cdaVar.getMessagesController().s3(arrayList, j);
                break;
            default:
                cdaVar.getMessagesController().s3(arrayList, j);
                break;
        }
    }
}
