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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zd9 extends ez6 implements ServiceConnection {
    public static final /* synthetic */ int H = 0;
    public td9 E;
    public boolean F;
    public s38 G;
    public final ComponentName r;
    public final vd9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public zd9(Context context, ComponentName componentName) {
        super(context, new li4((Object) componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new vd9();
    }

    @Override // ez6
    public final cz6 c(String str) {
        if (str == null) {
            te6.i("initialMemberRouteId cannot be null.");
            return null;
        }
        eq4 eq4Var = (eq4) this.n;
        if (eq4Var != null) {
            List list = eq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((hy6) list.get(i)).d().equals(str)) {
                    xd9 xd9Var = new xd9(this, str);
                    this.w.add(xd9Var);
                    if (this.F) {
                        xd9Var.b(this.E);
                    }
                    r();
                    return xd9Var;
                }
            }
        }
        return null;
    }

    @Override // ez6
    public final dz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        te6.i("routeId cannot be null");
        return null;
    }

    @Override // ez6
    public final dz6 e(String str, String str2) {
        if (str == null) {
            te6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return o(str, str2);
        }
        te6.i("routeGroupId cannot be null");
        return null;
    }

    @Override // ez6
    public final void f(jy6 jy6Var) {
        if (this.F) {
            td9 td9Var = this.E;
            int i = td9Var.d;
            td9Var.d = i + 1;
            td9Var.b(10, i, 0, jy6Var != null ? jy6Var.a : null, null);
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

    public final yd9 o(String str, String str2) {
        eq4 eq4Var = (eq4) this.n;
        if (eq4Var == null) {
            return null;
        }
        List list = eq4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((hy6) list.get(i)).d().equals(str)) {
                yd9 yd9Var = new yd9(this, str, str2);
                this.w.add(yd9Var);
                if (this.F) {
                    yd9Var.b(this.E);
                }
                r();
                return yd9Var;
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
                        td9 td9Var = new td9(this, messenger);
                        int i = td9Var.d;
                        td9Var.d = i + 1;
                        td9Var.h = i;
                        if (td9Var.b(1, i, 4, null, null)) {
                            try {
                                td9Var.a.getBinder().linkToDeath(td9Var, 0);
                                this.E = td9Var;
                                return;
                            } catch (RemoteException unused) {
                                td9Var.binderDied();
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
        if (this.E != null) {
            g(null);
            this.F = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ud9) arrayList.get(i)).c();
            }
            td9 td9Var = this.E;
            td9Var.b(2, 0, 0, null, null);
            td9Var.b.b.clear();
            td9Var.a.getBinder().unlinkToDeath(td9Var, 0);
            td9Var.r.s.post(new sd9(td9Var, (byte) 0));
            this.E = null;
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
        if (!this.x || (((jy6) this.h) == null && this.w.isEmpty())) {
            q();
        } else {
            n();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
