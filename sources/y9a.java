// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y9a extends x9a {
    public byte d;

    public static y9a d(String str, SharedPreferences sharedPreferences) {
        y9a y9aVar = new y9a();
        y9aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        y9aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        y9aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return y9aVar;
    }

    @Override // x9a
    public final void b() {
        super.b();
        kkf.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(on6.M0(2131745524, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745517, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(cm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(on6.M0(2131745525, null));
        }
        LongSparseArray l = ztc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(on6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
