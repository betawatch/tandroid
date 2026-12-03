// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ xw1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sa7 sa7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView.e2(z);
                break;
            case 1:
                int i2 = ChatActivityEnterView.Y7;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.Y7;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    break;
                }
                break;
            default:
                int i4 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ow1 ow1Var = chatActivityEnterView2.q6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean F1 = chatActivityEnterView2.F1(false, 0, 0, 0L, true);
                if (!z && (sa7Var = chatActivityEnterView2.M0) != null) {
                    sa7Var.f(!F1);
                    chatActivityEnterView2.M0 = null;
                    break;
                } else {
                    chatActivityEnterView2.p6 = !F1;
                    ol.r(ow1Var);
                    ol.e3(ow1Var, 500L);
                    break;
                }
                break;
        }
    }
}
