// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ns5 c;

    public /* synthetic */ vy1(ChatActivityEnterView chatActivityEnterView, ns5 ns5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ns5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                an.F2(ns5Var);
                if (chatActivityEnterView.I6 == ns5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ns5Var);
                break;
        }
    }
}
