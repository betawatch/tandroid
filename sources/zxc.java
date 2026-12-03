// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ zxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // tu3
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
