// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w36 implements r88 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8a b;

    public /* synthetic */ w36(m8a m8aVar, byte b) {
        this.a = b;
        this.b = m8aVar;
    }

    @Override // r88
    public final void d(int i) {
        byte b = this.a;
        m8a m8aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    m8aVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    m8aVar.run();
                    break;
                }
                break;
        }
    }
}
