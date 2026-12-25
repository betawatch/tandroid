// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yz8 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ o15 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz8(o15 o15Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = o15Var;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        o15 o15Var = this.d;
        switch (b) {
            case 0:
                yz8 yz8Var = new yz8(o15Var, v13Var, (byte) 0);
                yz8Var.c = obj;
                return yz8Var;
            default:
                yz8 yz8Var2 = new yz8(o15Var, v13Var, (byte) 1);
                yz8Var2.c = obj;
                return yz8Var2;
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        cx7 cx7Var = (cx7) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((yz8) create(cx7Var, v13Var)).invokeSuspend(etcVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        o15 o15Var = this.d;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    blf.b(obj);
                    cx7 cx7Var = (cx7) this.c;
                    this.b = true;
                    obj = o15Var.invoke(cx7Var, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                cx7 cx7Var2 = (cx7) obj;
                cx7Var2.getClass();
                ((AtomicBoolean) cx7Var2.b.a).set(true);
                return cx7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    blf.b(obj);
                    cx7 cx7Var3 = new cx7(new LinkedHashMap(((cx7) this.c).a()), false);
                    this.c = cx7Var3;
                    this.b = true;
                    return o15Var.invoke(cx7Var3, this) == r23Var ? r23Var : cx7Var3;
                }
                if (!z2) {
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cx7 cx7Var4 = (cx7) this.c;
                blf.b(obj);
                return cx7Var4;
        }
    }
}
