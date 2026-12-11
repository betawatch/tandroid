// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vif implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final lgf e;
    public ComponentName f;
    public final /* synthetic */ xmf h;

    public vif(xmf xmfVar, lgf lgfVar) {
        this.h = xmfVar;
        this.e = lgfVar;
    }

    public final av2 a(String str) {
        try {
            Intent a = pkd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(xud.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                xmf xmfVar = this.h;
                a55 a55Var = xmfVar.d;
                Context context = xmfVar.b;
                lgf lgfVar = this.e;
                boolean M = a55Var.M(context, str, a, this, 4225);
                this.c = M;
                if (M) {
                    xmfVar.c.sendMessageDelayed(xmfVar.c.obtainMessage(1, lgfVar), xmfVar.f);
                    return av2.f;
                }
                this.b = (byte) 2;
                try {
                    xmfVar.d.J(xmfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new av2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (ekd e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xmf xmfVar = this.h;
        synchronized (xmfVar.a) {
            xmfVar.c.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.b = (byte) 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        xmf xmfVar = this.h;
        synchronized (xmfVar.a) {
            xmfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
