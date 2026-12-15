// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z43 implements vv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jc1) obj2).resumeWith(qjcVar);
                break;
        }
        return qjcVar;
    }
}
