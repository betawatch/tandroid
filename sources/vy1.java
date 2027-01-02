// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vy1 {
    public static final vy1 d;
    public static final vy1 e;
    public static final /* synthetic */ vy1[] f;
    public final uy1 a;
    public final uy1 b;
    public final int c;

    static {
        uy1 uy1Var = uy1.a;
        uy1 uy1Var2 = uy1.b;
        vy1 vy1Var = new vy1("VOICE_TO_VIDEO", 0, uy1Var, uy1Var2, R.raw.voice_and_video);
        d = vy1Var;
        uy1 uy1Var3 = uy1.c;
        uy1 uy1Var4 = uy1.d;
        vy1 vy1Var2 = new vy1("STICKER_TO_KEYBOARD", 1, uy1Var3, uy1Var4, R.raw.sticker_to_keyboard);
        uy1 uy1Var5 = uy1.e;
        vy1 vy1Var3 = new vy1("SMILE_TO_KEYBOARD", 2, uy1Var5, uy1Var4, R.raw.smile_to_keyboard);
        vy1 vy1Var4 = new vy1("VIDEO_TO_VOICE", 3, uy1Var2, uy1Var, R.raw.voice_and_video);
        e = vy1Var4;
        vy1 vy1Var5 = new vy1("KEYBOARD_TO_STICKER", 4, uy1Var4, uy1Var3, R.raw.keyboard_to_sticker);
        uy1 uy1Var6 = uy1.f;
        f = new vy1[]{vy1Var, vy1Var2, vy1Var3, vy1Var4, vy1Var5, new vy1("KEYBOARD_TO_GIF", 5, uy1Var4, uy1Var6, R.raw.keyboard_to_gif), new vy1("KEYBOARD_TO_SMILE", 6, uy1Var4, uy1Var5, R.raw.keyboard_to_smile), new vy1("GIF_TO_KEYBOARD", 7, uy1Var6, uy1Var4, R.raw.gif_to_keyboard), new vy1("GIF_TO_SMILE", 8, uy1Var6, uy1Var5, R.raw.gif_to_smile), new vy1("SMILE_TO_GIF", 9, uy1Var5, uy1Var6, R.raw.smile_to_gif), new vy1("SMILE_TO_STICKER", 10, uy1Var5, uy1Var3, R.raw.smile_to_sticker), new vy1("STICKER_TO_SMILE", 11, uy1Var3, uy1Var5, R.raw.sticker_to_smile)};
    }

    public vy1(String str, int i, uy1 uy1Var, uy1 uy1Var2, int i2) {
        this.a = uy1Var;
        this.b = uy1Var2;
        this.c = i2;
    }

    public static vy1 valueOf(String str) {
        return (vy1) Enum.valueOf(vy1.class, str);
    }

    public static vy1[] values() {
        return (vy1[]) f.clone();
    }
}
