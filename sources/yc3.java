// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yc3 extends dc6 implements a15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ td3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc3(td3 td3Var, byte b) {
        super(0);
        this.b = b;
        this.c = td3Var;
    }

    @Override // a15
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((yl4) this.c.j.getValue()).c;
            default:
                vl4 vl4Var = this.c.a;
                File canonicalFile = ((File) vl4Var.c.invoke()).getCanonicalFile();
                synchronized (vl4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = vl4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new yl4(canonicalFile, vl4Var.a, (j46) vl4Var.b.invoke(canonicalFile), new ul4(canonicalFile, (byte) 0));
        }
    }
}
