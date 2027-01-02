// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vug extends msg {
    public static final vug e = new vug(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public vug(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // msg, vrg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // vrg
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yii.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // vrg
    public final int h() {
        return 0;
    }

    @Override // vrg
    public final boolean l() {
        return false;
    }

    @Override // vrg
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
