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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c17 b;

    public /* synthetic */ x07(c17 c17Var, byte b) {
        this.a = b;
        this.b = c17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        c17 c17Var = this.b;
        switch (b) {
            case 0:
                Context context = c17Var.s;
                AccessibilityManager accessibilityManager = c17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            c17Var.dismiss();
                            break;
                        }
                    } else {
                        vt4 vt4Var = c17Var.j0;
                        if (vt4Var != null && (playbackStateCompat = c17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    vt4Var.M().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    vt4Var.M().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                vt4Var.M().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(x07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (c17Var.r.g()) {
                        l27 l27Var = c17Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        l27Var.getClass();
                        l27.j(i2);
                    }
                    c17Var.dismiss();
                    break;
                }
                break;
            case 1:
                c17Var.dismiss();
                break;
            case 2:
                vt4 vt4Var2 = c17Var.j0;
                if (vt4Var2 != null && (sessionActivity = ((a) vt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        c17Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = c17Var.v0;
                c17Var.v0 = !z;
                if (!z) {
                    c17Var.V.setVisibility(0);
                }
                c17Var.B0 = c17Var.v0 ? c17Var.C0 : c17Var.D0;
                c17Var.t(true);
                break;
        }
    }
}
