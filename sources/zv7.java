// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zv7 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zv7(dw7 dw7Var, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.b = dw7Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        dw7 dw7Var = this.b;
        switch (b) {
            case 0:
                return new zv7(dw7Var, o13Var, (byte) 0);
            default:
                return new zv7(dw7Var, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((zv7) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = qwa.b;
        dw7 dw7Var = this.b;
        c4h.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((qwa) dw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((qwa) dw7Var.i.getValue()).a));
        }
    }
}
