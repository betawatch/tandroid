// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vj4 implements ls4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ vj4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ls4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = msh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                wj4.b(a);
                return a;
            default:
                File a2 = msh.a(context, "firebaseSessions/sessionDataStore.data");
                wj4.b(a2);
                return a2;
        }
    }
}
