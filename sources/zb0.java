// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zb0 {
    public bc0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final ac0 a() {
        bc0 bc0Var;
        String str;
        String str2;
        if (this.e == 1 && (bc0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new ac0(bc0Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        dld.b(sw2.o("Missing required properties:", sb));
        return null;
    }
}
