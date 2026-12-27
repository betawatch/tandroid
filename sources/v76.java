// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class v76 {
    public static final /* synthetic */ z96[] d;
    public final String a;
    public final ThreadLocal b;
    public final v09 c;

    static {
        vd9 vd9Var = new vd9(qc1.NO_RECEIVER, v76.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        cq9.a.getClass();
        d = new z96[]{vd9Var};
    }

    public v76(Context context, String str) {
        v09 v09Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        kc5 kc5Var = new kc5(new w05(this) { // from class: s76
            public final /* synthetic */ v76 b;

            {
                this.b = this;
            }

            @Override // w05
            public final Object invoke(Object obj) {
                byte b2 = b;
                v76 v76Var = this.b;
                switch (b2) {
                    case 0:
                        p23 p23Var = (p23) obj;
                        p23Var.getClass();
                        Log.w(cq9.a(v76.class).b(), "CorruptionException in " + v76Var.a + " DataStore running in process " + Process.myPid(), p23Var);
                        return new mx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = v76Var.a;
                        LinkedHashSet linkedHashSet = c2b.a;
                        linkedHashSet.getClass();
                        return cq2.a(new a2b(context2, str2, d2b.a, new tc3(linkedHashSet, null, (byte) 3), new b2b(3, null)));
                }
            }
        }, (byte) 25);
        final byte b2 = 1;
        w05 w05Var = new w05(this) { // from class: s76
            public final /* synthetic */ v76 b;

            {
                this.b = this;
            }

            @Override // w05
            public final Object invoke(Object obj) {
                byte b22 = b2;
                v76 v76Var = this.b;
                switch (b22) {
                    case 0:
                        p23 p23Var = (p23) obj;
                        p23Var.getClass();
                        Log.w(cq9.a(v76.class).b(), "CorruptionException in " + v76Var.a + " DataStore running in process " + Process.myPid(), p23Var);
                        return new mx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = v76Var.a;
                        LinkedHashSet linkedHashSet = c2b.a;
                        linkedHashSet.getClass();
                        return cq2.a(new a2b(context2, str2, d2b.a, new tc3(linkedHashSet, null, (byte) 3), new b2b(3, null)));
                }
            }
        };
        di3 di3Var = rv3.a;
        ch3 ch3Var = ch3.c;
        nzb nzbVar = new nzb();
        ch3Var.getClass();
        n13 a = fng.a(fmg.c(ch3Var, nzbVar));
        gf6 gf6Var = new gf6(str, kc5Var, w05Var, a);
        d[0].getClass();
        v09 v09Var2 = (v09) gf6Var.c;
        if (v09Var2 == null) {
            synchronized (gf6Var.b) {
                if (((v09) gf6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) w05Var.invoke(applicationContext);
                    w09 w09Var = new w09((byte) 0, applicationContext, gf6Var);
                    gf6Var.c = new v09(new v09(new ld3(new ol4(vqh.d, ml4.c, new nl4(w09Var, (byte) 2)), cq2.a(new hl1(list, null, (byte) 3)), kc5Var, a)));
                }
                v09Var = (v09) gf6Var.c;
                v09Var.getClass();
            }
            v09Var2 = v09Var;
        }
        this.c = v09Var2;
    }

    public final void a(w05 w05Var) {
    }

    public final Object b(x09 x09Var, Long l) {
        x09Var.getClass();
        return h2g.a(new t76(this, x09Var, l, null, (byte) 0));
    }
}
