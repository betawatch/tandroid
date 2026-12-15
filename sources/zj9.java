// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ zj9(a7b a7bVar, boolean[] zArr, qmc qmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qmcVar != null) {
                    zArr[0] = true;
                    qmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && qmcVar != null) {
                    zArr[0] = true;
                    qmcVar.a(Boolean.TRUE);
                }
                bm.g3(new in6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && qmcVar != null) {
                    qmcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zj9(byte b, qmc qmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qmcVar;
    }
}
