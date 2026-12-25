// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class w05 implements jx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        v06 v06Var = new v06(4);
        v06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            v06Var.c("video/hevc");
        }
        if (i >= 33) {
            v06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            v06Var.c("video/av01");
        }
        if (i >= 36) {
            v06Var.c("video/apv");
        }
        v06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        fif.a(3, objArr);
        x06.o(3, objArr);
    }
}
