// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zyc {
    public static final uu5 a = new uu5(new int[]{0, 2, 1}, 3);
    public static final uu5 b = new uu5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final uu5 c = new uu5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final uu5 d = uu5.c(2, 1, 6, 5, 3, 4);
    public static final uu5 e = uu5.c(2, 1, 7, 5, 6, 3, 4);

    public static km7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = nmc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                jqd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(km8.d(new s68(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    jqd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new wyc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new km7(arrayList);
    }
}
