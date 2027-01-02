// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vp5 extends rp5 {
    @Override // sp5
    public final sp5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        s5i.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final da9 g() {
        this.c = true;
        return xp5.o(this.b, this.a);
    }
}
