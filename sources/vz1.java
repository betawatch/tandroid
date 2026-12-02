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
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vz1 {
    public static final vz1 d;
    public static final vz1 e;
    public static final /* synthetic */ vz1[] f;
    public final uz1 a;
    public final uz1 b;
    public final int c;

    static {
        uz1 uz1Var = uz1.a;
        uz1 uz1Var2 = uz1.b;
        vz1 vz1Var = new vz1("VOICE_TO_VIDEO", 0, uz1Var, uz1Var2, R.raw.voice_and_video);
        d = vz1Var;
        uz1 uz1Var3 = uz1.c;
        uz1 uz1Var4 = uz1.d;
        vz1 vz1Var2 = new vz1("STICKER_TO_KEYBOARD", 1, uz1Var3, uz1Var4, R.raw.sticker_to_keyboard);
        uz1 uz1Var5 = uz1.e;
        vz1 vz1Var3 = new vz1("SMILE_TO_KEYBOARD", 2, uz1Var5, uz1Var4, R.raw.smile_to_keyboard);
        vz1 vz1Var4 = new vz1("VIDEO_TO_VOICE", 3, uz1Var2, uz1Var, R.raw.voice_and_video);
        e = vz1Var4;
        vz1 vz1Var5 = new vz1("KEYBOARD_TO_STICKER", 4, uz1Var4, uz1Var3, R.raw.keyboard_to_sticker);
        uz1 uz1Var6 = uz1.f;
        f = new vz1[]{vz1Var, vz1Var2, vz1Var3, vz1Var4, vz1Var5, new vz1("KEYBOARD_TO_GIF", 5, uz1Var4, uz1Var6, R.raw.keyboard_to_gif), new vz1("KEYBOARD_TO_SMILE", 6, uz1Var4, uz1Var5, R.raw.keyboard_to_smile), new vz1("GIF_TO_KEYBOARD", 7, uz1Var6, uz1Var4, R.raw.gif_to_keyboard), new vz1("GIF_TO_SMILE", 8, uz1Var6, uz1Var5, R.raw.gif_to_smile), new vz1("SMILE_TO_GIF", 9, uz1Var5, uz1Var6, R.raw.smile_to_gif), new vz1("SMILE_TO_STICKER", 10, uz1Var5, uz1Var3, R.raw.smile_to_sticker), new vz1("STICKER_TO_SMILE", 11, uz1Var3, uz1Var5, R.raw.sticker_to_smile)};
    }

    public vz1(String str, int i, uz1 uz1Var, uz1 uz1Var2, int i2) {
        this.a = uz1Var;
        this.b = uz1Var2;
        this.c = i2;
    }

    public static vz1 valueOf(String str) {
        return (vz1) Enum.valueOf(vz1.class, str);
    }

    public static vz1[] values() {
        return (vz1[]) f.clone();
    }
}
