// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y63 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((sd1) obj2).resumeWith(fceVar);
                break;
        }
        return fceVar;
    }
}
