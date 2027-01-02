// default package

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xi4 {
    public static final Object k = new Object();
    public static final cu l = new cu(0);
    public final Context a;
    public final String b;
    public final mj4 c;
    public final iq2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final r36 g;
    public final oy8 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public xi4(Context context, String str, mj4 mj4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        c7i.f(str);
        this.b = str;
        this.c = mj4Var;
        jc0 jc0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList l2 = new yg2(context, new pk6(ComponentDiscoveryService.class, (byte) 23), false, (byte) 22).l();
        Trace.endSection();
        Trace.beginSection("Runtime");
        jff jffVar = jff.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(l2);
        arrayList.add(new dq2(new FirebaseCommonRegistrar(), 1 == true ? 1 : 0));
        arrayList.add(new dq2(new ExecutorsRegistrar(), 1 == true ? 1 : 0));
        arrayList2.add(qp2.c(context, Context.class, new Class[0]));
        arrayList2.add(qp2.c(this, xi4.class, new Class[0]));
        arrayList2.add(qp2.c(mj4Var, mj4.class, new Class[0]));
        hjh hjhVar = new hjh((byte) 16);
        if ((Build.VERSION.SDK_INT >= 24 ? dj0.s(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(qp2.c(jc0Var, jc0.class, new Class[0]));
        }
        iq2 iq2Var = new iq2(jffVar, arrayList, arrayList2, hjhVar);
        this.d = iq2Var;
        Trace.endSection();
        this.g = new r36(new hq2(this, context, (byte) 2));
        this.h = iq2Var.e(fb3.class);
        ui4 ui4Var = new ui4(this);
        a();
        if (atomicBoolean.get()) {
            hf0.e.a.get();
        }
        copyOnWriteArrayList.add(ui4Var);
        Trace.endSection();
    }

    public static xi4 c() {
        xi4 xi4Var;
        synchronized (k) {
            xi4Var = (xi4) l.get("[DEFAULT]");
            if (xi4Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + up.k() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((fb3) xi4Var.h.get()).c();
        }
        return xi4Var;
    }

    public static xi4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            mj4 a = mj4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static xi4 g(Context context, mj4 mj4Var) {
        xi4 xi4Var;
        AtomicReference atomicReference = vi4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = vi4.a;
            if (atomicReference2.get() == null) {
                vi4 vi4Var = new vi4();
                while (true) {
                    if (atomicReference2.compareAndSet(null, vi4Var)) {
                        hf0.b(application);
                        hf0.e.a(vi4Var);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            cu cuVar = l;
            c7i.j("FirebaseApp name [DEFAULT] already exists!", !cuVar.containsKey("[DEFAULT]"));
            c7i.i(context, "Application context cannot be null.");
            xi4Var = new xi4(context, "[DEFAULT]", mj4Var);
            cuVar.put("[DEFAULT]", xi4Var);
        }
        xi4Var.e();
        return xi4Var;
    }

    public final void a() {
        c7i.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(n2h.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(n2h.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        boolean s = i >= 24 ? dj0.s(context) : true;
        String str = this.b;
        if (s) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.l("[DEFAULT]".equals(str));
            ((fb3) this.h.get()).c();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = wi4.b;
        if (atomicReference.get() == null) {
            wi4 wi4Var = new wi4(context);
            while (!atomicReference.compareAndSet(null, wi4Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(wi4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xi4)) {
            return false;
        }
        xi4 xi4Var = (xi4) obj;
        xi4Var.a();
        return this.b.equals(xi4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        y53 y53Var = (y53) this.g.get();
        synchronized (y53Var) {
            z = y53Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        nf3 nf3Var = new nf3(this);
        nf3Var.b(this.b, "name");
        nf3Var.b(this.c, "options");
        return nf3Var.toString();
    }
}
