// default package

import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zc3 implements vt3 {
    public final tt3 a;
    public qt3 b;
    public boolean c;
    public final /* synthetic */ bd3 d;

    public zc3(bd3 bd3Var, tt3 tt3Var) {
        this.d = bd3Var;
        this.a = tt3Var;
    }

    @Override // vt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        dkc.X(handler, new ge2(this, (byte) 28));
    }
}
