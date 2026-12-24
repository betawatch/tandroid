// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class whb implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;

    public /* synthetic */ whb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                hkb hkbVar = xhbVar.c;
                hkbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = hkbVar.c0;
                int i = pk7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                xhbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                fsc fscVar = (fsc) obj;
                xhbVar.G = fscVar;
                xhbVar.F.r0 = fscVar;
                xhbVar.E = fscVar.r / 1000;
                if (!fscVar.b()) {
                    if (new File(xhbVar.F.r0.o).renameTo(new File(xhbVar.e))) {
                        uf4.I(xhbVar.N.a).k0(false, 33554432, xhbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().e0(xhbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}
