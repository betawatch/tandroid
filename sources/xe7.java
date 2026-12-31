// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ g8d c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xe7(gg7 gg7Var, g8d g8dVar, boolean z, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = g8dVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new xe7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.d4(this.c, this.d);
                break;
        }
    }
}
