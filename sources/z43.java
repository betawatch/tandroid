// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z43 implements sv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jc1) obj2).resumeWith(mjcVar);
                break;
        }
        return mjcVar;
    }
}
