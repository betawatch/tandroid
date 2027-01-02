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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vzh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mki b;

    public /* synthetic */ vzh(mki mkiVar, byte b) {
        this.a = b;
        this.b = mkiVar;
    }

    private final void a() {
        while (true) {
            mki mkiVar = this.b;
            synchronized (mkiVar) {
                if (mkiVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = mkiVar.d;
                if (arrayDeque.isEmpty()) {
                    mkiVar.d();
                    return;
                }
                coi coiVar = (coi) arrayDeque.poll();
                SparseArray sparseArray = mkiVar.e;
                int i = coiVar.a;
                sparseArray.put(i, coiVar);
                ((ScheduledExecutorService) mkiVar.f.c).schedule(new azg((Object) mkiVar, (Object) coiVar, (byte) 20), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(coiVar)));
                }
                gti gtiVar = mkiVar.f;
                Messenger messenger = mkiVar.b;
                byte b = coiVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", coiVar.a());
                bundle.putString("pkg", ((Context) gtiVar.b).getPackageName());
                bundle.putBundle("data", coiVar.d);
                obtain.setData(bundle);
                try {
                    slg slgVar = mkiVar.c;
                    Messenger messenger2 = (Messenger) slgVar.a;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        n0h n0hVar = (n0h) slgVar.b;
                        if (n0hVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        n0hVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    mkiVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mki mkiVar = this.b;
                synchronized (mkiVar) {
                    if (mkiVar.a == 1) {
                        mkiVar.b("Timed out while binding");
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
