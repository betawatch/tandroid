// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zkf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public qec c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ vtf f;

    public zkf(vtf vtfVar) {
        this.f = vtfVar;
        vg9 vg9Var = new vg9(Looper.getMainLooper(), new tif(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(vg9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(rof rofVar) {
        Throwable th;
        zkf zkfVar;
        a55 F;
        vtf vtfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(rofVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(rofVar);
                        ((ScheduledExecutorService) this.f.c).execute(new g0f(this, (byte) 1));
                        return true;
                    }
                    this.d.add(rofVar);
                    f5f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        F = a55.F();
                        vtfVar = this.f;
                        try {
                            context = (Context) vtfVar.b;
                            zkfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            zkfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        zkfVar = this;
                    }
                    try {
                        try {
                            if (F.M(context, context.getClass().getName(), intent, zkfVar, 1)) {
                                ((ScheduledExecutorService) vtfVar.c).schedule(new g0f(zkfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                zkfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            zkfVar.c("Unable to bind to service", e);
                            return true;
                        }
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    zkfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                zkfVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void b(String str) {
        c(str, null);
    }

    public final synchronized void c(String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        byte b = this.a;
        if (b == 0) {
            throw new IllegalStateException();
        }
        if (b != 1 && b != 2) {
            if (b != 3) {
                return;
            }
            this.a = (byte) 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = (byte) 4;
        a55.F().J((Context) this.f.b, this);
        d50 d50Var = new d50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((rof) it.next()).c(d50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((rof) sparseArray.valueAt(i)).c(d50Var);
                i++;
            }
        }
    }

    public final synchronized void d() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = (byte) 3;
            a55.F().J((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new gw4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new g0f(this, (byte) 2));
    }
}
