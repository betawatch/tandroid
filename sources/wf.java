// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ long c;

    public /* synthetic */ wf(rfc rfcVar, long j, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(Long.valueOf(j));
                break;
            default:
                rfcVar.a(Long.valueOf(j));
                break;
        }
    }
}
