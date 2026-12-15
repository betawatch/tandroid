// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ zt7(int i, qmc qmcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = qmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qmc qmcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: au7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qmc qmcVar2 = qmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? bu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                bu7.a(i2, p);
                                qmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    bu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (qmcVar2 != null) {
                                    qmcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: au7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        qmc qmcVar2 = qmcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                TL_feed.FeedSettings p = tLObject2 instanceof TL_feed.FeedMessages ? bu7.p((TL_feed.FeedMessages) tLObject2) : null;
                                bu7.a(i2, p);
                                qmcVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z) {
                                    bu7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (qmcVar2 != null) {
                                    qmcVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
