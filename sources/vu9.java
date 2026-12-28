// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vu9 implements uv7 {
    public final int a;
    public final String b;
    public boolean c;

    public vu9(String str, int i) {
        this.a = i;
        this.b = str;
        yv7.f(i).a(this, yv7.W1);
        yv7.f(i).a(this, yv7.X1);
        og4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        yv7.f(i).n(this, yv7.W1);
        yv7.f(i).n(this, yv7.X1);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            p3c p3cVar = (p3c) objArr[1];
            pnd pndVar = new pnd();
            pndVar.file = p3cVar;
            pndVar.file_name = p3cVar.name;
            String F = og4.F(new File(p3cVar.name));
            pndVar.mime_type = F;
            if ("ogg".equals(F)) {
                pndVar.mime_type = "audio/ogg";
            } else {
                pndVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(pndVar, new wj5(this, (byte) 27));
        }
    }
}
