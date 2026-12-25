// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vvf implements cvf {
    public final kf6 a;
    public final luf b;

    public vvf(Context context, luf lufVar) {
        this.b = lufVar;
        r81 r81Var = r81.e;
        fpc.b(context);
        dpc c = fpc.a().c(r81Var);
        if (r81.d.contains(new pa4("json"))) {
            new kf6(new opf(c, (byte) 4));
        }
        this.a = new kf6(new opf(c, (byte) 5));
    }

    @Override // cvf
    public final void a(tz tzVar) {
        this.b.getClass();
        ((epc) this.a.get()).a(tzVar.b ? jc0.a(tzVar.l()) : new jc0(null, tzVar.l(), v29.b, null), new qac((byte) 10));
    }
}
