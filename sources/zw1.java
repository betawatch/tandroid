// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ok5 c;

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, ok5 ok5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ok5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok5 ok5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                pl.D2(ok5Var);
                if (chatActivityEnterView.H6 == ok5Var) {
                    chatActivityEnterView.H6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(ok5Var);
                break;
        }
    }
}
