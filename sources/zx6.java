// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zx6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public zx6(Context context, tk3 tk3Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            no5.i("context must not be null");
            throw null;
        }
        this.a = context;
        if (tk3Var == null) {
            this.d = new tk3((Object) new ComponentName(context, getClass()), (byte) 20);
        } else {
            this.d = tk3Var;
        }
    }

    public xx6 c(String str) {
        if (str != null) {
            return null;
        }
        no5.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract yx6 d(String str);

    public yx6 e(String str, String str2) {
        if (str == null) {
            no5.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        no5.i("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(ex6 ex6Var);

    public final void g(ip4 ip4Var) {
        iy6.b();
        if (((ip4) this.n) != ip4Var) {
            this.n = ip4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(ex6 ex6Var) {
        iy6.b();
        if (Objects.equals((ex6) this.h, ex6Var)) {
            return;
        }
        this.h = ex6Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(eu3 eu3Var, Context context);

    public abstract void j();

    public final boolean k() {
        return m() != null;
    }

    public final void l() {
        synchronized (this.d) {
            if (this.n == null) {
                return;
            }
            try {
                j();
            } catch (RemoteException e) {
                Log.e((String) this.e, "Could not finalize native handle", e);
            }
        }
    }

    public final Object m() {
        eu3 eu3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                eu3Var = eu3.c(this.a, eu3.c, (String) this.f);
            } catch (bu3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    eu3Var = eu3.c(this.a, eu3.b, concat);
                } catch (bu3 e) {
                    gue.a(e, "Error loading optional module %s", concat);
                    if (!this.b) {
                        String str = (String) this.h;
                        if (Log.isLoggable("Vision", 3)) {
                            Log.d("Vision", "Broadcasting download intent for dependency ".concat(str));
                        }
                        String str2 = (String) this.h;
                        Intent intent = new Intent();
                        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str2);
                        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                        this.a.sendBroadcast(intent);
                        this.b = true;
                    }
                    eu3Var = null;
                }
            }
            if (eu3Var != null) {
                try {
                    this.n = i(eu3Var, this.a);
                } catch (RemoteException | bu3 e2) {
                    Log.e((String) this.e, "Error creating remote native handle", e2);
                }
            }
            boolean z = this.c;
            Object obj2 = this.n;
            if (z) {
                if (obj2 != null) {
                    Log.w((String) this.e, "Native handle is now available.");
                }
            } else if (obj2 == null) {
                Log.w((String) this.e, "Native handle not yet available. Reverting to no-op handle.");
                this.c = true;
            }
            return this.n;
        }
    }

    public zx6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
