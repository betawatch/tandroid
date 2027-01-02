// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y4h extends s4h {
    public static final y4h e = new y4h(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public y4h(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // s4h, f4h
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // f4h
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uki.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // f4h
    public final boolean k() {
        return false;
    }

    @Override // f4h
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
