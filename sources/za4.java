// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class za4 implements ot3 {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ za4(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // ot3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // ot3
    public final int d(int i) {
        return -1;
    }

    @Override // ot3
    public final int length() {
        return this.b.length();
    }

    @Override // ot3
    public final boolean o(int i) {
        return false;
    }

    @Override // ot3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 1:
                return str;
            case 2:
                return "<" + str + '>';
            default:
                return super.toString();
        }
    }
}
