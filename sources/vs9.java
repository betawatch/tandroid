// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot9 b;

    public /* synthetic */ vs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = ot9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !st9.d()) {
                    st9.e(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = ot9Var.x;
                if (!ot9Var.u0 && !ot9Var.J0) {
                    if (fd2.w(14, ot9Var.d)) {
                        textView.setText(gl.T2(sc6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = ot9Var.d;
                        textView.setText(sc6.a0(null, null, 2131747885, chat != null ? chat.title : ""));
                    }
                    ot9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    km8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!ot9Var.J0) {
                    gl.e3(ot9Var.N0, 2000L);
                    if (ot9Var.u0 && !ot9Var.T && !ot9Var.I0 && ot9Var.s0 && l96.e(512) && (bitmap = ot9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = ot9.b(0, bitmap);
                        int b3 = ot9.b(2, bitmap);
                        bitmap.recycle();
                        int i = ot9Var.z0;
                        int i2 = ot9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            ot9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            ot9Var.C0 = i2;
                            ot9Var.D0 = b2;
                            ot9Var.E0 = b3;
                            ot9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                ot9Var.q();
                break;
            case 5:
                ot9Var.dismiss();
                break;
            case 6:
                ot9Var.a0 = false;
                ot9Var.k(!ot9Var.n0, true);
                break;
            case 7:
                if (!ot9Var.K.I) {
                    ot9Var.k(false, true);
                    break;
                } else {
                    ot9Var.j();
                    break;
                }
            default:
                ot9 ot9Var2 = ot9.Q0;
                ot9Var.u();
                break;
        }
    }
}
