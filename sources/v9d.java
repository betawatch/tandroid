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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class v9d implements ServiceConnection, IBinder.DeathRecipient {
    public final /* synthetic */ x E;
    public final int a;
    public final boolean b;
    public final boolean c;
    public volatile xq5 d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public long s;
    public volatile int w;
    public final long x = SystemClock.uptimeMillis();
    public final e2d y = new e2d(this, (byte) 13);

    public v9d(x xVar, int i, boolean z, boolean z2) {
        this.E = xVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.E.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.E.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.E.r(this, "no binding");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [xq5] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        wq5 wq5Var;
        synchronized (this.E.a) {
            if (this.n) {
                return;
            }
            try {
                iBinder.linkToDeath(this, 0);
                int i = n.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof xq5)) {
                    wq5 wq5Var2 = new wq5();
                    wq5Var2.a = iBinder;
                    wq5Var = wq5Var2;
                } else {
                    wq5Var = (xq5) queryLocalInterface;
                }
                try {
                    try {
                        wq5Var.v(o.b());
                        this.d = wq5Var;
                        if (o21.a) {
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
                                wq5Var.L();
                            } catch (RemoteException unused) {
                            }
                        }
                        this.E.a.notifyAll();
                    } catch (RuntimeException e) {
                        String message = e.getMessage();
                        if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            this.E.t("Widget engine: libtwidget did not load", message);
                        }
                        this.E.p(this);
                    }
                } catch (RemoteException unused2) {
                }
            } catch (RemoteException unused3) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.E.r(this, "died");
    }
}
