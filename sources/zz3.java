// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zz3 {
    public static final a04 a;

    static {
        try {
            a = new a04();
        } catch (IOException e) {
            du3.e("Unable to open emoji.pack", e);
        }
    }
}
