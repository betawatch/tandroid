// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy7 implements Runnable {
    public final /* synthetic */ yua H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nxc c;
    public final /* synthetic */ long d;
    public final /* synthetic */ wue e;
    public final /* synthetic */ yjf f;
    public final /* synthetic */ j41 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ nv8 y;

    public /* synthetic */ wy7(Context context, int i, nxc nxcVar, long j, wue wueVar, yjf yjfVar, j41 j41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = nxcVar;
        this.d = j;
        this.e = wueVar;
        this.f = yjfVar;
        this.h = j41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = nv8Var;
        this.H = yuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        wue wueVar = this.e;
        yjf yjfVar = this.f;
        j41 j41Var = this.h;
        cz7 cz7Var = new cz7(context, i, j, tL_textWithEntities, z, wueVar, yjfVar, j41Var, this.w, this.x, this.y, this.H);
        nxc nxcVar = this.c;
        Boolean valueOf = Boolean.valueOf(nxcVar.fixed_sale);
        yjfVar.a(Boolean.TRUE);
        nie nieVar = new nie();
        nieVar.slug = nxcVar.slug;
        ConnectionsManager.getInstance(i).sendRequest(nieVar, new j65(yjfVar, i, context, wueVar, j41Var, valueOf, this.d, cz7Var));
    }
}
