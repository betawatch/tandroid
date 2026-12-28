// default package

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z20 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ z20(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!MediaController.x().E0) {
                    if (!MediaController.x().G()) {
                        MediaController.x().P(MediaController.x().y0, true);
                        break;
                    } else {
                        MediaController.x().Q(MediaController.x().y0);
                        break;
                    }
                }
                break;
            case 1:
                break;
            case 2:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    break;
                }
                break;
            case 3:
                z35.c1(false, null);
                break;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                break;
            case 5:
            case 6:
                break;
            case 7:
                float[] fArr = FragmentContextView.Z0;
                MediaController x = MediaController.x();
                ccf ccfVar = x.I0;
                if (ccfVar != null) {
                    ccfVar.r0(false);
                }
                x.l0();
                x.h();
                xa7 xa7Var = x.y0;
                if (xa7Var != null) {
                    yv7 f = yv7.f(xa7Var.K1);
                    xa7 xa7Var2 = x.y0;
                    f.k(yv7.i2, Integer.valueOf(xa7Var2 != null ? xa7Var2.j1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.I1;
                break;
            case 10:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new cof());
                    break;
                }
                break;
            case 11:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new cof());
                    break;
                }
                break;
            case 12:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 13:
                RectF rectF = ProfileActivity.o7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    tg4.g(e, true);
                    return;
                }
            case 14:
            case 15:
                break;
            case 16:
                ((ni2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    eif.b();
                    break;
                } else {
                    sharedInstance.hangUp();
                    break;
                }
        }
    }

    public /* synthetic */ z20(Object obj, byte b) {
        this.a = b;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
