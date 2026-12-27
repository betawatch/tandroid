// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zgh implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zgh(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        ejh ejhVar = (ejh) this.b;
        synchronized (ejhVar) {
            SparseArray sparseArray = ejhVar.e;
            wmh wmhVar = (wmh) sparseArray.get(i);
            if (wmhVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            ejhVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                wmhVar.c(new n60("Not supported by GmsCore", null));
                return true;
            }
            switch (wmhVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        wmhVar.b(null);
                        return true;
                    }
                    wmhVar.c(new n60("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    wmhVar.b(bundle);
                    return true;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i == 0) {
                    clh clhVar = (clh) this.b;
                    synchronized (clhVar.a) {
                        reh rehVar = (reh) message.obj;
                        bhh bhhVar = (bhh) clhVar.a.get(rehVar);
                        if (bhhVar != null && bhhVar.a.isEmpty()) {
                            if (bhhVar.c) {
                                reh rehVar2 = bhhVar.e;
                                clh clhVar2 = bhhVar.h;
                                clhVar2.c.removeMessages(1, rehVar2);
                                clhVar2.d.W0(clhVar2.b, bhhVar);
                                bhhVar.c = false;
                                bhhVar.b = (byte) 2;
                            }
                            clhVar.a.remove(rehVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    clh clhVar3 = (clh) this.b;
                    synchronized (clhVar3.a) {
                        reh rehVar3 = (reh) message.obj;
                        bhh bhhVar2 = (bhh) clhVar3.a.get(rehVar3);
                        if (bhhVar2 != null && bhhVar2.b == 3) {
                            String valueOf = String.valueOf(rehVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = bhhVar2.f;
                            if (componentName == null) {
                                rehVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = rehVar3.b;
                                g4h.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            bhhVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
