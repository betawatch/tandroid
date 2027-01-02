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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ wg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                i4h.u(context, md6.M0(2131752443, null));
                break;
            case 1:
                eve.H(context, false);
                break;
            case 2:
                new ln2(context).show();
                break;
            case 3:
                ad5.k(context);
                break;
            case 4:
                i4h.u(context, md6.M0(2131744380, null));
                break;
            case 5:
                Activity X = pm.X(context);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? iw8.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new wg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new wg1(context, (byte) 8));
                break;
            case 8:
                vpg.b(context, new mc(b2), vpg.a, false);
                break;
            case 9:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                i4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new ln2(context).show();
                break;
            case 16:
                i4h.u(context, md6.M0(2131744380, null));
                break;
            case 17:
                i4h.u(context, md6.M0(2131747266, null));
                break;
            case 18:
                i4h.u(context, md6.M0(2131744380, null));
                break;
            case 19:
                i4h.u(context, md6.M0(2131744433, null));
                break;
            case 20:
                i4h.u(context, md6.M0(2131744380, null));
                break;
            case 21:
                i4h.u(context, md6.M0(2131744458, null));
                break;
            case 22:
                Activity X2 = pm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, u56.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = pm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, u56.h1(9)));
                    break;
                }
                break;
            case 24:
                new ln2(context).show();
                break;
            case 25:
                i4h.w(context, md6.M0(2131743547, null), false);
                break;
            case 26:
                i4h.w(context, md6.M0(2131743547, null), false);
                break;
            case 27:
                new uzf(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new ud((byte) 10));
                break;
            case 28:
                i4h.u(context, md6.M0(2131742190, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ wg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
