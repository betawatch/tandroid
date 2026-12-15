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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class z1f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rmf b;

    public /* synthetic */ z1f(rmf rmfVar, byte b) {
        this.a = b;
        this.b = rmfVar;
    }

    private final void a() {
        while (true) {
            rmf rmfVar = this.b;
            synchronized (rmfVar) {
                if (rmfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = rmfVar.d;
                if (arrayDeque.isEmpty()) {
                    rmfVar.d();
                    return;
                }
                kqf kqfVar = (kqf) arrayDeque.poll();
                SparseArray sparseArray = rmfVar.e;
                int i = kqfVar.a;
                sparseArray.put(i, kqfVar);
                ((ScheduledExecutorService) rmfVar.f.c).schedule(new tw4((Object) rmfVar, (Object) kqfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(kqfVar)));
                }
                ovf ovfVar = rmfVar.f;
                Messenger messenger = rmfVar.b;
                byte b = kqfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", kqfVar.a());
                bundle.putString("pkg", ((Context) ovfVar.b).getPackageName());
                bundle.putBundle("data", kqfVar.d);
                obtain.setData(bundle);
                try {
                    bza bzaVar = rmfVar.c;
                    Messenger messenger2 = (Messenger) bzaVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        p2e p2eVar = (p2e) bzaVar.c;
                        if (p2eVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        p2eVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    rmfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rmf rmfVar = this.b;
                synchronized (rmfVar) {
                    if (rmfVar.a == 1) {
                        rmfVar.b("Timed out while binding");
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
