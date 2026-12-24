// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class y05 implements xx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        z06 z06Var = new z06(4);
        z06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            z06Var.c("video/hevc");
        }
        if (i >= 33) {
            z06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            z06Var.c("video/av01");
        }
        if (i >= 36) {
            z06Var.c("video/apv");
        }
        z06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        ljf.a(3, objArr);
        b16.o(3, objArr);
    }
}
