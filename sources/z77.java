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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z77 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e87 b;

    public /* synthetic */ z77(e87 e87Var, byte b) {
        this.a = b;
        this.b = e87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        e87 e87Var = this.b;
        switch (b) {
            case 0:
                Context context = e87Var.s;
                AccessibilityManager accessibilityManager = e87Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            e87Var.dismiss();
                            break;
                        }
                    } else {
                        ti4 ti4Var = e87Var.m0;
                        if (ti4Var != null && (playbackStateCompat = e87Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    ti4Var.o().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    ti4Var.o().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                ti4Var.o().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(z77.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (e87Var.r.g()) {
                        n97 n97Var = e87Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        n97Var.getClass();
                        n97.j(i2);
                    }
                    e87Var.dismiss();
                    break;
                }
                break;
            case 1:
                e87Var.dismiss();
                break;
            case 2:
                ti4 ti4Var2 = e87Var.m0;
                if (ti4Var2 != null && (sessionActivity = ((a) ti4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        e87Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = e87Var.y0;
                e87Var.y0 = !z;
                if (!z) {
                    e87Var.Y.setVisibility(0);
                }
                e87Var.E0 = e87Var.y0 ? e87Var.F0 : e87Var.G0;
                e87Var.t(true);
                break;
        }
    }
}
