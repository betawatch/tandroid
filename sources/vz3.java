// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class vz3 {
    public static final wz3 a;

    static {
        try {
            a = new wz3();
        } catch (IOException e) {
            zt3.f("Unable to open emoji.pack", e);
        }
    }
}
