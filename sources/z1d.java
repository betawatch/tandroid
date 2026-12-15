// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z1d implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2d b;

    public /* synthetic */ z1d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.c.setScaleX(f);
                f2dVar.c.setScaleY(f);
                break;
            default:
                f2dVar.Q = f2;
                break;
        }
    }
}
