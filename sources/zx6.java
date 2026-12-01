// default package

import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zx6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey6 b;

    public /* synthetic */ zx6(ey6 ey6Var, byte b) {
        this.a = b;
        this.b = ey6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        ey6 ey6Var = this.b;
        switch (b) {
            case 0:
                Context context = ey6Var.s;
                AccessibilityManager accessibilityManager = ey6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            ey6Var.dismiss();
                            break;
                        }
                    } else {
                        zo4 zo4Var = ey6Var.j0;
                        if (zo4Var != null && (playbackStateCompat = ey6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    zo4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    zo4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                zo4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(zx6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (ey6Var.r.g()) {
                        oz6 oz6Var = ey6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        oz6Var.getClass();
                        oz6.j(i2);
                    }
                    ey6Var.dismiss();
                    break;
                }
                break;
            case 1:
                ey6Var.dismiss();
                break;
            case 2:
                zo4 zo4Var2 = ey6Var.j0;
                if (zo4Var2 != null && (sessionActivity = ((a) zo4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        ey6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = ey6Var.v0;
                ey6Var.v0 = !z;
                if (!z) {
                    ey6Var.V.setVisibility(0);
                }
                ey6Var.B0 = ey6Var.v0 ? ey6Var.C0 : ey6Var.D0;
                ey6Var.t(true);
                break;
        }
    }
}
