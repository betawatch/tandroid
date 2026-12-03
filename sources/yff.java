// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yff implements fff {
    public final g66 a;
    public final pef b;

    public yff(Context context, pef pefVar) {
        this.b = pefVar;
        p61 p61Var = p61.e;
        gbc.b(context);
        ebc c = gbc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new g66(new r9f(c, (byte) 4));
        }
        this.a = new g66(new r9f(c, (byte) 5));
    }

    @Override // fff
    public final void a(ey eyVar) {
        this.b.getClass();
        ((fbc) this.a.get()).a(eyVar.b ? na0.a(eyVar.l()) : new na0(null, eyVar.l(), wr8.b, null), new knb((byte) 20));
    }
}
