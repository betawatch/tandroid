// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zo6 implements yo6 {
    public final LocaleList a;

    public zo6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // yo6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // yo6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((yo6) obj).b());
    }

    @Override // yo6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // yo6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
