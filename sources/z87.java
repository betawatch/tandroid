// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z87 implements Runnable {
    public final /* synthetic */ bxb a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ sp6 e;
    public final /* synthetic */ mk7 f;
    public final /* synthetic */ d97 h;

    public z87(d97 d97Var, bxb bxbVar, String str, long j, ArrayList arrayList, sp6 sp6Var, mk7 mk7Var) {
        this.h = d97Var;
        this.a = bxbVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = sp6Var;
        this.f = mk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d97 d97Var = this.h;
        if (d97Var.I != this) {
            return;
        }
        utd utdVar = new utd();
        utdVar.channel = mk7.k1(this.a);
        utdVar.limit = 20;
        utdVar.offset = 0;
        zwb zwbVar = new zwb();
        int i = zwbVar.flags;
        zwbVar.flags = i | 1;
        zwbVar.q = this.b;
        long j = this.c;
        if (j != 0) {
            zwbVar.flags = i | 3;
            zwbVar.top_msg_id = (int) j;
        }
        utdVar.filter = zwbVar;
        int i2 = d97Var.m0 + 1;
        d97Var.m0 = i2;
        d97Var.n0 = ConnectionsManager.getInstance(d97Var.f).sendRequest(utdVar, new vv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
