// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ug7 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ ug7 w;

    public /* synthetic */ wq1(zw1 zw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, ug7 ug7Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, ug7 ug7Var2, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = ug7Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = ug7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zw1 zw1Var = this.b;
                zw1Var.F6(new wq1(zw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                zw1 zw1Var2 = this.b;
                if (this.c == zw1Var2.qd) {
                    zw1Var2.sd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            ep7.g5(on6.M0(2131752413, null), zw1Var2);
                            zw1Var2.td = 0;
                            zw1Var2.ud = false;
                            zw1Var2.D0.m1();
                            break;
                        }
                    } else {
                        zw1Var2.xd = (TLRPC.messages_Messages) tLObject;
                    }
                    zw1Var2.Ta(zw1Var2.wd, zw1Var2.xd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}
