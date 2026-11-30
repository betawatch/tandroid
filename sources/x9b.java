// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x9b implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9b b;

    public /* synthetic */ x9b(y9b y9bVar, byte b) {
        this.a = b;
        this.b = y9bVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        y9b y9bVar = this.b;
        switch (b) {
            case 0:
                zbb zbbVar = y9bVar.c;
                zbbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = zbbVar.c0;
                int i = ef7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                y9bVar.c(tL_inputFileStoryDocument);
                break;
            default:
                nic nicVar = (nic) obj;
                y9bVar.G = nicVar;
                y9bVar.F.r0 = nicVar;
                y9bVar.E = nicVar.r / 1000;
                if (!nicVar.b()) {
                    if (new File(y9bVar.F.r0.o).renameTo(new File(y9bVar.e))) {
                        zc4.H(y9bVar.N.a).i0(false, 33554432, y9bVar.e, false);
                        break;
                    }
                } else {
                    MediaController.z().j0(y9bVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}
