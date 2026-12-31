// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q32 b;
    public final /* synthetic */ String c;

    public /* synthetic */ va2(q32 q32Var, String str, byte b) {
        this.a = b;
        this.b = q32Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                q32 q32Var = this.b;
                String str = this.c;
                q32Var.getClass();
                pm.h3(new va2(q32Var, str, (byte) 1));
                break;
            default:
                q32 q32Var2 = this.b;
                String str2 = this.c;
                q32Var2.h = null;
                Utilities.g.b(new qo1((Object) q32Var2, str2, (Object) new ArrayList(((wa2) q32Var2.n).w), (byte) 16));
                break;
        }
    }
}
