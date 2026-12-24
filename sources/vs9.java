// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ kyc c;

    public /* synthetic */ vs9(ygb ygbVar, boolean[] zArr, kyc kycVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = kycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && kycVar != null) {
                    zArr[0] = true;
                    kycVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && kycVar != null) {
                    zArr[0] = true;
                    kycVar.a(Boolean.TRUE);
                }
                cn.h3(new hz6((byte) 18), 220L);
                break;
            default:
                if (!zArr[0] && kycVar != null) {
                    kycVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vs9(byte b, kyc kycVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = kycVar;
    }
}
