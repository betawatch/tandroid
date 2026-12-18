// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ir7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                zw1 zw1Var = (zw1) obj;
                zw1Var.z9 = true;
                zw1Var.x9 = 0;
                zw1Var.vc = 0;
                zw1Var.e5 = 0;
                zw1Var.T7();
                zw1Var.vc(false);
                break;
            case 3:
                ((d42) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((y92) obj).d.D0();
                break;
            case 6:
                ic2 ic2Var = (ic2) obj;
                ic2Var.Q0 = false;
                ic2Var.b = null;
                ic2Var.R0 = false;
                break;
            case 7:
                ((sd2) obj).n = null;
                break;
            case 8:
                vs2 vs2Var = (vs2) obj;
                ConnectionsManager.getInstance(vs2Var.d).cancelRequest(vs2Var.r, true);
                vs2Var.q = null;
                vs2Var.r = 0;
                break;
            case 9:
                ((z73) obj).M = false;
                break;
            case 10:
                ((le5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((bi6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                l07 l07Var = (l07) obj;
                l07Var.f = true;
                l07Var.x.set(true);
                break;
            default:
                ((mad) obj).run();
                break;
        }
    }
}
