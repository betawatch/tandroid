// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ shc c;

    public /* synthetic */ wf9(i2b i2bVar, boolean[] zArr, shc shcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && shcVar != null) {
                    zArr[0] = true;
                    shcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && shcVar != null) {
                    zArr[0] = true;
                    shcVar.a(Boolean.TRUE);
                }
                gl.e3(new xj6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && shcVar != null) {
                    shcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wf9(byte b, shc shcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = shcVar;
    }
}
