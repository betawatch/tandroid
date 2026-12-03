// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ek5 c;

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, ek5 ek5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ek5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                ol.C2(ek5Var);
                if (chatActivityEnterView.H6 == ek5Var) {
                    chatActivityEnterView.H6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(ek5Var);
                break;
        }
    }
}
