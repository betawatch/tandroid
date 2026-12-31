// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wf6 implements vf6 {
    public final LocaleList a;

    public wf6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // vf6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // vf6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((vf6) obj).b());
    }

    @Override // vf6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // vf6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
