// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class zkf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zkf(Object obj, byte b) {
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
        fnf fnfVar = (fnf) this.b;
        synchronized (fnfVar) {
            SparseArray sparseArray = fnfVar.e;
            yqf yqfVar = (yqf) sparseArray.get(i);
            if (yqfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            fnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                yqfVar.c(new e50("Not supported by GmsCore", null));
                return true;
            }
            switch (yqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        yqfVar.b(null);
                        return true;
                    }
                    yqfVar.c(new e50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    yqfVar.b(bundle);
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
                    dpf dpfVar = (dpf) this.b;
                    synchronized (dpfVar.a) {
                        rif rifVar = (rif) message.obj;
                        blf blfVar = (blf) dpfVar.a.get(rifVar);
                        if (blfVar != null && blfVar.a.isEmpty()) {
                            if (blfVar.c) {
                                rif rifVar2 = blfVar.e;
                                dpf dpfVar2 = blfVar.h;
                                dpfVar2.c.removeMessages(1, rifVar2);
                                dpfVar2.d.X(dpfVar2.b, blfVar);
                                blfVar.c = false;
                                blfVar.b = (byte) 2;
                            }
                            dpfVar.a.remove(rifVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    dpf dpfVar3 = (dpf) this.b;
                    synchronized (dpfVar3.a) {
                        rif rifVar3 = (rif) message.obj;
                        blf blfVar2 = (blf) dpfVar3.a.get(rifVar3);
                        if (blfVar2 != null && blfVar2.b == 3) {
                            String valueOf = String.valueOf(rifVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = blfVar2.f;
                            if (componentName == null) {
                                rifVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = rifVar3.b;
                                n7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            blfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
