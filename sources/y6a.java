// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7a b;

    public /* synthetic */ y6a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = r7aVar.a;
                Typeface typeface = cm.a;
                if (Settings.canDrawOverlays(launchActivity) && !v7a.e()) {
                    v7a.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = r7aVar.x;
                if (!r7aVar.x0 && !r7aVar.M0) {
                    if (dg2.w(14, r7aVar.d)) {
                        textView.setText(cm.V2(on6.M0(2131747773, null)));
                    } else {
                        TLRPC.Chat chat = r7aVar.d;
                        textView.setText(on6.a0(null, null, 2131747772, chat != null ? chat.title : ""));
                    }
                    r7aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    wz8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!r7aVar.M0) {
                    cm.g3(r7aVar.Q0, 2000L);
                    if (r7aVar.x0 && !r7aVar.W && !r7aVar.L0 && r7aVar.v0 && fk6.e(512) && (bitmap = r7aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = r7a.b(0, bitmap);
                        int b3 = r7a.b(2, bitmap);
                        bitmap.recycle();
                        int i = r7aVar.C0;
                        int i2 = r7aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            r7aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            r7aVar.F0 = i2;
                            r7aVar.G0 = b2;
                            r7aVar.H0 = b3;
                            r7aVar.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                r7aVar.q();
                break;
            case 5:
                r7aVar.dismiss();
                break;
            case 6:
                r7aVar.d0 = false;
                r7aVar.k(!r7aVar.q0, true);
                break;
            case 7:
                if (!r7aVar.N.L) {
                    r7aVar.k(false, true);
                    break;
                } else {
                    r7aVar.j();
                    break;
                }
            default:
                r7a r7aVar2 = r7a.T0;
                r7aVar.u();
                break;
        }
    }
}
