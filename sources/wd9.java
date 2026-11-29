// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rfc c;

    public /* synthetic */ wd9(e0b e0bVar, boolean[] zArr, rfc rfcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && rfcVar != null) {
                    zArr[0] = true;
                    rfcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && rfcVar != null) {
                    zArr[0] = true;
                    rfcVar.a(Boolean.TRUE);
                }
                hm.d3(new qi6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && rfcVar != null) {
                    rfcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wd9(byte b, rfc rfcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = rfcVar;
    }
}
