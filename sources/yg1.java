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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                l11.u(context, ag6.M0(2131752473, null));
                break;
            case 1:
                lvb.J(context, false);
                break;
            case 2:
                new ai5(context).show();
                break;
            case 3:
                ue5.k(context);
                break;
            case 4:
                l11.u(context, ag6.M0(2131744564, null));
                break;
            case 5:
                Activity X = pl.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? g19.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new yg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new yg1(context, (byte) 8));
                break;
            case 8:
                jpd.b(context, new qc(b2), jpd.a, false);
                break;
            case 9:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                l11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new ai5(context).show();
                break;
            case 16:
                l11.u(context, ag6.M0(2131744564, null));
                break;
            case 17:
                l11.u(context, ag6.M0(2131744564, null));
                break;
            case 18:
                l11.u(context, ag6.M0(2131747408, null));
                break;
            case 19:
                l11.u(context, ag6.M0(2131744617, null));
                break;
            case 20:
                l11.u(context, ag6.M0(2131744564, null));
                break;
            case 21:
                l11.u(context, ag6.M0(2131744642, null));
                break;
            case 22:
                Activity X2 = pl.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, u86.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = pl.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, u86.g1(9)));
                    break;
                }
                break;
            case 24:
                new ai5(context).show();
                break;
            case 25:
                l11.w(context, ag6.M0(2131743790, null), false);
                break;
            case 26:
                l11.w(context, ag6.M0(2131743790, null), false);
                break;
            case 27:
                new ryc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new sc((byte) 10));
                break;
            case 28:
                l11.u(context, ag6.M0(2131742442, null));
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
