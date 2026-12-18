// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yq4 implements vz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ yq4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // vz4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = s3f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                zq4.b(a);
                return a;
            default:
                File a2 = s3f.a(context, "firebaseSessions/sessionDataStore.data");
                zq4.b(a2);
                return a2;
        }
    }
}
