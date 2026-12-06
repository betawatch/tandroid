// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ k97 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ k97 w;

    public /* synthetic */ yp1(gw1 gw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, k97 k97Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, k97 k97Var2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = k97Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = k97Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                gw1Var.z6(new yp1(gw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                gw1 gw1Var2 = this.b;
                if (this.c == gw1Var2.jd) {
                    gw1Var2.ld = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            qh7.g5(fg6.M0(2131752412, null), gw1Var2);
                            gw1Var2.md = 0;
                            gw1Var2.nd = false;
                            gw1Var2.A0.m1();
                            break;
                        }
                    } else {
                        gw1Var2.qd = (TLRPC.messages_Messages) tLObject;
                    }
                    gw1Var2.Pa(gw1Var2.pd, gw1Var2.qd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}
