// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wo7 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo7(ap7 ap7Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.b = ap7Var;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        ap7 ap7Var = this.b;
        switch (b) {
            case 0:
                return new wo7(ap7Var, gz2Var, (byte) 0);
            default:
                return new wo7(ap7Var, gz2Var, (byte) 1);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((wo7) create(b03Var, gz2Var)).invokeSuspend(whcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = cna.b;
        ap7 ap7Var = this.b;
        f7f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((cna) ap7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((cna) ap7Var.i.getValue()).a));
        }
    }
}
