// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
