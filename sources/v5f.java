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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class v5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nqf b;

    public /* synthetic */ v5f(nqf nqfVar, byte b) {
        this.a = b;
        this.b = nqfVar;
    }

    private final void a() {
        while (true) {
            nqf nqfVar = this.b;
            synchronized (nqfVar) {
                if (nqfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = nqfVar.d;
                if (arrayDeque.isEmpty()) {
                    nqfVar.d();
                    return;
                }
                guf gufVar = (guf) arrayDeque.poll();
                SparseArray sparseArray = nqfVar.e;
                int i = gufVar.a;
                sparseArray.put(i, gufVar);
                ((ScheduledExecutorService) nqfVar.f.c).schedule(new dx4((Object) nqfVar, (Object) gufVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(gufVar)));
                }
                kzf kzfVar = nqfVar.f;
                Messenger messenger = nqfVar.b;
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
                    zob zobVar = nqfVar.c;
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
                    nqfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nqf nqfVar = this.b;
                synchronized (nqfVar) {
                    if (nqfVar.a == 1) {
                        nqfVar.b("Timed out while binding");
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
