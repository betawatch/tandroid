// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z43 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jc1) obj2).resumeWith(fjcVar);
                break;
        }
        return fjcVar;
    }
}
