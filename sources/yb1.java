// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb1 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfb b;

    public /* synthetic */ yb1(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        gfb gfbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                gfbVar.setPeriod(num.intValue());
                ngc ngcVar = gfbVar.B1;
                if (ngcVar != null) {
                    ngcVar.a(num);
                    break;
                }
                break;
            default:
                ngc ngcVar2 = gfbVar.C1;
                if (ngcVar2 != null) {
                    ngcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
