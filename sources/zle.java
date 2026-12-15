// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zle {
    public static final cl6 i = new cl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final hja a;
    public final std b;
    public final kmd c;
    public Long e;
    public qfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public zle(Context context, qe4 qe4Var, hja hjaVar, std stdVar, kmd kmdVar) {
        this.a = hjaVar;
        this.b = stdVar;
        this.c = kmdVar;
    }

    public final void a(final rjf rjfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: qee
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ya0 ya0Var;
                qfc qfcVar;
                pjf n = rjf.n(rjfVar);
                zle zleVar = zle.this;
                String str = zleVar.d;
                n.c();
                rjf.v((rjf) n.b, str);
                n.c();
                rjf.w((rjf) n.b, str);
                Long l = zleVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    rjf.x((rjf) n.b, longValue);
                }
                rjf rjfVar2 = (rjf) n.a();
                byte b = zleVar.h;
                int i3 = b - 1;
                ya0 ya0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ya0Var = new ya0(Integer.valueOf(s - 1), rjfVar2, nv8.a, null);
                    }
                    zle.i.b("analytics event: %s", ya0Var2);
                    l7f.h(ya0Var2);
                    qfcVar = zleVar.g;
                    if (qfcVar == null) {
                        qfcVar.a(ya0Var2, new pfc((byte) 0));
                        return;
                    }
                    return;
                }
                ya0Var = new ya0(Integer.valueOf(s - 1), rjfVar2, nv8.b, null);
                ya0Var2 = ya0Var;
                zle.i.b("analytics event: %s", ya0Var2);
                l7f.h(ya0Var2);
                qfcVar = zleVar.g;
                if (qfcVar == null) {
                }
            }
        });
    }
}
