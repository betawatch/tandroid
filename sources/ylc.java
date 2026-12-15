// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ylc implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dmc b;

    public /* synthetic */ ylc(dmc dmcVar, byte b) {
        this.a = b;
        this.b = dmcVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        dmc dmcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                dmcVar.dismiss();
                break;
            default:
                dmcVar.e2 = (String) obj;
                dua duaVar = dmcVar.l2;
                bm.r(duaVar);
                bm.g3(duaVar, 350L);
                break;
        }
    }
}
