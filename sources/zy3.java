// default package

import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class zy3 {
    public static final az3 a;

    static {
        try {
            a = new az3();
        } catch (IOException e) {
            dt3.f("Unable to open emoji.pack", e);
        }
    }
}
