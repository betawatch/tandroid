// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ in5 c;

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, in5 in5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = in5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in5 in5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.V7;
                bm.F2(in5Var);
                if (chatActivityEnterView.F6 == in5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.V7;
                chatActivityEnterView.removeView(in5Var);
                break;
        }
    }
}
