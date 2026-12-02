// default package

import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class whd extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ oq2 d;

    public whd(oq2 oq2Var, int i) {
        super((byte) 2, false);
        this.d = oq2Var;
        Object[] objArr = oq2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        oq2 oq2Var = this.d;
        if (i != -1 && i < oq2Var.size()) {
            int i2 = this.c;
            Object[] objArr = oq2Var.d;
            objArr.getClass();
            if (zbf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = oq2.w;
        this.c = oq2Var.s(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        oq2 oq2Var = this.d;
        Map m = oq2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = oq2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        oq2 oq2Var = this.d;
        Map m = oq2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            oq2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = oq2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
