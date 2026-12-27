// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vt1 extends pe7 {
    public boolean c0;
    public final /* synthetic */ qx1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(qx1 qx1Var, Context context, long j, long j2, qx1 qx1Var2, bqd bqdVar) {
        super(context, j, j2, qx1Var2, bqdVar);
        this.d0 = qx1Var;
        this.c0 = true;
    }

    @Override // pe7
    public final boolean a() {
        qx1 qx1Var = this.d0;
        return qx1Var.X.getVisibility() != 0 || qx1Var.G3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pe7
    public final void j() {
        this.d0.td();
    }

    @Override // pe7
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        qx1 qx1Var = this.d0;
        if (qx1Var.getParentActivity() == null || botInlineResult.content == null) {
            return;
        }
        if (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) && !botInlineResult.type.equals("web_player_video")) {
            qx1Var.Za(0, botInlineResult.content.url, null, null, false);
            return;
        }
        int[] k1 = hh7.k1(botInlineResult);
        fs1 fs1Var = qx1Var.sb;
        String str = botInlineResult.title;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = botInlineResult.description;
        String str4 = botInlineResult.content.url;
        h24.E0(qx1Var, null, fs1Var, str2, str3, str4, str4, k1[0], k1[1], -1, qx1Var.g8());
    }

    @Override // pe7
    public final void l(boolean z) {
        String M0;
        qx1 qx1Var = this.d0;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            ge7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                M0 = user.bot_inline_placeholder;
            } else {
                String str = adapter.u0;
                M0 = (str == null || !str.equals("gif")) ? null : oo6.M0(2131745326, null);
            }
            du1Var.setCaption(M0);
            vz1 vz1Var = qx1Var.e0.H2;
            if (vz1Var != null) {
                if (!z) {
                    vz1Var.e = false;
                    return;
                }
                vz1Var.e = true;
                vz1Var.b = System.currentTimeMillis();
                vz1Var.invalidateSelf();
            }
        }
    }

    @Override // pe7
    public final void m() {
        qx1 qx1Var = this.d0;
        if (qx1Var.w5 && ((getAdapter().V == null || qx1Var.x5 || qx1Var.y5) && qx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = wp7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.Na, qx1Var.getParentActivity());
                String M0 = oo6.M0(R.string.AppName, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131745256, null);
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                qx1Var.showDialog(dfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        qx1Var.td();
    }

    @Override // pe7
    public final void n(boolean z) {
        if (this.c0 != z) {
            qx1 qx1Var = this.d0;
            an.U3(qx1Var.w1, !qx1Var.isInPreviewMode() && z, false);
            this.c0 = z;
        }
    }
}
