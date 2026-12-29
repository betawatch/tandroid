// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wua implements ubf {
    public final /* synthetic */ yua a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wua(yua yuaVar, ubf ubfVar, long j, boolean z) {
        this.a = yuaVar;
        this.b = ubfVar;
        this.c = j;
        this.d = z;
    }

    @Override // ubf
    public final void a(Object obj) {
        rrc rrcVar;
        yua yuaVar = this.a;
        ubf ubfVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            yuaVar.l(2, ubfVar);
            return;
        }
        f7d f7dVar = yuaVar.c;
        if (!yuaVar.a && !yuaVar.p() && (f7dVar == null || ((rrcVar = f7dVar.prompt) != rrc.a && rrcVar != rrc.b))) {
            yuaVar.l(0, ubfVar);
            return;
        }
        boolean z2 = true;
        if (f7dVar != null && f7dVar.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = nu8.o(j, "verify: report ", " not taken, last_seq ");
            o.append(f7dVar != null ? f7dVar.last_seq : 0L);
            yuaVar.v(o.toString());
            long d = yuaVar.d("recovery", true);
            if (d == 0) {
                yuaVar.l(2, ubfVar);
                return;
            } else {
                yuaVar.K = d;
                yuaVar.L = new wua(yuaVar, ubfVar, d, z2);
                return;
            }
        }
        yuaVar.l(i, ubfVar);
    }
}
