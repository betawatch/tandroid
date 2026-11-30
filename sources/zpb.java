// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpb implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ zpb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        vxc vxcVar = (vxc) obj;
        switch (b) {
            case 0:
                if (vxcVar != null && z && pqb.Dm.add(str)) {
                    oqb oqbVar = pqb.I;
                    nqb i = oqbVar != null ? oqbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        pqb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (vxcVar != null && z && pqb.Dm.add(str)) {
                    oqb oqbVar2 = pqb.I;
                    jqb jqbVar = oqbVar2 != null ? oqbVar2.j0 : null;
                    if (jqbVar != null && str.equals(jqbVar.c)) {
                        pqb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
