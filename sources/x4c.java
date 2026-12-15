// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum x4c extends c7c {
    public x4c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = ul1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // c7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char c;
        char i = ul1Var.i();
        if (i == 0) {
            m4cVar.m(this);
            m4cVar.f(ul1Var.d());
            return;
        }
        if (i == '&') {
            m4cVar.a(c7c.b);
            return;
        }
        if (i == '<') {
            m4cVar.a(c7c.h);
            return;
        }
        if (i == 65535) {
            m4cVar.g(new d4c());
            return;
        }
        ul1Var.b();
        int i2 = ul1Var.e;
        int i3 = ul1Var.c;
        char[] cArr = ul1Var.a;
        while (true) {
            int i4 = ul1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                ul1Var.e = i4 + 1;
            }
        }
        String str = "";
        m4cVar.h(str);
    }
}
