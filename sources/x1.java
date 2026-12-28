// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class x1 {
    public boolean b(im0 im0Var) {
        return this instanceof mm0;
    }

    public boolean c() {
        return this instanceof ide;
    }

    public abstract im0 e();

    public boolean f() {
        return this instanceof mm0;
    }

    public km2 h(bt3 bt3Var) {
        char charAt;
        int i = bt3Var.e;
        String str = bt3Var.a;
        if (bt3Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = bt3Var.c + bt3Var.g;
        int i3 = i2 + 1;
        String str2 = bt3Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new km2(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(jw5 jw5Var) {
    }
}
