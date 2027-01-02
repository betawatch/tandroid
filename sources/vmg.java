// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vmg extends o3 {
    public final Object b;
    public int c;
    public final /* synthetic */ wo2 d;

    public vmg(wo2 wo2Var, int i) {
        super((byte) 1, false);
        this.d = wo2Var;
        Object[] objArr = wo2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wo2 wo2Var = this.d;
        if (i != -1 && i < wo2Var.size()) {
            int i2 = this.c;
            Object[] objArr = wo2Var.d;
            objArr.getClass();
            if (gni.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = wo2.x;
        this.c = wo2Var.x(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        wo2 wo2Var = this.d;
        Map n = wo2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = wo2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // o3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        wo2 wo2Var = this.d;
        Map n = wo2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wo2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = wo2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = wo2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
