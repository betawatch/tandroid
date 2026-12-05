// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vcc {
    public static volatile t73 e;
    public final el2 a;
    public final el2 b;
    public final qe3 c;
    public final za0 d;

    public vcc(el2 el2Var, el2 el2Var2, qe3 qe3Var, za0 za0Var, ofa ofaVar) {
        this.a = el2Var;
        this.b = el2Var2;
        this.c = qe3Var;
        this.d = za0Var;
        ((Executor) ofaVar.a).execute(new i5d(ofaVar, (byte) 9));
    }

    public static vcc a() {
        t73 t73Var = e;
        if (t73Var != null) {
            return (vcc) t73Var.f.get();
        }
        xob.c("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (vcc.class) {
                if (e == null) {
                    uk0 uk0Var = new uk0();
                    context.getClass();
                    uk0Var.a = context;
                    e = uk0Var.b();
                }
            }
        }
    }

    public final scc c(p61 p61Var) {
        byte[] bytes;
        Set unmodifiableSet = xq8.A(p61Var) ? DesugarCollections.unmodifiableSet(p61.d) : Collections.singleton(new r54("proto"));
        z17 a = rb0.a();
        p61Var.getClass();
        a.b = "cct";
        String str = p61Var.a;
        String str2 = p61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = tg4.r("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new scc(unmodifiableSet, a.v(), this);
    }
}
