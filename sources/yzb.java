// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yzb implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ yzb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        i9d i9dVar = (i9d) obj;
        switch (b) {
            case 0:
                if (i9dVar != null && z && p0c.vm.add(str)) {
                    o0c o0cVar = p0c.I;
                    n0c i = o0cVar != null ? o0cVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        p0c.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (i9dVar != null && z && p0c.vm.add(str)) {
                    o0c o0cVar2 = p0c.I;
                    j0c j0cVar = o0cVar2 != null ? o0cVar2.j0 : null;
                    if (j0cVar != null && str.equals(j0cVar.c)) {
                        p0c.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
