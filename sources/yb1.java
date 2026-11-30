// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb1 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdb b;

    public /* synthetic */ yb1(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        zdb zdbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zdbVar.setPeriod(num.intValue());
                gfc gfcVar = zdbVar.B1;
                if (gfcVar != null) {
                    gfcVar.a(num);
                    break;
                }
                break;
            default:
                gfc gfcVar2 = zdbVar.C1;
                if (gfcVar2 != null) {
                    gfcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
