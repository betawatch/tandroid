// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class x23 {
    public final /* synthetic */ byte a;
    public final String b;
    public final String c;

    public x23(String str, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                u2f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.b = str;
                this.c = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            default:
                this.b = str;
                this.c = str2;
                if (str.length() > 0) {
                    return;
                }
                pf6.i("userId should not be empty");
                throw null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x23(String str, String str2, byte b, boolean z) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }
}
