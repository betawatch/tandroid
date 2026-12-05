// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vub implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ vub(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        c3d c3dVar = (c3d) obj;
        switch (b) {
            case 0:
                if (c3dVar != null && z && lvb.Dm.add(str)) {
                    kvb kvbVar = lvb.I;
                    jvb i = kvbVar != null ? kvbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        lvb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (c3dVar != null && z && lvb.Dm.add(str)) {
                    kvb kvbVar2 = lvb.I;
                    gvb gvbVar = kvbVar2 != null ? kvbVar2.j0 : null;
                    if (gvbVar != null && str.equals(gvbVar.c)) {
                        lvb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
