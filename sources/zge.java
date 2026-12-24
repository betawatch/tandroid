// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zge {
    public static final jbe b = new jbe((byte) 1);
    public final nhe a;

    public zge() {
        fje fjeVar;
        try {
            fjeVar = (fje) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            fjeVar = b;
        }
        fje[] fjeVarArr = {jbe.b, fjeVar};
        nhe nheVar = new nhe();
        nheVar.a = fjeVarArr;
        Charset charset = vbe.a;
        this.a = nheVar;
    }
}
