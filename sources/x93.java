// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x93 extends m36 implements yu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x93(sa3 sa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = sa3Var;
    }

    @Override // yu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((lg4) this.c.j.getValue()).c;
            default:
                ig4 ig4Var = this.c.a;
                File canonicalFile = ((File) ig4Var.c.invoke()).getCanonicalFile();
                synchronized (ig4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ig4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new lg4(canonicalFile, ig4Var.a, (wv5) ig4Var.b.invoke(canonicalFile), new hg4(canonicalFile, (byte) 0));
        }
    }
}
