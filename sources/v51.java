// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v51 {
    public static final v51 H;
    public static final v51 I;
    public static final v51 J;
    public static final v51 K;
    public static final v51 L;
    public static final v51 M;
    public static final /* synthetic */ v51[] N;
    public static final v51 e;
    public static final v51 f;
    public static final v51 h;
    public static final v51 n;
    public static final v51 r;
    public static final v51 s;
    public static final v51 w;
    public static final v51 x;
    public static final v51 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final u51 d;

    static {
        u51 u51Var = u51.e;
        v51 v51Var = new v51("PHOTO", 0, "PhotoSavedHint", 2131746829, u51Var);
        e = v51Var;
        v51 v51Var2 = new v51("PHOTOS", 1, "PhotosSavedHint", u51Var);
        f = v51Var2;
        v51 v51Var3 = new v51("VIDEO", 2, "VideoSavedHint", 2131743031, u51Var);
        h = v51Var3;
        v51 v51Var4 = new v51("VIDEOS", 3, "VideosSavedHint", u51Var);
        n = v51Var4;
        v51 v51Var5 = new v51("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748473, u51Var);
        r = v51Var5;
        v51 v51Var6 = new v51("LIVEPHOTOS", 5, "LivePhotosSavedHint", u51Var);
        s = v51Var6;
        v51 v51Var7 = new v51("MEDIA", 6, "MediaSavedHint", u51Var);
        w = v51Var7;
        u51 u51Var2 = u51.d;
        v51 v51Var8 = new v51("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746828, u51Var2);
        x = v51Var8;
        v51 v51Var9 = new v51("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743030, u51Var2);
        y = v51Var9;
        v51 v51Var10 = new v51("GIF", 9, "GifSavedHint", 2131750350, u51.h);
        H = v51Var10;
        v51 v51Var11 = new v51("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, u51Var2);
        I = v51Var11;
        u51 u51Var3 = u51.f;
        v51 v51Var12 = new v51("AUDIO", 11, "AudioSavedHint", 2131753862, u51Var3);
        J = v51Var12;
        v51 v51Var13 = new v51("AUDIOS", 12, "AudiosSavedHint", u51Var3);
        K = v51Var13;
        v51 v51Var14 = new v51("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, u51Var2);
        L = v51Var14;
        v51 v51Var15 = new v51("UNKNOWNS", 14, "FilesSavedHintLinked", u51Var2);
        M = v51Var15;
        N = new v51[]{v51Var, v51Var2, v51Var3, v51Var4, v51Var5, v51Var6, v51Var7, v51Var8, v51Var9, v51Var10, v51Var11, v51Var12, v51Var13, v51Var14, v51Var15};
    }

    public v51(String str, int i, String str2, u51 u51Var) {
        this.a = str2;
        this.d = u51Var;
        this.b = 0;
        this.c = true;
    }

    public static v51 valueOf(String str) {
        return (v51) Enum.valueOf(v51.class, str);
    }

    public static v51[] values() {
        return (v51[]) N.clone();
    }

    public v51(String str, int i, String str2, int i2, u51 u51Var) {
        this.a = str2;
        this.b = i2;
        this.d = u51Var;
        this.c = false;
    }
}
