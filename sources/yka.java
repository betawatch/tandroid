// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
