// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cxc c;

    public /* synthetic */ vr9(zfb zfbVar, boolean[] zArr, cxc cxcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cxcVar != null) {
                    zArr[0] = true;
                    cxcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && cxcVar != null) {
                    zArr[0] = true;
                    cxcVar.a(Boolean.TRUE);
                }
                cn.h3(new sy6((byte) 18), 220L);
                break;
            default:
                if (!zArr[0] && cxcVar != null) {
                    cxcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vr9(byte b, cxc cxcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cxcVar;
    }
}
