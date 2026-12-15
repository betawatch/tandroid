// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum z4c extends e7c {
    public z4c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = ul1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // e7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char c;
        char i = ul1Var.i();
        if (i == 0) {
            o4cVar.m(this);
            o4cVar.f(ul1Var.d());
            return;
        }
        if (i == '&') {
            o4cVar.a(e7c.b);
            return;
        }
        if (i == '<') {
            o4cVar.a(e7c.h);
            return;
        }
        if (i == 65535) {
            o4cVar.g(new f4c());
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
        o4cVar.h(str);
    }
}
