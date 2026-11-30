// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class vvd {
    public static final gqd b = new gqd((byte) 1);
    public final kwd a;

    public vvd() {
        cyd cydVar;
        try {
            cydVar = (cyd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            cydVar = b;
        }
        cyd[] cydVarArr = {gqd.b, cydVar};
        kwd kwdVar = new kwd();
        kwdVar.a = cydVarArr;
        Charset charset = sqd.a;
        this.a = kwdVar;
    }
}
