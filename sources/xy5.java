// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xy5 {
    public static final /* synthetic */ c16[] d;
    public final String a;
    public final ThreadLocal b;
    public final dp8 c;

    static {
        r19 r19Var = new r19(sa1.NO_RECEIVER, xy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ce9.a.getClass();
        d = new c16[]{r19Var};
    }

    public xy5(Context context, String str) {
        dp8 dp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        gw8 gw8Var = new gw8((Object) new mu4(this) { // from class: uy5
            public final /* synthetic */ xy5 b;

            {
                this.b = this;
            }

            @Override // mu4
            public final Object invoke(Object obj) {
                byte b2 = b;
                xy5 xy5Var = this.b;
                switch (b2) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(ce9.a(xy5.class).b(), "CorruptionException in " + xy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = xy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new dpa(context2, str2, gpa.a, new v93(linkedHashSet, null, (byte) 3), new epa(3, null)));
                }
            }
        }, (byte) 5);
        final byte b2 = 1;
        mu4 mu4Var = new mu4(this) { // from class: uy5
            public final /* synthetic */ xy5 b;

            {
                this.b = this;
            }

            @Override // mu4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                xy5 xy5Var = this.b;
                switch (b22) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(ce9.a(xy5.class).b(), "CorruptionException in " + xy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = xy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new dpa(context2, str2, gpa.a, new v93(linkedHashSet, null, (byte) 3), new epa(3, null)));
                }
            }
        };
        pe3 pe3Var = cr3.a;
        pd3 pd3Var = pd3.c;
        hlb hlbVar = new hlb();
        pd3Var.getClass();
        uy2 a = ile.a(kke.c(pd3Var, hlbVar));
        g66 g66Var = new g66(str, gw8Var, mu4Var, a);
        d[0].getClass();
        dp8 dp8Var2 = (dp8) g66Var.c;
        if (dp8Var2 == null) {
            synchronized (g66Var.b) {
                if (((dp8) g66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) mu4Var.invoke(applicationContext);
                    ep8 ep8Var = new ep8((byte) 0, applicationContext, g66Var);
                    g66Var.c = new dp8(new dp8(new na3(new uf4(mpf.d, sf4.c, new tf4(ep8Var, (byte) 2)), kn2.a(new jj1(list, null, (byte) 3)), gw8Var, a)));
                }
                dp8Var = (dp8) g66Var.c;
                dp8Var.getClass();
            }
            dp8Var2 = dp8Var;
        }
        this.c = dp8Var2;
    }

    public final void a(mu4 mu4Var) {
    }

    public final Object b(fp8 fp8Var, Long l) {
        fp8Var.getClass();
        return f1e.a(new vy5(this, fp8Var, l, null, (byte) 0));
    }
}
