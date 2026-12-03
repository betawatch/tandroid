// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wy5 {
    public static final /* synthetic */ b16[] d;
    public final String a;
    public final ThreadLocal b;
    public final cp8 c;

    static {
        q19 q19Var = new q19(sa1.NO_RECEIVER, wy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        be9.a.getClass();
        d = new b16[]{q19Var};
    }

    public wy5(Context context, String str) {
        cp8 cp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        fw8 fw8Var = new fw8((Object) new lu4(this) { // from class: ty5
            public final /* synthetic */ wy5 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke(Object obj) {
                byte b2 = b;
                wy5 wy5Var = this.b;
                switch (b2) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(be9.a(wy5.class).b(), "CorruptionException in " + wy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new sn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = wy5Var.a;
                        LinkedHashSet linkedHashSet = epa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new cpa(context2, str2, fpa.a, new v93(linkedHashSet, null, (byte) 3), new dpa(3, null)));
                }
            }
        }, (byte) 5);
        final byte b2 = 1;
        lu4 lu4Var = new lu4(this) { // from class: ty5
            public final /* synthetic */ wy5 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                wy5 wy5Var = this.b;
                switch (b22) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(be9.a(wy5.class).b(), "CorruptionException in " + wy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new sn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = wy5Var.a;
                        LinkedHashSet linkedHashSet = epa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new cpa(context2, str2, fpa.a, new v93(linkedHashSet, null, (byte) 3), new dpa(3, null)));
                }
            }
        };
        pe3 pe3Var = cr3.a;
        pd3 pd3Var = pd3.c;
        glb glbVar = new glb();
        pd3Var.getClass();
        uy2 a = hle.a(jke.c(pd3Var, glbVar));
        f66 f66Var = new f66(str, fw8Var, lu4Var, a);
        d[0].getClass();
        cp8 cp8Var2 = (cp8) f66Var.c;
        if (cp8Var2 == null) {
            synchronized (f66Var.b) {
                if (((cp8) f66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) lu4Var.invoke(applicationContext);
                    dp8 dp8Var = new dp8((byte) 0, applicationContext, f66Var);
                    f66Var.c = new cp8(new cp8(new na3(new tf4(lpf.d, rf4.c, new sf4(dp8Var, (byte) 2)), kn2.a(new jj1(list, null, (byte) 3)), fw8Var, a)));
                }
                cp8Var = (cp8) f66Var.c;
                cp8Var.getClass();
            }
            cp8Var2 = cp8Var;
        }
        this.c = cp8Var2;
    }

    public final void a(lu4 lu4Var) {
    }

    public final Object b(ep8 ep8Var, Long l) {
        ep8Var.getClass();
        return e1e.a(new uy5(this, ep8Var, l, null, (byte) 0));
    }
}
