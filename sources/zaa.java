// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zaa extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ bba c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zaa(bba bbaVar, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = bbaVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        bba bbaVar = this.c;
        switch (b) {
            case 0:
                return new zaa(bbaVar, iw2Var, (byte) 0);
            default:
                return new zaa(bbaVar, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((zaa) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bba bbaVar = this.c;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    d8i.b(obj);
                    zm4 data = bbaVar.b.getData();
                    final AtomicReference atomicReference = bbaVar.c;
                    an4 an4Var = new an4() { // from class: yaa
                        @Override // an4
                        public final Object c(Object obj2, iw2 iw2Var) {
                            atomicReference.set((q8a) obj2);
                            return egf.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof an4) && (obj2 instanceof yaa)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.q(an4Var, this) == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egf.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                zm4 data2 = bbaVar.b.getData();
                this.b = true;
                Object a = vxh.a(data2, this);
                return a == dx2Var ? dx2Var : a;
        }
    }
}
