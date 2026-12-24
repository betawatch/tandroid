// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vye {
    public static final sr6 i = new sr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final xsa a;
    public final p6e b;
    public final kzd c;
    public Long e;
    public nqc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public vye(Context context, hj4 hj4Var, xsa xsaVar, p6e p6eVar, kzd kzdVar) {
        this.a = xsaVar;
        this.b = p6eVar;
        this.c = kzdVar;
    }

    public final void a(final mwf mwfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: nre
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                jc0 jc0Var;
                nqc nqcVar;
                kwf n = mwf.n(mwfVar);
                vye vyeVar = vye.this;
                String str = vyeVar.d;
                n.c();
                mwf.v((mwf) n.b, str);
                n.c();
                mwf.w((mwf) n.b, str);
                Long l = vyeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    mwf.x((mwf) n.b, longValue);
                }
                mwf mwfVar2 = (mwf) n.a();
                byte b = vyeVar.h;
                int i3 = b - 1;
                jc0 jc0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        jc0Var = new jc0(Integer.valueOf(s - 1), mwfVar2, v39.a, null);
                    }
                    vye.i.b("analytics event: %s", jc0Var2);
                    zkf.h(jc0Var2);
                    nqcVar = vyeVar.g;
                    if (nqcVar == null) {
                        nqcVar.a(jc0Var2, new w5c((byte) 12));
                        return;
                    }
                    return;
                }
                jc0Var = new jc0(Integer.valueOf(s - 1), mwfVar2, v39.b, null);
                jc0Var2 = jc0Var;
                vye.i.b("analytics event: %s", jc0Var2);
                zkf.h(jc0Var2);
                nqcVar = vyeVar.g;
                if (nqcVar == null) {
                }
            }
        });
    }
}
