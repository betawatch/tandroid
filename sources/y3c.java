// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y3c {
    public static final y3c a;
    public static final y3c b;
    public static final y3c c;
    public static final /* synthetic */ y3c[] d;

    static {
        y3c y3cVar = new y3c("TOP", 0);
        a = y3cVar;
        y3c y3cVar2 = new y3c("LEFT", 1);
        b = y3cVar2;
        y3c y3cVar3 = new y3c("BOTTOM", 2);
        c = y3cVar3;
        d = new y3c[]{y3cVar, y3cVar2, y3cVar3};
    }

    public static y3c valueOf(String str) {
        return (y3c) Enum.valueOf(y3c.class, str);
    }

    public static y3c[] values() {
        return (y3c[]) d.clone();
    }
}
