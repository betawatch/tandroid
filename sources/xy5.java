// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xy5 implements Iterator {
    public static final xy5 a;
    public static final /* synthetic */ xy5[] b;

    static {
        xy5 xy5Var = new xy5("INSTANCE", 0);
        a = xy5Var;
        b = new xy5[]{xy5Var};
    }

    public static xy5 valueOf(String str) {
        return (xy5) Enum.valueOf(xy5.class, str);
    }

    public static xy5[] values() {
        return (xy5[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        q4f.o("no calls to next() since the last call to remove()", false);
    }
}
