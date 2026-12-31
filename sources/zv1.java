// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ wj5 c;

    public /* synthetic */ zv1(ChatActivityEnterView chatActivityEnterView, wj5 wj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = wj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                pm.F2(wj5Var);
                if (chatActivityEnterView.I6 == wj5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(wj5Var);
                break;
        }
    }
}
