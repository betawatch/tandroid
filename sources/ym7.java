// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ym7 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym7(cn7 cn7Var, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.b = cn7Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                return new ym7(cn7Var, xy2Var, (byte) 0);
            default:
                return new ym7(cn7Var, xy2Var, (byte) 1);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((ym7) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = nka.b;
        cn7 cn7Var = this.b;
        j4f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((nka) cn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((nka) cn7Var.i.getValue()).a));
        }
    }
}
