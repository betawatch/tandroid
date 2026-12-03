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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class yg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ yg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                k11.u(context, pf6.M0(2131752473, null));
                break;
            case 1:
                xtb.J(context, false);
                break;
            case 2:
                new rh5(context).show();
                break;
            case 3:
                me5.k(context);
                break;
            case 4:
                k11.u(context, pf6.M0(2131744609, null));
                break;
            case 5:
                Activity X = ol.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? yz8.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new yg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new yg1(context, (byte) 8));
                break;
            case 8:
                und.b(context, new pc(b2), und.a, false);
                break;
            case 9:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                k11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new rh5(context).show();
                break;
            case 16:
                k11.u(context, pf6.M0(2131744609, null));
                break;
            case 17:
                k11.u(context, pf6.M0(2131744609, null));
                break;
            case 18:
                k11.u(context, pf6.M0(2131747448, null));
                break;
            case 19:
                k11.u(context, pf6.M0(2131744662, null));
                break;
            case 20:
                k11.u(context, pf6.M0(2131744609, null));
                break;
            case 21:
                k11.u(context, pf6.M0(2131744687, null));
                break;
            case 22:
                Activity X2 = ol.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, j86.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = ol.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, j86.g1(9)));
                    break;
                }
                break;
            case 24:
                new rh5(context).show();
                break;
            case 25:
                k11.w(context, pf6.M0(2131743835, null), false);
                break;
            case 26:
                k11.w(context, pf6.M0(2131743835, null), false);
                break;
            case 27:
                new bxc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new rc((byte) 10));
                break;
            case 28:
                k11.u(context, pf6.M0(2131742487, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ yg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
