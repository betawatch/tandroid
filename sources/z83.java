// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class z83 extends d26 implements rt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z83(u93 u93Var, byte b) {
        super(0);
        this.b = b;
        this.c = u93Var;
    }

    @Override // rt4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((cf4) this.c.j.getValue()).c;
            default:
                ze4 ze4Var = this.c.a;
                File canonicalFile = ((File) ze4Var.c.invoke()).getCanonicalFile();
                synchronized (ze4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ze4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new cf4(canonicalFile, ze4Var.a, (ou5) ze4Var.b.invoke(canonicalFile), new ye4(canonicalFile, (byte) 0));
        }
    }
}
