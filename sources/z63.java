// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z63 implements w05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w05
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((td1) obj2).resumeWith(rdeVar);
                break;
        }
        return rdeVar;
    }
}
