// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zqd implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ zqd(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        f2f f2fVar = (f2f) obj;
        switch (b) {
            case 0:
                if (f2fVar != null && z && ord.vm.add(str)) {
                    nrd nrdVar = ord.I;
                    mrd i = nrdVar != null ? nrdVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        ord.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (f2fVar != null && z && ord.vm.add(str)) {
                    nrd nrdVar2 = ord.I;
                    jrd jrdVar = nrdVar2 != null ? nrdVar2.m0 : null;
                    if (jrdVar != null && str.equals(jrdVar.c)) {
                        ord.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
