// default package

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w89 {
    public final AtomicReference a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public w89(Context context, dkb dkbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new t89(this, (byte) 0);
        this.c = dkbVar;
        this.e = mk7.w1(t9f.w0).S2;
        Utilities.e.b(new zw8(this, context, (byte) 28));
    }

    public static void e(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(xkb xkbVar) {
        this.f = xkbVar;
        if (this.a.get() == null || ((AtomicBoolean) this.b).get()) {
            return;
        }
        Utilities.e.a((t89) this.h);
        Utilities.e.c((t89) this.h, d());
    }

    public final ila b(int i) {
        ila ilaVar = null;
        try {
            if (!nu8.c(2, i)) {
                JSONObject V0 = ((sw9) this.e).V0();
                if (V0 != null) {
                    ila h0 = ((v87) this.d).h0(V0);
                    e("Loaded cached settings: ", V0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (nu8.c(3, i) || h0.c >= currentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return h0;
                        } catch (Exception e) {
                            ilaVar = h0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return ilaVar;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final ila c() {
        return (ila) this.a.get();
    }

    public final long d() {
        if (((u89) this.d) == null) {
            return 750L;
        }
        int o = apa.o();
        if (o != 1) {
            return o != 2 ? 800L : 80L;
        }
        return 400L;
    }

    public final void f(boolean z) {
        if (((AtomicBoolean) this.b).getAndSet(z) != z) {
            if (!z) {
                Utilities.e.a((t89) this.h);
                Utilities.e.c((t89) this.h, d());
                return;
            }
            Utilities.e.a((t89) this.h);
            if (((u89) this.d) != null) {
                this.d = null;
                nm.h3(new t89(this, (byte) 1));
            }
        }
    }

    public w89(Context context, cma cmaVar, jbi jbiVar, v87 v87Var, sw9 sw9Var, zd3 zd3Var, q83 q83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = cmaVar;
        this.d = v87Var;
        this.e = sw9Var;
        this.f = zd3Var;
        this.g = q83Var;
        atomicReference.set(jbi.C1(jbiVar));
    }
}
