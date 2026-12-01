// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vhc c;

    public /* synthetic */ xf9(j2b j2bVar, boolean[] zArr, vhc vhcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && vhcVar != null) {
                    zArr[0] = true;
                    vhcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && vhcVar != null) {
                    zArr[0] = true;
                    vhcVar.a(Boolean.TRUE);
                }
                gl.e3(new wj6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && vhcVar != null) {
                    vhcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xf9(byte b, vhc vhcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = vhcVar;
    }
}
