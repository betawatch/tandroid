// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vk7 {
    public final char a;
    public final int b;
    public final vk7 c;
    public final int d;

    public vk7(char c, bv3 bv3Var, int i, vk7 vk7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = vk7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(bv3Var.a[i].charset()).length;
        length = (vk7Var == null ? 0 : vk7Var.b) != i ? length + 3 : length;
        this.d = vk7Var != null ? length + vk7Var.d : length;
    }
}
