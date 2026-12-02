// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;

    public /* synthetic */ yka(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        vba vbaVar;
        byte b = this.a;
        foa foaVar = this.b;
        yab yabVar = (yab) obj;
        switch (b) {
            case 0:
                foaVar.getClass();
                vbaVar = new vba(foaVar, yabVar, (byte) 10);
                break;
            default:
                int[] iArr = foa.t2;
                vbaVar = new vba(foaVar, yabVar, (byte) 10);
                break;
        }
        gl.e3(vbaVar, 100L);
    }
}
