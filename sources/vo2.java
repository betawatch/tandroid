// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vo2 extends o3 {
    public final Object b;
    public int c;
    public final /* synthetic */ wo2 d;

    public vo2(wo2 wo2Var, int i) {
        super((byte) 0);
        this.d = wo2Var;
        Object obj = wo2.x;
        this.b = wo2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wo2 wo2Var = this.d;
        if (i == -1 || i >= wo2Var.size() || !Objects.equals(obj, wo2Var.g(this.c))) {
            Object obj2 = wo2.x;
            this.c = wo2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        wo2 wo2Var = this.d;
        Map d = wo2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return wo2Var.l(i);
    }

    @Override // o3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        wo2 wo2Var = this.d;
        Map d = wo2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wo2Var.put(obj2, obj);
            return null;
        }
        Object l = wo2Var.l(i);
        int i2 = this.c;
        Object[] objArr = wo2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
