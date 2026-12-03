// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vf6 implements uf6 {
    public final LocaleList a;

    public vf6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // uf6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // uf6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((uf6) obj).b());
    }

    @Override // uf6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // uf6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
