// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vk1 implements xl8 {
    public static vk1 a(String str) {
        int length = str.length();
        if (length != 0) {
            return length != 1 ? length != 2 ? new qk1(str) : new tk1(str.charAt(0), str.charAt(1)) : new sk1(str.charAt(0), (byte) 0);
        }
        return pk1.f;
    }

    public static String d(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Override // xl8
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c);

    public vk1 c() {
        return new qk1(this);
    }
}
