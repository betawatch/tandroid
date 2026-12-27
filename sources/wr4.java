// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wr4 implements u05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ wr4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // u05
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = mpg.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                xr4.b(a);
                return a;
            default:
                File a2 = mpg.a(context, "firebaseSessions/sessionDataStore.data");
                xr4.b(a2);
                return a2;
        }
    }
}
