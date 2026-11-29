// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ww5 {
    public static final /* synthetic */ cz5[] d;
    public final String a;
    public final ThreadLocal b;
    public final jm8 c;

    static {
        wy8 wy8Var = new wy8(ua1.NO_RECEIVER, ww5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        kb9.a.getClass();
        d = new cz5[]{wy8Var};
    }

    public ww5(Context context, String str) {
        jm8 jm8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        final byte b2 = 1;
        ha9 ha9Var = new ha9(new ws4(this) { // from class: tw5
            public final /* synthetic */ ww5 b;

            {
                this.b = this;
            }

            @Override // ws4
            public final Object invoke(Object obj) {
                byte b3 = b;
                ww5 ww5Var = this.b;
                switch (b3) {
                    case 0:
                        fz2 fz2Var = (fz2) obj;
                        fz2Var.getClass();
                        Log.w(kb9.a(ww5.class).b(), "CorruptionException in " + ww5Var.a + " DataStore running in process " + Process.myPid(), fz2Var);
                        return new wl7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ww5Var.a;
                        LinkedHashSet linkedHashSet = kma.a;
                        linkedHashSet.getClass();
                        return an2.a(new ima(context2, str2, lma.a, new e93(linkedHashSet, null, (byte) 3), new jma(3, null)));
                }
            }
        }, b2);
        ws4 ws4Var = new ws4(this) { // from class: tw5
            public final /* synthetic */ ww5 b;

            {
                this.b = this;
            }

            @Override // ws4
            public final Object invoke(Object obj) {
                byte b3 = b2;
                ww5 ww5Var = this.b;
                switch (b3) {
                    case 0:
                        fz2 fz2Var = (fz2) obj;
                        fz2Var.getClass();
                        Log.w(kb9.a(ww5.class).b(), "CorruptionException in " + ww5Var.a + " DataStore running in process " + Process.myPid(), fz2Var);
                        return new wl7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ww5Var.a;
                        LinkedHashSet linkedHashSet = kma.a;
                        linkedHashSet.getClass();
                        return an2.a(new ima(context2, str2, lma.a, new e93(linkedHashSet, null, (byte) 3), new jma(3, null)));
                }
            }
        };
        yd3 yd3Var = iq3.a;
        yc3 yc3Var = yc3.c;
        lib libVar = new lib();
        yc3Var.getClass();
        dy2 a = nhe.a(r7e.c(yc3Var, libVar));
        g46 g46Var = new g46(str, ha9Var, ws4Var, a);
        d[0].getClass();
        jm8 jm8Var2 = (jm8) g46Var.c;
        if (jm8Var2 == null) {
            synchronized (g46Var.b) {
                if (((jm8) g46Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) ws4Var.invoke(applicationContext);
                    km8 km8Var = new km8((byte) 0, applicationContext, g46Var);
                    g46Var.c = new jm8(new jm8(new w93(new ee4(dmf.d, ce4.c, new de4(km8Var, (byte) 2)), an2.a(new ij1(list, null, (byte) 3)), ha9Var, a)));
                }
                jm8Var = (jm8) g46Var.c;
                jm8Var.getClass();
            }
            jm8Var2 = jm8Var;
        }
        this.c = jm8Var2;
    }

    public final void a(ws4 ws4Var) {
    }

    public final Object b(lm8 lm8Var, Long l) {
        lm8Var.getClass();
        return pxd.a(new uw5(this, lm8Var, l, null, (byte) 0));
    }
}
