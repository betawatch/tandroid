// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ yz1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                yz1 yz1Var = chatActivityEnterView.j4;
                if ((chatActivityEnterView.N0() && chatActivityEnterView.B()) || e.hasSheets(chatActivityEnterView.H3) || chatActivityEnterView.Q2 || chatActivityEnterView.I0 == null || !chatActivityEnterView.c4 || chatActivityEnterView.r3 || an.D || an.E) {
                    return;
                }
                s12 s12Var = chatActivityEnterView.R3;
                if (s12Var != null) {
                    s12Var.F0();
                }
                chatActivityEnterView.I0.requestFocus();
                an.J3(chatActivityEnterView.I0);
                an.r(yz1Var);
                an.i3(yz1Var, 100L);
                return;
            case 1:
                eu3 eu3Var = chatActivityEnterView.B6;
                if (eu3Var == null || !eu3Var.d) {
                    j = 0;
                } else {
                    long j3 = eu3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + eu3Var.a + (eu3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    an.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                eu3 eu3Var2 = chatActivityEnterView.B6;
                if (eu3Var2 != null) {
                    eu3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    an.i3(new az1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                wz1 wz1Var = chatActivityEnterView.N0;
                if (chatActivityEnterView.Q2 || chatActivityEnterView.x3 || chatActivityEnterView.I0 == null || wz1Var == null) {
                    return;
                }
                mt3 mt3Var = chatActivityEnterView.m1;
                if (mt3Var == null || !mt3Var.s()) {
                    if (chatActivityEnterView.I0.length() == 0) {
                        return;
                    }
                    if (wz1Var.getVisibility() == 0 && wz1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                        chatActivityEnterView.q1(wz1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Y6 + 1;
                chatActivityEnterView.Y6 = i;
                if (i < 40) {
                    an.i3(this, 50L);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.Z0;
                if (animatorSet == null || animatorSet.isRunning()) {
                    return;
                }
                chatActivityEnterView.Z0.start();
                return;
        }
    }
}
