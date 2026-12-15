// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zdf implements vcf {
    public final v86 a;
    public final nbf b;

    public zdf(Context context, nbf nbfVar) {
        this.b = nbfVar;
        c71 c71Var = c71.e;
        ifc.b(context);
        ffc c = ifc.a().c(c71Var);
        if (c71.d.contains(new l64("json"))) {
            new v86(new pdf(c, (byte) 0));
        }
        this.a = new v86(new pdf(c, (byte) 1));
    }

    @Override // vcf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((hfc) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), jv8.b, null), new gfc((byte) 0));
    }
}
