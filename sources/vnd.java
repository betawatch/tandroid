// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vnd {
    public static final vnd a;
    public static final /* synthetic */ vnd[] b;

    static {
        vnd vndVar = new vnd("DEFAULT", 0);
        a = vndVar;
        b = new vnd[]{vndVar, new vnd("SIGNED", 1), new vnd("FIXED", 2)};
    }

    public static vnd[] values() {
        return (vnd[]) b.clone();
    }
}
