// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ zxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // su3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.c.setScaleX(f);
                fycVar.c.setScaleY(f);
                break;
            default:
                fycVar.Q = f2;
                break;
        }
    }
}
