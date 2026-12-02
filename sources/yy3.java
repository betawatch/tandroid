// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yy3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ol.d3(new xx3((Object) this, (byte) 4));
                break;
            case 1:
                if (((uj6) obj).O != null) {
                    ol.d3(new qc6(this, (byte) 10));
                    break;
                }
                break;
            case 2:
                ol.d3(new of7(this, (byte) 29));
                break;
            case 3:
                try {
                    Socket socket = ((la9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                yx6 yx6Var = (yx6) obj;
                ArrayDeque arrayDeque = yx6Var.h;
                if (!arrayDeque.isEmpty() && yx6Var.k == null && yx6Var.b != 0) {
                    ff9 ff9Var = yx6Var.c;
                    int[] e = qe1.e(arrayDeque);
                    ff9Var.getClass();
                    v2f.e("Must be called from the main thread.");
                    if (ff9Var.w()) {
                        ald aldVar = new ald(ff9Var, e);
                        ff9.x(aldVar);
                        basePendingResult = aldVar;
                    } else {
                        basePendingResult = ff9.t();
                    }
                    yx6Var.k = basePendingResult;
                    basePendingResult.i(new tgf(yx6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
