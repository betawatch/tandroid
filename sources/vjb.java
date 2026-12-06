// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vjb extends dn5 {
    public final /* synthetic */ dkb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjb(dkb dkbVar, Context context) {
        super(context);
        this.a = dkbVar;
    }

    @Override // dn5, android.view.View
    public final void invalidate() {
        super.invalidate();
        f40 f40Var = this.a.G0;
        if (f40Var != null) {
            f40Var.m();
        }
    }
}
