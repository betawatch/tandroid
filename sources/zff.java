// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zff implements gff {
    public final f66 a;
    public final qef b;

    public zff(Context context, qef qefVar) {
        this.b = qefVar;
        o61 o61Var = o61.e;
        gbc.b(context);
        ebc c = gbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new f66(new s9f(c, (byte) 4));
        }
        this.a = new f66(new s9f(c, (byte) 5));
    }

    @Override // gff
    public final void a(dy dyVar) {
        this.b.getClass();
        ((fbc) this.a.get()).a(dyVar.b ? ma0.a(dyVar.k()) : new ma0(null, dyVar.k(), wr8.b, null), new knb((byte) 20));
    }
}
