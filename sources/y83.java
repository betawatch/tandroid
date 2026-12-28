// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y83 extends dob implements kx4 {
    public Iterator a;
    public cra b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y83(List list, ArrayList arrayList, uy2 uy2Var) {
        super(2, uy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        y83 y83Var = new y83(this.f, this.h, uy2Var);
        y83Var.e = obj;
        return y83Var;
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        return ((y83) create(obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        cra craVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        uy2 uy2Var = null;
        qz2 qz2Var = qz2.a;
        if (b == 0) {
            gwh.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            cra craVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            gwh.b(obj);
            craVar = craVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new x83(craVar, uy2Var, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = craVar.b.a(new gra((SharedPreferences) craVar.e.getValue(), craVar.f), obj2, this);
                if (obj != qz2Var) {
                    it = it2;
                }
                return qz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            gwh.b(obj);
        }
        if (!it.hasNext()) {
            cra craVar3 = (cra) it.next();
            this.e = list;
            this.a = it;
            this.b = craVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = craVar3.a(obj, this);
            if (a != qz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                craVar = craVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return qz2Var;
        }
    }
}
