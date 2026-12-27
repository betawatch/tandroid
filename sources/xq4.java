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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xq4 {
    public static final Object k = new Object();
    public static final pu l = new pu(0);
    public final Context a;
    public final String b;
    public final mr4 c;
    public final hv2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final df6 g;
    public final kd9 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public xq4(Context context, String str, mr4 mr4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        t2h.f(str);
        this.b = str;
        this.c = mr4Var;
        fd0 fd0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList h = new ea7((Object) context, (Object) new xef((Object) ComponentDiscoveryService.class, (byte) 23), (byte) 16).h();
        Trace.endSection();
        Trace.beginSection("Runtime");
        jbe jbeVar = jbe.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(h);
        arrayList.add(new cv2(new FirebaseCommonRegistrar(), 1 == true ? 1 : 0));
        arrayList.add(new cv2(new ExecutorsRegistrar(), 1 == true ? 1 : 0));
        arrayList2.add(pu2.c(context, Context.class, new Class[0]));
        arrayList2.add(pu2.c(this, xq4.class, new Class[0]));
        arrayList2.add(pu2.c(mr4Var, mr4.class, new Class[0]));
        qr5 qr5Var = new qr5();
        if ((Build.VERSION.SDK_INT >= 24 ? dk0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(pu2.c(fd0Var, fd0.class, new Class[0]));
        }
        hv2 hv2Var = new hv2(jbeVar, arrayList, arrayList2, qr5Var);
        this.d = hv2Var;
        Trace.endSection();
        this.g = new df6(new gv2(this, context, (byte) 2));
        this.h = hv2Var.c(tg3.class);
        uq4 uq4Var = new uq4(this);
        a();
        if (atomicBoolean.get()) {
            hg0.e.a.get();
        }
        copyOnWriteArrayList.add(uq4Var);
        Trace.endSection();
    }

    public static xq4 c() {
        xq4 xq4Var;
        synchronized (k) {
            xq4Var = (xq4) l.get("[DEFAULT]");
            if (xq4Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fq.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((tg3) xq4Var.h.get()).c();
        }
        return xq4Var;
    }

    public static xq4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            mr4 a = mr4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static xq4 g(Context context, mr4 mr4Var) {
        xq4 xq4Var;
        AtomicReference atomicReference = vq4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = vq4.a;
            if (atomicReference2.get() == null) {
                vq4 vq4Var = new vq4();
                while (true) {
                    if (atomicReference2.compareAndSet(null, vq4Var)) {
                        hg0.b(application);
                        hg0.e.a(vq4Var);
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
            pu puVar = l;
            t2h.j("FirebaseApp name [DEFAULT] already exists!", !puVar.containsKey("[DEFAULT]"));
            t2h.i(context, "Application context cannot be null.");
            xq4Var = new xq4(context, "[DEFAULT]", mr4Var);
            puVar.put("[DEFAULT]", xq4Var);
        }
        xq4Var.e();
        return xq4Var;
    }

    public final void a() {
        t2h.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(dzf.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(dzf.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        boolean k2 = i >= 24 ? dk0.k(context) : true;
        String str = this.b;
        if (k2) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.l("[DEFAULT]".equals(str));
            ((tg3) this.h.get()).c();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = wq4.b;
        if (atomicReference.get() == null) {
            wq4 wq4Var = new wq4(context);
            while (!atomicReference.compareAndSet(null, wq4Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(wq4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xq4)) {
            return false;
        }
        xq4 xq4Var = (xq4) obj;
        xq4Var.a();
        return this.b.equals(xq4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        mb3 mb3Var = (mb3) this.g.get();
        synchronized (mb3Var) {
            z = mb3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        ts4 ts4Var = new ts4(this);
        ts4Var.d(this.b, "name");
        ts4Var.d(this.c, "options");
        return ts4Var.toString();
    }
}
