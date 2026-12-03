// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ fk5 c;

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, fk5 fk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = fk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fk5 fk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                ol.C2(fk5Var);
                if (chatActivityEnterView.H6 == fk5Var) {
                    chatActivityEnterView.H6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(fk5Var);
                break;
        }
    }
}
