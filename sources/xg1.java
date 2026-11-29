// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ xg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = (byte) 6;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Context context = this.b;
        switch (b) {
            case 0:
                m11.u(context, nd6.M0(2131752449, null));
                break;
            case 1:
                brb.J(context, false);
                break;
            case 2:
                new qf5(context).show();
                break;
            case 3:
                mc5.k(context);
                break;
            case 4:
                m11.u(context, nd6.M0(2131744591, null));
                break;
            case 5:
                Activity W = hm.W(context);
                if (W == null) {
                    W = LaunchActivity.H1;
                }
                if (W != null && !W.isFinishing()) {
                    W.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? ex8.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new xg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new xg1(context, (byte) 8));
                break;
            case 8:
                dkd.b(context, new lc(b2), dkd.a, false);
                break;
            case 9:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                m11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new qf5(context).show();
                break;
            case 16:
                m11.u(context, nd6.M0(2131744591, null));
                break;
            case 17:
                m11.u(context, nd6.M0(2131744591, null));
                break;
            case 18:
                m11.u(context, nd6.M0(2131747429, null));
                break;
            case 19:
                m11.u(context, nd6.M0(2131744644, null));
                break;
            case 20:
                m11.u(context, nd6.M0(2131744591, null));
                break;
            case 21:
                m11.u(context, nd6.M0(2131744669, null));
                break;
            case 22:
                Activity W2 = hm.W(context);
                if (W2 instanceof LaunchActivity) {
                    ((LaunchActivity) W2).t0(new PremiumPreviewFragment(0, j66.m1(10)));
                    break;
                }
                break;
            case 23:
                Activity W3 = hm.W(context);
                if (W3 instanceof LaunchActivity) {
                    ((LaunchActivity) W3).t0(new PremiumPreviewFragment(0, j66.m1(9)));
                    break;
                }
                break;
            case 24:
                new qf5(context).show();
                break;
            case 25:
                m11.w(context, nd6.M0(2131743817, null), false);
                break;
            case 26:
                m11.w(context, nd6.M0(2131743817, null), false);
                break;
            case 27:
                new auc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new kd((byte) 10));
                break;
            case 28:
                m11.u(context, nd6.M0(2131742542, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ xg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
