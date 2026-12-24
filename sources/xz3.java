// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xz3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xz3(Object obj, byte b) {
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
                bm.g3(new nz3((Object) this, (byte) 2));
                break;
            case 1:
                if (((cn6) obj).O != null) {
                    bm.g3(new v86(this, (byte) 13));
                    break;
                }
                break;
            case 2:
                bm.g3(new a58(this, (byte) 8));
                break;
            case 3:
                try {
                    Socket socket = ((bg9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                l17 l17Var = (l17) obj;
                ArrayDeque arrayDeque = l17Var.h;
                if (!arrayDeque.isEmpty() && l17Var.k == null && l17Var.b != 0) {
                    sk9 sk9Var = l17Var.c;
                    int[] e = af1.e(arrayDeque);
                    sk9Var.getClass();
                    saf.e("Must be called from the main thread.");
                    if (sk9Var.w()) {
                        usd usdVar = new usd(sk9Var, e);
                        sk9.x(usdVar);
                        basePendingResult = usdVar;
                    } else {
                        basePendingResult = sk9.t();
                    }
                    l17Var.k = basePendingResult;
                    basePendingResult.i(new nof(l17Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
