// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfb implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wfb b;

    public /* synthetic */ vfb(wfb wfbVar, byte b) {
        this.a = b;
        this.b = wfbVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        wfb wfbVar = this.b;
        switch (b) {
            case 0:
                fib fibVar = wfbVar.c;
                fibVar.c0 = (TLRPC.Document) obj;
                r6c r6cVar = new r6c();
                TLRPC.Document document = fibVar.c0;
                int i = mk7.A5;
                z5c z5cVar = new z5c((byte) 0);
                z5cVar.id = document.id;
                z5cVar.access_hash = document.access_hash;
                z5cVar.file_reference = document.file_reference;
                r6cVar.doc = z5cVar;
                wfbVar.c(r6cVar);
                break;
            default:
                ydf ydfVar = (ydf) obj;
                wfbVar.J = ydfVar;
                wfbVar.I.r0 = ydfVar;
                wfbVar.H = ydfVar.r / 1000;
                if (!ydfVar.b()) {
                    if (new File(wfbVar.I.r0.o).renameTo(new File(wfbVar.e))) {
                        pg4.I(wfbVar.Q.a).k0(false, 33554432, wfbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(wfbVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}
