// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import org.telegram.utils.twidget.n;
import org.telegram.utils.twidget.o;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class y7f implements ServiceConnection, IBinder.DeathRecipient {
    public final /* synthetic */ x H;
    public final int a;
    public final boolean b;
    public final boolean c;
    public volatile mx5 d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public long s;
    public volatile int w;
    public final long x = SystemClock.uptimeMillis();
    public final t7f y = new t7f(this, (byte) 1);

    public y7f(x xVar, int i, boolean z, boolean z2) {
        this.H = xVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.H.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.H.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.H.r(this, "no binding");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [mx5] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        lx5 lx5Var;
        synchronized (this.H.a) {
            if (this.n) {
                return;
            }
            try {
                iBinder.linkToDeath(this, 0);
                int i = n.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof mx5)) {
                    lx5 lx5Var2 = new lx5();
                    lx5Var2.a = iBinder;
                    lx5Var = lx5Var2;
                } else {
                    lx5Var = (mx5) queryLocalInterface;
                }
                try {
                    try {
                        lx5Var.v(o.b());
                        this.d = lx5Var;
                        if (a41.a) {
                            StringBuilder sb = new StringBuilder("process ");
                            sb.append(this.a);
                            sb.append(" up in ");
                            sb.append(SystemClock.uptimeMillis() - this.x);
                            sb.append(" ms");
                            sb.append(this.b ? " (app zygote)" : "");
                            Log.d("WidgetEngine", sb.toString());
                        }
                        if (this.r) {
                            try {
                                lx5Var.L();
                            } catch (RemoteException unused) {
                            }
                        }
                        this.H.a.notifyAll();
                    } catch (RuntimeException e) {
                        String message = e.getMessage();
                        if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            this.H.t("Widget engine: libtwidget did not load", message);
                        }
                        this.H.p(this);
                    }
                } catch (RemoteException unused2) {
                }
            } catch (RemoteException unused3) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.H.r(this, "died");
    }
}
