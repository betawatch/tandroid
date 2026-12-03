// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wy1 implements View.OnKeyListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public wy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d3, code lost:
    
        if (r7.getAction() != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        if (r4.O2 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        r4.E1();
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
            chatActivityEnterView.E0 = keyEvent.isShiftPressed();
            chatActivityEnterView.D0 = keyEvent.isCtrlPressed();
        }
        if (i == 4 && !chatActivityEnterView.o3 && chatActivityEnterView.U0() && keyEvent.getAction() == 1) {
            if (oy2.g0 != null && oy2.e().E) {
                oy2.e().c();
                return true;
            }
            if (chatActivityEnterView.U2 != 1 || chatActivityEnterView.b3 == null) {
                if (keyEvent.getAction() == 1) {
                    if (chatActivityEnterView.U2 == 1 && chatActivityEnterView.b3 != null) {
                        zg7.s1(chatActivityEnterView.R).Y3.edit().putInt("hidekeyboard_" + chatActivityEnterView.F3, chatActivityEnterView.b3.e1()).commit();
                    }
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.Z1(0, true);
                        oz1 oz1Var = chatActivityEnterView.V0;
                        if (oz1Var != null) {
                            oz1Var.r(true);
                        }
                        chatActivityEnterView.F0.requestFocus();
                        return true;
                    }
                    if (chatActivityEnterView.o4) {
                        chatActivityEnterView.a2(false, true, false, true);
                        return true;
                    }
                    if (chatActivityEnterView.q4 == null) {
                        if (chatActivityEnterView.b3 != null && chatActivityEnterView.U2 != 1 && TextUtils.isEmpty(chatActivityEnterView.F0.getTextToUse())) {
                            chatActivityEnterView.i2(1, 1, true, true);
                            return true;
                        }
                        chatActivityEnterView.i2(0, 0, true, false);
                    }
                }
                return true;
            }
        } else if (i == 66 && !keyEvent.isShiftPressed()) {
            if (chatActivityEnterView.q3) {
            }
        }
        return false;
    }
}
