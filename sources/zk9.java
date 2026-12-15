// default package

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zk9 implements bod {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ zk9(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    @Override // bod
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = bmd.g.getContentResolver();
        Uri uri = ixf.a;
        synchronized (ixf.class) {
            ixf.c(contentResolver);
            obj = ixf.k;
        }
        HashMap hashMap = ixf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) ixf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = ixf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (ixf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!ixf.d.matcher(b).matches()) {
                    Log.w("Gservices", o40.k("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                ixf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            ixf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
