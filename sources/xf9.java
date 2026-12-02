// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
