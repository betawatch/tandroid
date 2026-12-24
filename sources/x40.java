// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ x40(z40 z40Var, String str, byte b) {
        this.a = b;
        this.b = z40Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z40 z40Var = this.b;
                String str = this.c;
                z40Var.f = null;
                cn.g3(new x40(z40Var, str, (byte) 1));
                break;
            default:
                z40 z40Var2 = this.b;
                String str2 = this.c;
                z40Var2.getClass();
                Utilities.g.b(new y40(z40Var2, str2, new ArrayList(z40Var2.n.p2)));
                break;
        }
    }
}
