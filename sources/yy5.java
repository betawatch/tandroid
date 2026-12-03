// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yy5 {
    public static final /* synthetic */ d16[] d;
    public final String a;
    public final ThreadLocal b;
    public final dp8 c;

    static {
        r19 r19Var = new r19(ta1.NO_RECEIVER, yy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ce9.a.getClass();
        d = new d16[]{r19Var};
    }

    public yy5(Context context, String str) {
        dp8 dp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        gw8 gw8Var = new gw8((Object) new nu4(this) { // from class: vy5
            public final /* synthetic */ yy5 b;

            {
                this.b = this;
            }

            @Override // nu4
            public final Object invoke(Object obj) {
                byte b2 = b;
                yy5 yy5Var = this.b;
                switch (b2) {
                    case 0:
                        xz2 xz2Var = (xz2) obj;
                        xz2Var.getClass();
                        Log.w(ce9.a(yy5.class).b(), "CorruptionException in " + yy5Var.a + " DataStore running in process " + Process.myPid(), xz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = yy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return ln2.a(new dpa(context2, str2, gpa.a, new w93(linkedHashSet, null, (byte) 3), new epa(3, null)));
                }
            }
        }, (byte) 5);
        final byte b2 = 1;
        nu4 nu4Var = new nu4(this) { // from class: vy5
            public final /* synthetic */ yy5 b;

            {
                this.b = this;
            }

            @Override // nu4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                yy5 yy5Var = this.b;
                switch (b22) {
                    case 0:
                        xz2 xz2Var = (xz2) obj;
                        xz2Var.getClass();
                        Log.w(ce9.a(yy5.class).b(), "CorruptionException in " + yy5Var.a + " DataStore running in process " + Process.myPid(), xz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = yy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return ln2.a(new dpa(context2, str2, gpa.a, new w93(linkedHashSet, null, (byte) 3), new epa(3, null)));
                }
            }
        };
        qe3 qe3Var = dr3.a;
        qd3 qd3Var = qd3.c;
        hlb hlbVar = new hlb();
        qd3Var.getClass();
        vy2 a = hle.a(jke.c(qd3Var, hlbVar));
        h66 h66Var = new h66(str, gw8Var, nu4Var, a);
        d[0].getClass();
        dp8 dp8Var2 = (dp8) h66Var.c;
        if (dp8Var2 == null) {
            synchronized (h66Var.b) {
                if (((dp8) h66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) nu4Var.invoke(applicationContext);
                    ep8 ep8Var = new ep8((byte) 0, applicationContext, h66Var);
                    h66Var.c = new dp8(new dp8(new oa3(new vf4(lpf.d, tf4.c, new uf4(ep8Var, (byte) 2)), ln2.a(new kj1(list, null, (byte) 3)), gw8Var, a)));
                }
                dp8Var = (dp8) h66Var.c;
                dp8Var.getClass();
            }
            dp8Var2 = dp8Var;
        }
        this.c = dp8Var2;
    }

    public final void a(nu4 nu4Var) {
    }

    public final Object b(fp8 fp8Var, Long l) {
        fp8Var.getClass();
        return e1e.a(new wy5(this, fp8Var, l, null, (byte) 0));
    }
}
