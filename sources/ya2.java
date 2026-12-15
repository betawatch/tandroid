// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya2 implements vd, tl7, jj6, ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb2 b;

    public /* synthetic */ ya2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override // jj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        fb2 fb2Var = this.b;
        TLRPC.ChatFull chatFull = fb2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        fb2Var.v0(false, true);
        fb2Var.getMessagesController().e3(0, fb2Var.w0, true);
    }

    @Override // ql7
    public final void n(boolean z) {
        boolean R1 = bm.R1();
        int i = rv7.s;
        fb2 fb2Var = this.b;
        if (R1) {
            fb2Var.getNotificationCenter().k(i, Long.valueOf(-fb2Var.w0));
        } else {
            fb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        fb2Var.finishFragment();
        fb2Var.getNotificationCenter().k(rv7.L2, Long.valueOf(-fb2Var.x0.id), null, fb2Var.x0, Boolean.valueOf(z));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                fb2Var.p0();
                break;
            case 1:
                fb2Var.finishFragment();
                break;
            case 2:
                fb2Var.p0();
                break;
            default:
                fb2Var.finishFragment();
                break;
        }
    }

    @Override // tl7
    public final void run(long j) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 4:
                fb2Var.z0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    fb2Var.w0 = j;
                    fb2Var.x0 = fb2Var.getMessagesController().M0(Long.valueOf(j));
                    fb2Var.O0 = false;
                    TLRPC.ChatFull chatFull = fb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    fb2Var.p0();
                    break;
                } else {
                    fb2Var.O0 = false;
                    break;
                }
        }
    }
}
