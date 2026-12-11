// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements ud, tk7, li6, qk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb2 b;

    public /* synthetic */ va2(cb2 cb2Var, byte b) {
        this.a = b;
        this.b = cb2Var;
    }

    @Override // li6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        cb2 cb2Var = this.b;
        TLRPC.ChatFull chatFull = cb2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        cb2Var.v0(false, true);
        cb2Var.getMessagesController().e3(0, cb2Var.w0, true);
    }

    @Override // qk7
    public final void f(boolean z) {
        boolean R1 = am.R1();
        int i = ru7.s;
        cb2 cb2Var = this.b;
        if (R1) {
            cb2Var.getNotificationCenter().k(i, Long.valueOf(-cb2Var.w0));
        } else {
            cb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        cb2Var.finishFragment();
        cb2Var.getNotificationCenter().k(ru7.L2, Long.valueOf(-cb2Var.x0.id), null, cb2Var.x0, Boolean.valueOf(z));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 0:
                cb2Var.p0();
                break;
            case 1:
                cb2Var.finishFragment();
                break;
            case 2:
                cb2Var.p0();
                break;
            default:
                cb2Var.finishFragment();
                break;
        }
    }

    @Override // tk7
    public final void run(long j) {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 4:
                cb2Var.z0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    cb2Var.w0 = j;
                    cb2Var.x0 = cb2Var.getMessagesController().M0(Long.valueOf(j));
                    cb2Var.O0 = false;
                    TLRPC.ChatFull chatFull = cb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    cb2Var.p0();
                    break;
                } else {
                    cb2Var.O0 = false;
                    break;
                }
        }
    }
}
