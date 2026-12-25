// default package

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vsd extends rp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vsd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                xsd xsdVar = (xsd) this.b;
                int i = message.what;
                if (i == 1) {
                    ReentrantLock reentrantLock = xsdVar.b;
                    reentrantLock.lock();
                    try {
                        if (xsdVar.e()) {
                            xsdVar.k();
                        }
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (i == 2) {
                    xsdVar.h();
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Unknown message id: ");
                sb.append(i);
                Log.w("GoogleApiClientImpl", sb.toString());
                return;
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        throw ((RuntimeException) message.obj);
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                    sb2.append("Unknown message id: ");
                    sb2.append(i2);
                    Log.w("GACStateManager", sb2.toString());
                    return;
                }
                btd btdVar = (btd) message.obj;
                ctd ctdVar = (ctd) this.b;
                btdVar.getClass();
                ctdVar.a.lock();
                try {
                    if (ctdVar.m == btdVar.a) {
                        btdVar.a();
                    }
                    return;
                } finally {
                    ctdVar.a.unlock();
                }
        }
    }
}
