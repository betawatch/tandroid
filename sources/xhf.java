// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xhf extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ vt2 d;

    public xhf(vt2 vt2Var, int i) {
        super((byte) 2, false);
        this.d = vt2Var;
        Object[] objArr = vt2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        vt2 vt2Var = this.d;
        if (i != -1 && i < vt2Var.size()) {
            int i2 = this.c;
            Object[] objArr = vt2Var.d;
            objArr.getClass();
            if (qch.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = vt2.w;
        this.c = vt2Var.s(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        vt2 vt2Var = this.d;
        Map m = vt2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = vt2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        vt2 vt2Var = this.d;
        Map m = vt2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            vt2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = vt2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
