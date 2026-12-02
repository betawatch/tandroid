// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ze6 implements ye6 {
    public final LocaleList a;

    public ze6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // ye6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // ye6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((ye6) obj).b());
    }

    @Override // ye6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // ye6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
