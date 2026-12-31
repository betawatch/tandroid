// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z47 implements Runnable {
    public final /* synthetic */ iqb a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ bm6 e;
    public final /* synthetic */ gg7 f;
    public final /* synthetic */ d57 h;

    public z47(d57 d57Var, iqb iqbVar, String str, long j, ArrayList arrayList, bm6 bm6Var, gg7 gg7Var) {
        this.h = d57Var;
        this.a = iqbVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = bm6Var;
        this.f = gg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d57 d57Var = this.h;
        if (d57Var.I != this) {
            return;
        }
        w2e w2eVar = new w2e();
        w2eVar.channel = gg7.k1(this.a);
        w2eVar.limit = 20;
        w2eVar.offset = 0;
        gqb gqbVar = new gqb();
        int i = gqbVar.flags;
        gqbVar.flags = i | 1;
        gqbVar.q = this.b;
        long j = this.c;
        if (j != 0) {
            gqbVar.flags = i | 3;
            gqbVar.top_msg_id = (int) j;
        }
        w2eVar.filter = gqbVar;
        int i2 = d57Var.m0 + 1;
        d57Var.m0 = i2;
        d57Var.n0 = ConnectionsManager.getInstance(d57Var.f).sendRequest(w2eVar, new kv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
