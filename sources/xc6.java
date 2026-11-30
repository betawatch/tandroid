// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xc6 implements wc6 {
    public final LocaleList a;

    public xc6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // wc6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // wc6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((wc6) obj).b());
    }

    @Override // wc6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // wc6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
