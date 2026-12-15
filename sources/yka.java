// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yka extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ala c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yka(ala alaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = alaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ala alaVar = this.c;
        switch (b) {
            case 0:
                return new yka(alaVar, qz2Var, (byte) 0);
            default:
                return new yka(alaVar, qz2Var, (byte) 1);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((yka) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ala alaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q8f.b(obj);
                    hq4 data = alaVar.b.getData();
                    final AtomicReference atomicReference = alaVar.c;
                    iq4 iq4Var = new iq4() { // from class: xka
                        @Override // iq4
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((nia) obj2);
                            return fjc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof iq4) && (obj2 instanceof xka)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.g(iq4Var, this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                return fjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                hq4 data2 = alaVar.b.getData();
                this.b = true;
                Object a = uxe.a(data2, this);
                return a == m03Var ? m03Var : a;
        }
    }
}
