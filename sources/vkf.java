// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vkf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vkf(Object obj, byte b) {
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
        bnf bnfVar = (bnf) this.b;
        synchronized (bnfVar) {
            SparseArray sparseArray = bnfVar.e;
            uqf uqfVar = (uqf) sparseArray.get(i);
            if (uqfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            bnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                uqfVar.c(new e50("Not supported by GmsCore", null));
                return true;
            }
            switch (uqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        uqfVar.b(null);
                        return true;
                    }
                    uqfVar.c(new e50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    uqfVar.b(bundle);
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
                    zof zofVar = (zof) this.b;
                    synchronized (zofVar.a) {
                        nif nifVar = (nif) message.obj;
                        xkf xkfVar = (xkf) zofVar.a.get(nifVar);
                        if (xkfVar != null && xkfVar.a.isEmpty()) {
                            if (xkfVar.c) {
                                nif nifVar2 = xkfVar.e;
                                zof zofVar2 = xkfVar.h;
                                zofVar2.c.removeMessages(1, nifVar2);
                                zofVar2.d.X(zofVar2.b, xkfVar);
                                xkfVar.c = false;
                                xkfVar.b = (byte) 2;
                            }
                            zofVar.a.remove(nifVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    zof zofVar3 = (zof) this.b;
                    synchronized (zofVar3.a) {
                        nif nifVar3 = (nif) message.obj;
                        xkf xkfVar2 = (xkf) zofVar3.a.get(nifVar3);
                        if (xkfVar2 != null && xkfVar2.b == 3) {
                            String valueOf = String.valueOf(nifVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = xkfVar2.f;
                            if (componentName == null) {
                                nifVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = nifVar3.b;
                                j7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            xkfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
