// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x02 implements View.OnKeyListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public x02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d3, code lost:
    
        if (r7.getAction() != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        if (r4.R2 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        r4.K1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        return true;
     */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (keyEvent != null) {
            chatActivityEnterView.H0 = keyEvent.isShiftPressed();
            chatActivityEnterView.G0 = keyEvent.isCtrlPressed();
        }
        if (i == 4 && !chatActivityEnterView.r3 && chatActivityEnterView.Z0() && keyEvent.getAction() == 1) {
            if (p13.g0 != null && p13.e().E) {
                p13.e().c();
                return true;
            }
            if (chatActivityEnterView.X2 != 1 || chatActivityEnterView.e3 == null) {
                if (keyEvent.getAction() == 1) {
                    if (chatActivityEnterView.X2 == 1 && chatActivityEnterView.e3 != null) {
                        pq7.v1(chatActivityEnterView.U).d4.edit().putInt("hidekeyboard_" + chatActivityEnterView.I3, chatActivityEnterView.e3.i1()).commit();
                    }
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.f2(0, true);
                        q12 q12Var = chatActivityEnterView.Y0;
                        if (q12Var != null) {
                            q12Var.r(true);
                        }
                        chatActivityEnterView.I0.requestFocus();
                        return true;
                    }
                    if (chatActivityEnterView.r4) {
                        chatActivityEnterView.g2(false, true, false, true);
                        return true;
                    }
                    if (chatActivityEnterView.t4 == null) {
                        if (chatActivityEnterView.e3 != null && chatActivityEnterView.X2 != 1 && TextUtils.isEmpty(chatActivityEnterView.I0.getTextToUse())) {
                            chatActivityEnterView.o2(1, 1, true, true);
                            return true;
                        }
                        chatActivityEnterView.o2(0, 0, true, false);
                    }
                }
                return true;
            }
        } else if (i == 66 && !keyEvent.isShiftPressed()) {
            if (chatActivityEnterView.t3) {
            }
        }
        return false;
    }
}
