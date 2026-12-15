// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vid implements Handler.Callback {
    public final lx8 a;
    public final bi9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public vid(Looper looper, lx8 lx8Var) {
        this.a = lx8Var;
        this.n = new bi9(looper, this);
    }

    public final void a(h65 h65Var) {
        l7f.h(h65Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(h65Var)) {
                String valueOf = String.valueOf(h65Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(h65Var);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        g65 g65Var = (g65) message.obj;
        synchronized (this.r) {
            if (this.e && this.a.P() && this.b.contains(g65Var)) {
                g65Var.onConnected(null);
            }
        }
        return true;
    }
}
