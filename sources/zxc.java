// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
