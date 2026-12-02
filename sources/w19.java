// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w19 {
    public static final w19 a;
    public static final /* synthetic */ w19[] b;

    static {
        w19 w19Var = new w19("DEFAULT", 0);
        a = w19Var;
        b = new w19[]{w19Var, new w19("SIGNED", 1), new w19("FIXED", 2)};
    }

    public static w19 valueOf(String str) {
        return (w19) Enum.valueOf(w19.class, str);
    }

    public static w19[] values() {
        return (w19[]) b.clone();
    }
}
