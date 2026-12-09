// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vja extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ xja c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vja(xja xjaVar, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = xjaVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        xja xjaVar = this.c;
        switch (b) {
            case 0:
                return new vja(xjaVar, gz2Var, (byte) 0);
            default:
                return new vja(xjaVar, gz2Var, (byte) 1);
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
        return ((vja) create(b03Var, gz2Var)).invokeSuspend(whcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xja xjaVar = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    f7f.b(obj);
                    wp4 data = xjaVar.b.getData();
                    final AtomicReference atomicReference = xjaVar.c;
                    xp4 xp4Var = new xp4() { // from class: uja
                        @Override // xp4
                        public final Object c(Object obj2, gz2 gz2Var) {
                            atomicReference.set((lha) obj2);
                            return whc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof xp4) && (obj2 instanceof uja)) {
                                return new ia(atomicReference).equals(new ia(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.i(xp4Var, this) == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (!z) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                return whc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                wp4 data2 = xjaVar.b.getData();
                this.b = true;
                Object a = ewe.a(data2, this);
                return a == c03Var ? c03Var : a;
        }
    }
}
