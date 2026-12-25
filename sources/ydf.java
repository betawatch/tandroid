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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ydf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyf b;

    public /* synthetic */ ydf(pyf pyfVar, byte b) {
        this.a = b;
        this.b = pyfVar;
    }

    private final void a() {
        while (true) {
            pyf pyfVar = this.b;
            synchronized (pyfVar) {
                if (pyfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = pyfVar.d;
                if (arrayDeque.isEmpty()) {
                    pyfVar.d();
                    return;
                }
                h2g h2gVar = (h2g) arrayDeque.poll();
                SparseArray sparseArray = pyfVar.e;
                int i = h2gVar.a;
                sparseArray.put(i, h2gVar);
                ((ScheduledExecutorService) pyfVar.f.c).schedule(new dde((Object) pyfVar, (Object) h2gVar, (byte) 20), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(h2gVar)));
                }
                l7g l7gVar = pyfVar.f;
                Messenger messenger = pyfVar.b;
                byte b = h2gVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", h2gVar.a());
                bundle.putString("pkg", ((Context) l7gVar.b).getPackageName());
                bundle.putBundle("data", h2gVar.d);
                obtain.setData(bundle);
                try {
                    t7b t7bVar = pyfVar.c;
                    Messenger messenger2 = (Messenger) t7bVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        qee qeeVar = (qee) t7bVar.c;
                        if (qeeVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        qeeVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    pyfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pyf pyfVar = this.b;
                synchronized (pyfVar) {
                    if (pyfVar.a == 1) {
                        pyfVar.b("Timed out while binding");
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
