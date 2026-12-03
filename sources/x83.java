// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x83 extends tlb implements zu4 {
    public Iterator a;
    public cpa b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x83(List list, ArrayList arrayList, wy2 wy2Var) {
        super(2, wy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        x83 x83Var = new x83(this.f, this.h, wy2Var);
        x83Var.e = obj;
        return x83Var;
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        return ((x83) create(obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        cpa cpaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            j4f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            cpa cpaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            j4f.b(obj);
            cpaVar = cpaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new w83(cpaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = cpaVar.b.a(new gpa((SharedPreferences) cpaVar.e.getValue(), cpaVar.f), obj2, this);
                if (obj != sz2Var) {
                    it = it2;
                }
                return sz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            j4f.b(obj);
        }
        if (!it.hasNext()) {
            cpa cpaVar3 = (cpa) it.next();
            this.e = list;
            this.a = it;
            this.b = cpaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = cpaVar3.a(obj, this);
            if (a != sz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                cpaVar = cpaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return sz2Var;
        }
    }
}
