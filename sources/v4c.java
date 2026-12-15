// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum v4c extends a7c {
    public v4c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = ul1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // a7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char c;
        char i = ul1Var.i();
        if (i == 0) {
            k4cVar.m(this);
            k4cVar.f(ul1Var.d());
            return;
        }
        if (i == '&') {
            k4cVar.a(a7c.b);
            return;
        }
        if (i == '<') {
            k4cVar.a(a7c.h);
            return;
        }
        if (i == 65535) {
            k4cVar.g(new b4c());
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
        k4cVar.h(str);
    }
}
