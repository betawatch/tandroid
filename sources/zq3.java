// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zq3 implements Runnable {
    public final boolean a;
    public final zq5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public zq3(int i, zq5 zq5Var) {
        this.a = i;
        this.b = zq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
