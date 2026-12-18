// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yj9 extends na {
    public final vk9 c;

    public yj9(int i, vk9 vk9Var) {
        super(i, false);
        this.c = vk9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yj9.class == obj.getClass()) {
            yj9 yj9Var = (yj9) obj;
            int i = this.a;
            int i2 = yj9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                vk9 vk9Var = this.c;
                return vk9Var != null && vk9Var.equals(yj9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
