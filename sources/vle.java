// default package

import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vle extends kt2 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final mjd f;

    public vle(Context context, mjd mjdVar) {
        super((byte) 1);
        this.e = context;
        this.f = mjdVar;
        mjdVar.getClass();
    }

    @Override // kt2
    public final void d() {
        j7f.k(Thread.currentThread().equals(((AtomicReference) ((vl4) this.a).d).get()));
        if (this.d == null) {
            this.f.getClass();
            ThickLanguageIdentifier thickLanguageIdentifier = new ThickLanguageIdentifier(this.e);
            this.d = thickLanguageIdentifier;
            thickLanguageIdentifier.b();
        }
    }

    @Override // kt2
    public final void e() {
        j7f.k(Thread.currentThread().equals(((AtomicReference) ((vl4) this.a).d).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.c();
            this.d = null;
        }
    }

    public final String h(String str) {
        String str2;
        if (this.d == null) {
            d();
        }
        if (str.isEmpty()) {
            return "und";
        }
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        j7f.h(thickLanguageIdentifier);
        ArrayList a = thickLanguageIdentifier.a(str);
        int size = a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                str2 = "";
                break;
            }
            Object obj = a.get(i);
            i++;
            IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
            if (!"unknown".equals(identifiedLanguage.a)) {
                str2 = identifiedLanguage.a;
                break;
            }
        }
        return str2.isEmpty() ? "und" : "iw".equals(str2) ? "he" : str2;
    }
}
