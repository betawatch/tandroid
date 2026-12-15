// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfb implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ agb b;

    public /* synthetic */ zfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                dib dibVar = agbVar.c;
                dibVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = dibVar.c0;
                int i = lj7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                agbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                xoc xocVar = (xoc) obj;
                agbVar.G = xocVar;
                agbVar.F.r0 = xocVar;
                agbVar.E = xocVar.r / 1000;
                if (!xocVar.b()) {
                    if (new File(agbVar.F.r0.o).renameTo(new File(agbVar.e))) {
                        wf4.H(agbVar.N.a).j0(false, 33554432, agbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().e0(agbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}
