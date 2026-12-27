// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vo6 implements uo6 {
    public final LocaleList a;

    public vo6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // uo6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // uo6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((uo6) obj).b());
    }

    @Override // uo6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // uo6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
