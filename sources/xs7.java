// default package

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xs7 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public dsb e;
    public String f;
    public String g;

    public final Uri a(int i) {
        if (!TextUtils.isEmpty(this.g)) {
            return Uri.fromFile(new File(this.g));
        }
        dsb dsbVar = this.e;
        if (dsbVar == null) {
            return null;
        }
        String str = dsbVar.file_name_fixed;
        String C = sc4.C(dsbVar);
        if (C == null) {
            return null;
        }
        String lowerCase = C.toLowerCase();
        if (!str.endsWith(lowerCase)) {
            str = tm6.p(str, ".", lowerCase);
        }
        File file = new File(pm.F0(), str);
        if (!file.exists()) {
            try {
                sc4.I(i);
                pm.E(sc4.L(this.e), file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return Uri.fromFile(file);
    }
}
