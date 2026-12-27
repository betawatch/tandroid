// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wt1 extends df7 {
    public boolean c0;
    public final /* synthetic */ rx1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt1(rx1 rx1Var, Context context, long j, long j2, rx1 rx1Var2, krd krdVar) {
        super(context, j, j2, rx1Var2, krdVar);
        this.d0 = rx1Var;
        this.c0 = true;
    }

    @Override // df7
    public final boolean a() {
        rx1 rx1Var = this.d0;
        return rx1Var.X.getVisibility() != 0 || rx1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // df7
    public final void j() {
        this.d0.td();
    }

    @Override // df7
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        rx1 rx1Var = this.d0;
        if (rx1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            rx1Var.Za(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] k1 = vh7.k1(botInlineResult);
        gs1 gs1Var = rx1Var.sb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        i24.E0(rx1Var, null, gs1Var, str2, str3, str4, str4, k1[0], k1[1], -1, rx1Var.g8());
    }

    @Override // df7
    public final void l(boolean z) {
        String M0;
        rx1 rx1Var = this.d0;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            ue7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : qo6.M0(2131745326, null);
            }
            eu1Var.setCaption(M0);
            wz1 wz1Var = rx1Var.e0.H2;
            if (wz1Var != null) {
                if (!z) {
                    wz1Var.e = false;
                    return;
                }
                wz1Var.e = true;
                wz1Var.b = System.currentTimeMillis();
                wz1Var.invalidateSelf();
            }
        }
    }

    @Override // df7
    public final void m() {
        rx1 rx1Var = this.d0;
        if (rx1Var.w5 && ((getAdapter().V == null || rx1Var.x5 || rx1Var.y5) && rx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                String M0 = qo6.M0(R.string.AppName, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745256, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                rx1Var.showDialog(dfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        rx1Var.td();
    }

    @Override // df7
    public final void n(boolean z) {
        if (this.c0 != z) {
            rx1 rx1Var = this.d0;
            an.U3(rx1Var.w1, !rx1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
