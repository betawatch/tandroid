// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wy1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fk7 fk7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(z);
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.l2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.m2.setVisibility(8);
                    break;
                }
                break;
            default:
                float f4 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                my1 my1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean L1 = chatActivityEnterView2.L1(false, 0, 0, 0L, true);
                if (!z && (fk7Var = chatActivityEnterView2.P0) != null) {
                    fk7Var.f(!L1);
                    chatActivityEnterView2.P0 = null;
                    break;
                } else {
                    chatActivityEnterView2.q6 = !L1;
                    cn.r(my1Var);
                    cn.h3(my1Var, 500L);
                    break;
                }
                break;
        }
    }
}
