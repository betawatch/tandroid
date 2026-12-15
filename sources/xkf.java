// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xkf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xkf(Object obj, byte b) {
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
        dnf dnfVar = (dnf) this.b;
        synchronized (dnfVar) {
            SparseArray sparseArray = dnfVar.e;
            wqf wqfVar = (wqf) sparseArray.get(i);
            if (wqfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            dnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                wqfVar.c(new e50("Not supported by GmsCore", null));
                return true;
            }
            switch (wqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        wqfVar.b(null);
                        return true;
                    }
                    wqfVar.c(new e50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    wqfVar.b(bundle);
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
                    bpf bpfVar = (bpf) this.b;
                    synchronized (bpfVar.a) {
                        pif pifVar = (pif) message.obj;
                        zkf zkfVar = (zkf) bpfVar.a.get(pifVar);
                        if (zkfVar != null && zkfVar.a.isEmpty()) {
                            if (zkfVar.c) {
                                pif pifVar2 = zkfVar.e;
                                bpf bpfVar2 = zkfVar.h;
                                bpfVar2.c.removeMessages(1, pifVar2);
                                bpfVar2.d.X(bpfVar2.b, zkfVar);
                                zkfVar.c = false;
                                zkfVar.b = (byte) 2;
                            }
                            bpfVar.a.remove(pifVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    bpf bpfVar3 = (bpf) this.b;
                    synchronized (bpfVar3.a) {
                        pif pifVar3 = (pif) message.obj;
                        zkf zkfVar2 = (zkf) bpfVar3.a.get(pifVar3);
                        if (zkfVar2 != null && zkfVar2.b == 3) {
                            String valueOf = String.valueOf(pifVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = zkfVar2.f;
                            if (componentName == null) {
                                pifVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = pifVar3.b;
                                l7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            zkfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
