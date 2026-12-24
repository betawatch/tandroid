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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vq9 extends l97 implements ServiceConnection {
    public static final /* synthetic */ int K = 0;
    public pq9 H;
    public boolean I;
    public jk9 J;
    public final ComponentName r;
    public final rq9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public vq9(Context context, ComponentName componentName) {
        super(context, new lo4((Object) componentName, (byte) 19));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new rq9();
    }

    @Override // l97
    public final j97 c(String str) {
        if (str == null) {
            wo6.j("initialMemberRouteId cannot be null.");
            return null;
        }
        dx4 dx4Var = (dx4) this.n;
        if (dx4Var != null) {
            List list = dx4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((o87) list.get(i)).d().equals(str)) {
                    tq9 tq9Var = new tq9(this, str);
                    this.w.add(tq9Var);
                    if (this.I) {
                        tq9Var.b(this.H);
                    }
                    r();
                    return tq9Var;
                }
            }
        }
        return null;
    }

    @Override // l97
    public final k97 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        wo6.j("routeId cannot be null");
        return null;
    }

    @Override // l97
    public final k97 e(String str, String str2) {
        if (str == null) {
            wo6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        wo6.j("routeGroupId cannot be null");
        return null;
    }

    @Override // l97
    public final void f(q87 q87Var) {
        if (this.I) {
            pq9 pq9Var = this.H;
            int i = pq9Var.d;
            pq9Var.d = i + 1;
            pq9Var.b(10, i, 0, q87Var != null ? q87Var.a : null, null);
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

    public final uq9 o(String str, String str2) {
        dx4 dx4Var = (dx4) this.n;
        if (dx4Var == null) {
            return null;
        }
        List list = dx4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((o87) list.get(i)).d().equals(str)) {
                uq9 uq9Var = new uq9(this, str, str2);
                this.w.add(uq9Var);
                if (this.I) {
                    uq9Var.b(this.H);
                }
                r();
                return uq9Var;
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
                        pq9 pq9Var = new pq9(this, messenger);
                        int i = pq9Var.d;
                        pq9Var.d = i + 1;
                        pq9Var.h = i;
                        if (pq9Var.b(1, i, 4, null, null)) {
                            try {
                                pq9Var.a.getBinder().linkToDeath(pq9Var, 0);
                                this.H = pq9Var;
                                return;
                            } catch (RemoteException unused) {
                                pq9Var.binderDied();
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
                ((qq9) arrayList.get(i)).c();
            }
            pq9 pq9Var = this.H;
            pq9Var.b(2, 0, 0, null, null);
            pq9Var.b.b.clear();
            pq9Var.a.getBinder().unlinkToDeath(pq9Var, 0);
            pq9Var.r.s.post(new oq9(pq9Var, (byte) 0));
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
        if (!this.x || (((q87) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
