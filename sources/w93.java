// default package

import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w93 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(lja ljaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = ljaVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                w93 w93Var = new w93(2, wy2Var, (byte) 0);
                w93Var.b = obj;
                return w93Var;
            case 1:
                w93 w93Var2 = new w93(2, wy2Var, (byte) 1);
                w93Var2.b = obj;
                return w93Var2;
            default:
                return new w93((lja) this.b, wy2Var);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((w93) create((gab) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                ((w93) create((String) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            default:
                return ((w93) create((lja) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                wzh.b(obj);
                return Boolean.valueOf(!(((gab) this.b) instanceof om4));
            case 1:
                wzh.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return a8f.a;
            default:
                wzh.b(obj);
                return (lja) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
