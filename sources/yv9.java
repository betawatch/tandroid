// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yv9 implements qv7 {
    public final int a;
    public final String b;
    public boolean c;

    public yv9(String str, int i) {
        this.a = i;
        this.b = str;
        uv7.f(i).a(this, uv7.W1);
        uv7.f(i).a(this, uv7.X1);
        xf4.H(i).j0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        uv7.f(i).n(this, uv7.W1);
        uv7.f(i).n(this, uv7.X1);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.W1) {
            byte b = 0;
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            TL_account.uploadRingtone uploadringtone = new TL_account.uploadRingtone();
            uploadringtone.file = inputFile;
            uploadringtone.file_name = inputFile.name;
            String E = xf4.E(new File(inputFile.name));
            uploadringtone.mime_type = E;
            if ("ogg".equals(E)) {
                uploadringtone.mime_type = "audio/ogg";
            } else {
                uploadringtone.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(uploadringtone, new xv9(this, b));
        }
    }
}
