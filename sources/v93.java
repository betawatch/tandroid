// default package

import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v93 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v93(rha rhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.a = (byte) 2;
        this.b = rhaVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        switch (this.a) {
            case 0:
                v93 v93Var = new v93(2, uy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93(2, uy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            default:
                return new v93((rha) this.b, uy2Var);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((v93) create((n8b) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 1:
                ((v93) create((String) obj, (uy2) obj2)).invokeSuspend(j4fVar);
                return j4fVar;
            default:
                return ((v93) create((rha) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                gwh.b(obj);
                return Boolean.valueOf(!(((n8b) this.b) instanceof nm4));
            case 1:
                gwh.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return j4f.a;
            default:
                gwh.b(obj);
                return (rha) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v93(int i, uy2 uy2Var, byte b) {
        super(i, uy2Var);
        this.a = b;
    }
}
