// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class z17 implements l27 {
    public final /* synthetic */ m27 a;
    public final /* synthetic */ jw6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ z17(m27 m27Var, jw6 jw6Var, int i) {
        this.a = m27Var;
        this.b = jw6Var;
        this.c = i;
    }

    @Override // l27
    public final void a(t07 t07Var) {
        byte[] bArr;
        jw6 jw6Var = this.b;
        if (TextUtils.isEmpty(jw6Var.a)) {
            amd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = j66.a;
        String str = jw6Var.a;
        pw6 pw6Var = new pw6();
        sw6 sw6Var = new sw6();
        List list = Collections.EMPTY_LIST;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        uw6 uw6Var = new uw6();
        xw6 xw6Var = xw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = jw6Var.r;
        xw6 xw6Var2 = new xw6(no3Var);
        CharSequence charSequence = jw6Var.b;
        hx6 hx6Var = new hx6();
        hx6Var.f = jw6Var.c;
        hx6Var.g = jw6Var.d;
        hx6Var.n = jw6Var.h;
        hx6Var.i = j66.c(null);
        Bitmap bitmap = jw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (jw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        jw6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    amd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = jw6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            hx6Var.b(bArr, 3);
        }
        Bundle bundle = jw6Var.n;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        boolean z = true;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                hx6Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            hx6Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        hx6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            hx6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            hx6Var.K = is5.q(is5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            hx6Var.a = charSequence;
        } else {
            hx6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            hx6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            hx6Var.J = bundle2;
        }
        hx6Var.s = Boolean.TRUE;
        jx6 jx6Var = new jx6(hx6Var);
        if (sw6Var.b != null && sw6Var.a == null) {
            z = false;
        }
        v2f.p(z);
        bx6 bx6Var = new bx6(str2, new rw6(pw6Var), null, new vw6(uw6Var), jx6Var, xw6Var2);
        m27 m27Var = this.a;
        ub6 k = m27Var.j.k(t07Var, is5.u(bx6Var));
        k.b(new ov4(k, new wp(m27Var, t07Var, this.c), (byte) 0), new fg2(m27Var, (byte) 4));
    }
}
