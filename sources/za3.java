// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class za3 extends gyb implements l05 {
    public Iterator a;
    public u0b b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za3(List list, ArrayList arrayList, v03 v03Var) {
        super(2, v03Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        za3 za3Var = new za3(this.f, this.h, v03Var);
        za3Var.e = obj;
        return za3Var;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        return ((za3) create(obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        u0b u0bVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        r13 r13Var = r13.a;
        if (b == 0) {
            wjf.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            u0b u0bVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            wjf.b(obj);
            u0bVar = u0bVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new ya3(u0bVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = u0bVar.b.a(new y0b((SharedPreferences) u0bVar.e.getValue(), u0bVar.f), obj2, this);
                if (obj != r13Var) {
                    it = it2;
                }
                return r13Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            wjf.b(obj);
        }
        if (!it.hasNext()) {
            u0b u0bVar3 = (u0b) it.next();
            this.e = list;
            this.a = it;
            this.b = u0bVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = u0bVar3.a(obj, this);
            if (a != r13Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                u0bVar = u0bVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return r13Var;
        }
    }
}
