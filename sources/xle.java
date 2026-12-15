// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xle {
    public static final bl6 i = new bl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gja a;
    public final qtd b;
    public final imd c;
    public Long e;
    public ofc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public xle(Context context, pe4 pe4Var, gja gjaVar, qtd qtdVar, imd imdVar) {
        this.a = gjaVar;
        this.b = qtdVar;
        this.c = imdVar;
    }

    public final void a(final pjf pjfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: oee
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ya0 ya0Var;
                ofc ofcVar;
                njf n = pjf.n(pjfVar);
                xle xleVar = xle.this;
                String str = xleVar.d;
                n.c();
                pjf.v((pjf) n.b, str);
                n.c();
                pjf.w((pjf) n.b, str);
                Long l = xleVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    pjf.x((pjf) n.b, longValue);
                }
                pjf pjfVar2 = (pjf) n.a();
                byte b = xleVar.h;
                int i3 = b - 1;
                ya0 ya0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ya0Var = new ya0(Integer.valueOf(s - 1), pjfVar2, mv8.a, null);
                    }
                    xle.i.b("analytics event: %s", ya0Var2);
                    j7f.h(ya0Var2);
                    ofcVar = xleVar.g;
                    if (ofcVar == null) {
                        ofcVar.a(ya0Var2, new nfc((byte) 0));
                        return;
                    }
                    return;
                }
                ya0Var = new ya0(Integer.valueOf(s - 1), pjfVar2, mv8.b, null);
                ya0Var2 = ya0Var;
                xle.i.b("analytics event: %s", ya0Var2);
                j7f.h(ya0Var2);
                ofcVar = xleVar.g;
                if (ofcVar == null) {
                }
            }
        });
    }
}
