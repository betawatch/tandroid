// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xsb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final kt5 e = kt5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final kt5 f = kt5.p(3, "dot", "sesame", "circle");
    public static final kt5 g = kt5.p(2, "filled", "open");
    public static final kt5 h = kt5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public xsb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
