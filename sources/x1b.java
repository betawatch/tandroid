// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x1b implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ x1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.X1();
                break;
            case 1:
                wrf.Y0(v4bVar.a, v4bVar.K0, v4bVar.getContext());
                break;
            default:
                v4bVar.X1();
                break;
        }
    }
}
