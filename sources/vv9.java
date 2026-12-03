// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow9 b;

    public /* synthetic */ vv9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = ow9Var.a;
                Typeface typeface = pl.a;
                if (Settings.canDrawOverlays(launchActivity) && !tw9.e()) {
                    tw9.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = ow9Var.x;
                if (!ow9Var.u0 && !ow9Var.J0) {
                    if (oe2.w(14, ow9Var.d)) {
                        textView.setText(pl.U2(qf6.M0(2131747881, null)));
                    } else {
                        TLRPC.Chat chat = ow9Var.d;
                        textView.setText(qf6.a0(null, null, 2131747880, chat != null ? chat.title : ""));
                    }
                    ow9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    op8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!ow9Var.J0) {
                    pl.f3(ow9Var.N0, 2000L);
                    if (ow9Var.u0 && !ow9Var.T && !ow9Var.I0 && ow9Var.s0 && hc6.e(512) && (bitmap = ow9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = ow9.b(0, bitmap);
                        int b3 = ow9.b(2, bitmap);
                        bitmap.recycle();
                        int i = ow9Var.z0;
                        int i2 = ow9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            ow9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            ow9Var.C0 = i2;
                            ow9Var.D0 = b2;
                            ow9Var.E0 = b3;
                            ow9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                ow9Var.q();
                break;
            case 5:
                ow9Var.dismiss();
                break;
            case 6:
                ow9Var.a0 = false;
                ow9Var.k(!ow9Var.n0, true);
                break;
            case 7:
                if (!ow9Var.K.I) {
                    ow9Var.k(false, true);
                    break;
                } else {
                    ow9Var.j();
                    break;
                }
            default:
                ow9 ow9Var2 = ow9.Q0;
                ow9Var.u();
                break;
        }
    }
}
