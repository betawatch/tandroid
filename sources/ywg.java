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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ywg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ phh b;

    public /* synthetic */ ywg(phh phhVar, byte b) {
        this.a = b;
        this.b = phhVar;
    }

    private final void a() {
        while (true) {
            phh phhVar = this.b;
            synchronized (phhVar) {
                if (phhVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = phhVar.d;
                if (arrayDeque.isEmpty()) {
                    phhVar.d();
                    return;
                }
                hlh hlhVar = (hlh) arrayDeque.poll();
                SparseArray sparseArray = phhVar.e;
                int i = hlhVar.a;
                sparseArray.put(i, hlhVar);
                ((ScheduledExecutorService) phhVar.f.c).schedule(new dwf((Object) phhVar, (Object) hlhVar, (byte) 20), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(hlhVar)));
                }
                mqh mqhVar = phhVar.f;
                Messenger messenger = phhVar.b;
                byte b = hlhVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", hlhVar.a());
                bundle.putString("pkg", ((Context) mqhVar.b).getPackageName());
                bundle.putBundle("data", hlhVar.d);
                obtain.setData(bundle);
                try {
                    m7b m7bVar = phhVar.c;
                    Messenger messenger2 = (Messenger) m7bVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        qxf qxfVar = (qxf) m7bVar.c;
                        if (qxfVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        qxfVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    phhVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                phh phhVar = this.b;
                synchronized (phhVar) {
                    if (phhVar.a == 1) {
                        phhVar.b("Timed out while binding");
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
