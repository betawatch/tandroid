// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vr4 implements t05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ vr4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // t05
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = dog.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                wr4.b(a);
                return a;
            default:
                File a2 = dog.a(context, "firebaseSessions/sessionDataStore.data");
                wr4.b(a2);
                return a2;
        }
    }
}
