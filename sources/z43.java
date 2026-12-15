// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z43 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jc1) obj2).resumeWith(ojcVar);
                break;
        }
        return ojcVar;
    }
}
