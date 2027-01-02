// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z99 extends ix6 implements ServiceConnection {
    public static final /* synthetic */ int K = 0;
    public t99 H;
    public boolean I;
    public jx8 J;
    public final ComponentName r;
    public final v99 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public z99(Context context, ComponentName componentName) {
        super(context, new se3((Object) componentName, (byte) 25));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new v99();
    }

    @Override // ix6
    public final gx6 c(String str) {
        if (str == null) {
            ld6.l("initialMemberRouteId cannot be null.");
            return null;
        }
        ro4 ro4Var = (ro4) this.n;
        if (ro4Var != null) {
            List list = ro4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((lw6) list.get(i)).d().equals(str)) {
                    x99 x99Var = new x99(this, str);
                    this.w.add(x99Var);
                    if (this.I) {
                        x99Var.b(this.H);
                    }
                    r();
                    return x99Var;
                }
            }
        }
        return null;
    }

    @Override // ix6
    public final hx6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ld6.l("routeId cannot be null");
        return null;
    }

    @Override // ix6
    public final hx6 e(String str, String str2) {
        if (str == null) {
            ld6.l("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        ld6.l("routeGroupId cannot be null");
        return null;
    }

    @Override // ix6
    public final void f(nw6 nw6Var) {
        if (this.I) {
            t99 t99Var = this.H;
            int i = t99Var.d;
            t99Var.d = i + 1;
            t99Var.b(10, i, 0, nw6Var != null ? nw6Var.a : null, null);
        }
        r();
    }

    public final void n() {
        if (this.y) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.r);
        try {
            this.y = this.a.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final y99 o(String str, String str2) {
        ro4 ro4Var = (ro4) this.n;
        if (ro4Var == null) {
            return null;
        }
        List list = ro4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((lw6) list.get(i)).d().equals(str)) {
                y99 y99Var = new y99(this, str, str2);
                this.w.add(y99Var);
                if (this.I) {
                    y99Var.b(this.H);
                }
                r();
                return y99Var;
            }
        }
        return null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.y) {
            p();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        t99 t99Var = new t99(this, messenger);
                        int i = t99Var.d;
                        t99Var.d = i + 1;
                        t99Var.h = i;
                        if (t99Var.b(1, i, 4, null, null)) {
                            try {
                                t99Var.a.getBinder().linkToDeath(t99Var, 0);
                                this.H = t99Var;
                                return;
                            } catch (RemoteException unused) {
                                t99Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p();
    }

    public final void p() {
        if (this.H != null) {
            g(null);
            this.I = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((u99) arrayList.get(i)).c();
            }
            t99 t99Var = this.H;
            t99Var.b(2, 0, 0, null, null);
            t99Var.b.b.clear();
            t99Var.a.getBinder().unlinkToDeath(t99Var, 0);
            t99Var.r.s.post(new s99(t99Var, (byte) 0));
            this.H = null;
        }
    }

    public final void q() {
        if (this.y) {
            this.y = false;
            p();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void r() {
        if (!this.x || (((nw6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
