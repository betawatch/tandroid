// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vse {
    public static final cvf a;

    static {
        cvf pseVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            pseVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new lte() : new pse((byte) 0) : new pse((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = pse.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + j38.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            pseVar = new pse((byte) 0);
        }
        a = pseVar;
    }
}
