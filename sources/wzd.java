// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wzd {
    public static final wzd a;
    public static final /* synthetic */ wzd[] b;

    static {
        wzd wzdVar = new wzd("DEFAULT", 0);
        a = wzdVar;
        b = new wzd[]{wzdVar, new wzd("SIGNED", 1), new wzd("FIXED", 2)};
    }

    public static wzd[] values() {
        return (wzd[]) b.clone();
    }
}
