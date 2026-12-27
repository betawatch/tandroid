// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vb3 extends b0c implements k15 {
    public Iterator a;
    public a2b b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb3(List list, ArrayList arrayList, p13 p13Var) {
        super(2, p13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        vb3 vb3Var = new vb3(this.f, this.h, p13Var);
        vb3Var.e = obj;
        return vb3Var;
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((vb3) create(obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        a2b a2bVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        l23 l23Var = l23.a;
        if (b == 0) {
            q5h.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            a2b a2bVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            q5h.b(obj);
            a2bVar = a2bVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new ub3(a2bVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = a2bVar.b.a(new e2b((SharedPreferences) a2bVar.e.getValue(), a2bVar.f), obj2, this);
                if (obj != l23Var) {
                    it = it2;
                }
                return l23Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            q5h.b(obj);
        }
        if (!it.hasNext()) {
            a2b a2bVar3 = (a2b) it.next();
            this.e = list;
            this.a = it;
            this.b = a2bVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = a2bVar3.a(obj, this);
            if (a != l23Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                a2bVar = a2bVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return l23Var;
        }
    }
}
