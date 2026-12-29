// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ y1d c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ yga(oha ohaVar, y1d y1dVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = y1dVar;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        y1d y1dVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().d4(y1dVar, false);
                nm.h3(new sfa(ohaVar, message, z, (byte) 0));
                break;
            default:
                ohaVar.getMessagesController().d4(y1dVar, false);
                nm.h3(new sfa(ohaVar, message, z, (byte) 1));
                break;
        }
    }
}
