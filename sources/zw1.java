// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zw1(int i, int i2, long j, String str, boolean z) {
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = j;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).L1(this.c, this.b, this.e, this.d, false);
                break;
            default:
                final String str = (String) obj;
                p6e p6eVar = new p6e();
                p6eVar.slug = str;
                final int i = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                final int i2 = this.e;
                final long j = this.d;
                final boolean z = this.c;
                connectionsManager.sendRequest(p6eVar, new RequestDelegate() { // from class: x18
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new ax1(tLObject, i, z, j, i2, str));
                    }
                });
                break;
        }
    }

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.c = z;
        this.b = i;
        this.e = i2;
        this.d = j;
    }
}
