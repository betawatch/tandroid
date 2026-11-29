// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ vw1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r87 r87Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.g2(z);
                break;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.f8;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    break;
                }
                break;
            default:
                int i4 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ow1 ow1Var = chatActivityEnterView2.p6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean H1 = chatActivityEnterView2.H1(false, 0, 0, 0L, true);
                if (!z && (r87Var = chatActivityEnterView2.M0) != null) {
                    r87Var.f(!H1);
                    chatActivityEnterView2.M0 = null;
                    break;
                } else {
                    chatActivityEnterView2.o6 = !H1;
                    hm.r(ow1Var);
                    hm.d3(ow1Var, 500L);
                    break;
                }
                break;
        }
    }
}
