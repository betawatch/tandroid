// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class z83 extends c26 implements qt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z83(u93 u93Var, byte b) {
        super(0);
        this.b = b;
        this.c = u93Var;
    }

    @Override // qt4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((bf4) this.c.j.getValue()).c;
            default:
                ye4 ye4Var = this.c.a;
                File canonicalFile = ((File) ye4Var.c.invoke()).getCanonicalFile();
                synchronized (ye4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ye4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new bf4(canonicalFile, ye4Var.a, (nu5) ye4Var.b.invoke(canonicalFile), new xe4(canonicalFile, (byte) 0));
        }
    }
}
