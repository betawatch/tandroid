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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v67 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a77 b;

    public /* synthetic */ v67(a77 a77Var, byte b) {
        this.a = b;
        this.b = a77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                Context context = a77Var.s;
                AccessibilityManager accessibilityManager = a77Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            a77Var.dismiss();
                            break;
                        }
                    } else {
                        bb4 bb4Var = a77Var.m0;
                        if (bb4Var != null && (playbackStateCompat = a77Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    bb4Var.v().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    bb4Var.v().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                bb4Var.v().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(v67.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (a77Var.r.g()) {
                        j87 j87Var = a77Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        j87Var.getClass();
                        j87.j(i2);
                    }
                    a77Var.dismiss();
                    break;
                }
                break;
            case 1:
                a77Var.dismiss();
                break;
            case 2:
                bb4 bb4Var2 = a77Var.m0;
                if (bb4Var2 != null && (sessionActivity = ((a) bb4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        a77Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = a77Var.y0;
                a77Var.y0 = !z;
                if (!z) {
                    a77Var.Y.setVisibility(0);
                }
                a77Var.E0 = a77Var.y0 ? a77Var.F0 : a77Var.G0;
                a77Var.t(true);
                break;
        }
    }
}
