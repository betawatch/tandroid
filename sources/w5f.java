// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqf b;

    public /* synthetic */ w5f(oqf oqfVar, byte b) {
        this.a = b;
        this.b = oqfVar;
    }

    private final void a() {
        while (true) {
            oqf oqfVar = this.b;
            synchronized (oqfVar) {
                if (oqfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = oqfVar.d;
                if (arrayDeque.isEmpty()) {
                    oqfVar.d();
                    return;
                }
                guf gufVar = (guf) arrayDeque.poll();
                SparseArray sparseArray = oqfVar.e;
                int i = gufVar.a;
                sparseArray.put(i, gufVar);
                ((ScheduledExecutorService) oqfVar.f.c).schedule(new dx4((Object) oqfVar, (Object) gufVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(gufVar)));
                }
                kzf kzfVar = oqfVar.f;
                Messenger messenger = oqfVar.b;
                byte b = gufVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", gufVar.a());
                bundle.putString("pkg", ((Context) kzfVar.b).getPackageName());
                bundle.putBundle("data", gufVar.d);
                obtain.setData(bundle);
                try {
                    zob zobVar = oqfVar.c;
                    Messenger messenger2 = (Messenger) zobVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        m6e m6eVar = (m6e) zobVar.c;
                        if (m6eVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        m6eVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    oqfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                oqf oqfVar = this.b;
                synchronized (oqfVar) {
                    if (oqfVar.a == 1) {
                        oqfVar.b("Timed out while binding");
                    }
                }
                return;
            case 1:
                a();
                return;
            default:
                this.b.b("Service disconnected");
                return;
        }
    }
}
