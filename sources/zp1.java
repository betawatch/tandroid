// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ db7 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ db7 w;

    public /* synthetic */ zp1(gw1 gw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, db7 db7Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, db7 db7Var2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = db7Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = db7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                gw1Var.y6(new zp1(gw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                gw1 gw1Var2 = this.b;
                if (this.c == gw1Var2.md) {
                    gw1Var2.od = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            oj7.g5(ki6.M0(2131752413, null), gw1Var2);
                            gw1Var2.pd = 0;
                            gw1Var2.qd = false;
                            gw1Var2.A0.m1();
                            break;
                        }
                    } else {
                        gw1Var2.td = (TLRPC.messages_Messages) tLObject;
                    }
                    gw1Var2.Ma(gw1Var2.sd, gw1Var2.td, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}
