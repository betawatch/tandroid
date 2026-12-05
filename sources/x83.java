// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x83 extends hnb implements jv4 {
    public Iterator a;
    public kqa b;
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

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        x83 x83Var = new x83(this.f, this.h, wy2Var);
        x83Var.e = obj;
        return x83Var;
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        return ((x83) create(obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        kqa kqaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            e6f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            kqa kqaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            e6f.b(obj);
            kqaVar = kqaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new w83(kqaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = kqaVar.b.a(new oqa((SharedPreferences) kqaVar.e.getValue(), kqaVar.f), obj2, this);
                if (obj != sz2Var) {
                    it = it2;
                }
                return sz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            e6f.b(obj);
        }
        if (!it.hasNext()) {
            kqa kqaVar3 = (kqa) it.next();
            this.e = list;
            this.a = it;
            this.b = kqaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = kqaVar3.a(obj, this);
            if (a != sz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                kqaVar = kqaVar3;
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
