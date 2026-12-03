// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vbb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ vbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wdb wdbVar = wbbVar.c;
                wdbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = wdbVar.c0;
                int i = zg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                wbbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                pkc pkcVar = (pkc) obj;
                wbbVar.G = pkcVar;
                wbbVar.F.r0 = pkcVar;
                wbbVar.E = pkcVar.r / 1000;
                if (!pkcVar.b()) {
                    if (new File(wbbVar.F.r0.o).renameTo(new File(wbbVar.e))) {
                        qe4.H(wbbVar.N.a).j0(false, 33554432, wbbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().i0(wbbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}
