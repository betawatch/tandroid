// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z83 extends lqb implements lx4 {
    public Iterator a;
    public vsa b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z83(List list, ArrayList arrayList, wy2 wy2Var) {
        super(2, wy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        z83 z83Var = new z83(this.f, this.h, wy2Var);
        z83Var.e = obj;
        return z83Var;
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create(obj, (wy2) obj2)).invokeSuspend(a8f.a);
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
        vsa vsaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        wy2 wy2Var = null;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            wzh.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            vsa vsaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            wzh.b(obj);
            vsaVar = vsaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new y83(vsaVar, wy2Var, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = vsaVar.b.a(new zsa((SharedPreferences) vsaVar.e.getValue(), vsaVar.f), obj2, this);
                if (obj != sz2Var) {
                    it = it2;
                }
                return sz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            wzh.b(obj);
        }
        if (!it.hasNext()) {
            vsa vsaVar3 = (vsa) it.next();
            this.e = list;
            this.a = it;
            this.b = vsaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = vsaVar3.a(obj, this);
            if (a != sz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                vsaVar = vsaVar3;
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
