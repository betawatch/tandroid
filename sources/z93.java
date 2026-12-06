// default package

import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z93 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z93(qga qgaVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.a = (byte) 2;
        this.b = qgaVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        switch (this.a) {
            case 0:
                z93 z93Var = new z93(2, bz2Var, (byte) 0);
                z93Var.b = obj;
                return z93Var;
            case 1:
                z93 z93Var2 = new z93(2, bz2Var, (byte) 1);
                z93Var2.b = obj;
                return z93Var2;
            default:
                return new z93((qga) this.b, bz2Var);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((z93) create((x7b) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 1:
                ((z93) create((String) obj, (bz2) obj2)).invokeSuspend(chcVar);
                return chcVar;
            default:
                return ((z93) create((qga) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                i6f.b(obj);
                return Boolean.valueOf(!(((x7b) this.b) instanceof al4));
            case 1:
                i6f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return chc.a;
            default:
                i6f.b(obj);
                return (qga) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z93(int i, bz2 bz2Var, byte b) {
        super(i, bz2Var);
        this.a = b;
    }
}
