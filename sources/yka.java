// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
