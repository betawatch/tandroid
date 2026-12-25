// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ya7 implements kb7 {
    public final /* synthetic */ lb7 a;
    public final /* synthetic */ l57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ya7(lb7 lb7Var, l57 l57Var, int i) {
        this.a = lb7Var;
        this.b = l57Var;
        this.c = i;
    }

    @Override // kb7
    public final void a(s97 s97Var) {
        byte[] bArr;
        int i;
        l57 l57Var = this.b;
        if (TextUtils.isEmpty(l57Var.a)) {
            b2e.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = pf6.a;
        String str = l57Var.a;
        r57 r57Var = new r57();
        u57 u57Var = new u57();
        List list = Collections.EMPTY_LIST;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        w57 w57Var = new w57();
        z57 z57Var = z57.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        z63 z63Var = new z63((byte) 22, false);
        z63Var.b = l57Var.r;
        z57 z57Var2 = new z57(z63Var);
        CharSequence charSequence = l57Var.b;
        j67 j67Var = new j67();
        j67Var.f = l57Var.c;
        j67Var.g = l57Var.d;
        j67Var.n = l57Var.h;
        j67Var.i = pf6.c(null);
        Bitmap bitmap = l57Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (l57Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        l57Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    b2e.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = l57Var.f;
        }
        if (bArr != null) {
            j67Var.b(bArr, 3);
        }
        Bundle bundle = l57Var.n;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        boolean z = true;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i = 1;
                } else if (j == 2) {
                    i = 2;
                } else if (j == 3) {
                    i = 3;
                } else if (j == 4) {
                    i = 4;
                } else if (j == 5) {
                    i = 5;
                } else if (j == 6) {
                    i = 6;
                }
                j67Var.q = Integer.valueOf(i);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            j67Var.q = Integer.valueOf(i);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        j67Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            j67Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            j67Var.K = x06.q(x06.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            j67Var.a = charSequence;
        } else {
            j67Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            j67Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            j67Var.J = bundle2;
        }
        j67Var.s = Boolean.TRUE;
        l67 l67Var = new l67(j67Var);
        if (u57Var.b != null && u57Var.a == null) {
            z = false;
        }
        tjf.q(z);
        d67 d67Var = new d67(str2, new t57(r57Var), null, new x57(w57Var), l67Var, z57Var2);
        lb7 lb7Var = this.a;
        bl6 k = lb7Var.j.k(s97Var, x06.u(d67Var));
        k.b(new d25(k, new lr(lb7Var, s97Var, this.c), (byte) 0), new bj2(lb7Var, (byte) 3));
    }
}
